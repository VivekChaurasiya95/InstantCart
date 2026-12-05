package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.CustomAddItemButton;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends androidx.databinding.z {
    public static final androidx.work.impl.model.z Q;
    public static final SparseIntArray R;
    public final DlsTextView A;
    public final MenuItemRating B;
    public final n C;
    public final n D;
    public final MenuItemRating E;
    public final a0 F;
    public final AppCompatImageView G;
    public final DlsTextView H;
    public final DlsTextView I;
    public final DlsTextView J;
    public final AppCompatImageView K;
    public final View L;
    public final androidx.compose.runtime.internal.b M;
    public in.swiggy.android.dish.dishviewmodels.i0 N;
    public h1 O;
    public long P;
    public final CustomAddItemButton w;
    public final androidx.compose.runtime.internal.b x;
    public final MaterialCardView y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(19);
        Q = zVar;
        int i2 = in.swiggy.android.dish.h.layout_dish_v4_header_layout;
        int i3 = in.swiggy.android.dish.h.item_dish_grid_ratings_layout;
        zVar.Q(1, new String[]{"layout_dish_v4_header_layout", "item_dish_grid_ratings_layout", "item_dish_grid_ratings_layout"}, new int[]{14, 15, 16}, new int[]{i2, i3, i3});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.value_offer_layout, 7);
        sparseIntArray.put(in.swiggy.android.dish.g.add_to_cart_toing, 13);
        sparseIntArray.put(in.swiggy.android.dish.g.value_offer_parent, 17);
        sparseIntArray.put(in.swiggy.android.dish.g.guide, 18);
    }

    public m(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 19, Q, R);
        CustomAddItemButton customAddItemButton = (CustomAddItemButton) objArrX[12];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[13]);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        MenuItemRating menuItemRating = (MenuItemRating) objArrX[10];
        n nVar = (n) objArrX[16];
        n nVar2 = (n) objArrX[15];
        MenuItemRating menuItemRating2 = (MenuItemRating) objArrX[5];
        a0 a0Var = (a0) objArrX[14];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        View view2 = (View) objArrX[8];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        super(12, view, gVar);
        this.w = customAddItemButton;
        this.x = bVar;
        this.y = materialCardView;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.B = menuItemRating;
        this.C = nVar;
        this.D = nVar2;
        this.E = menuItemRating2;
        this.F = a0Var;
        this.G = appCompatImageView;
        this.H = dlsTextView2;
        this.I = dlsTextView3;
        this.J = dlsTextView4;
        this.K = appCompatImageView2;
        this.L = view2;
        this.M = bVar2;
        this.P = -1L;
        customAddItemButton.setTag(null);
        bVar.f6555e = this;
        materialCardView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        menuItemRating.setTag(null);
        if (nVar != null) {
            nVar.f10148k = this;
        }
        if (nVar2 != null) {
            nVar2.f10148k = this;
        }
        menuItemRating2.setTag(null);
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        appCompatImageView2.setTag(null);
        view2.setTag(null);
        bVar2.f6555e = this;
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.N = (in.swiggy.android.dish.dishviewmodels.i0) obj;
        synchronized (this) {
            this.P |= 4096;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0216  */
    /* JADX WARN: Code duplicated, block: B:102:0x021d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0230  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:113:0x023c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0245 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0247  */
    /* JADX WARN: Code duplicated, block: B:120:0x024c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0255  */
    /* JADX WARN: Code duplicated, block: B:124:0x025c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0268  */
    /* JADX WARN: Code duplicated, block: B:131:0x026e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0276  */
    /* JADX WARN: Code duplicated, block: B:135:0x0279  */
    /* JADX WARN: Code duplicated, block: B:139:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0285  */
    /* JADX WARN: Code duplicated, block: B:142:0x028a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0293  */
    /* JADX WARN: Code duplicated, block: B:146:0x0296  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:167:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:168:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:173:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:175:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:176:0x02df  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:190:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0305  */
    /* JADX WARN: Code duplicated, block: B:192:0x0308  */
    /* JADX WARN: Code duplicated, block: B:195:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x0314  */
    /* JADX WARN: Code duplicated, block: B:198:0x031f  */
    /* JADX WARN: Code duplicated, block: B:199:0x0327  */
    /* JADX WARN: Code duplicated, block: B:202:0x0339 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x033b  */
    /* JADX WARN: Code duplicated, block: B:204:0x033e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0347  */
    /* JADX WARN: Code duplicated, block: B:208:0x034a  */
    /* JADX WARN: Code duplicated, block: B:210:0x034d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x034f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0391  */
    /* JADX WARN: Code duplicated, block: B:215:0x0394  */
    /* JADX WARN: Code duplicated, block: B:217:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:322:0x0542 A[PHI: r27
  0x0542: PHI (r27v4 long) = (r27v3 long), (r27v6 long) binds: [B:310:0x0528, B:319:0x053c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0134  */
    /* JADX WARN: Code duplicated, block: B:46:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Code duplicated, block: B:51:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0166  */
    /* JADX WARN: Code duplicated, block: B:58:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0176  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0204  */
    /* JADX WARN: Code duplicated, block: B:96:0x0208  */
    /* JADX WARN: Code duplicated, block: B:98:0x020e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        in.swiggy.android.dish.dishviewmodels.n nVar;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar;
        in.swiggy.android.dls.addbutton.f fVar;
        SpannableString spannableString;
        String str2;
        h1 h1Var;
        in.swiggy.android.dish.dishviewmodels.r0 r0Var;
        in.swiggy.dls.componentkit.menuitem.i0 i0Var;
        in.swiggy.android.dish.dishviewmodels.m mVar;
        ObservableBoolean observableBoolean;
        String str3;
        String str4;
        String str5;
        long j7;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f2;
        float f3;
        float dimension;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        boolean z8;
        int i4;
        int i5;
        boolean z9;
        boolean z10;
        boolean z11;
        long j8;
        int i6;
        boolean z12;
        boolean z13;
        boolean z14;
        in.swiggy.android.dish.dishviewmodels.m mVar2;
        boolean z15;
        int i7;
        int i8;
        boolean z16;
        long j9;
        String str6;
        boolean z17;
        boolean z18;
        long j10;
        boolean z19;
        in.swiggy.dls.componentkit.menuitem.i0 i0Var2;
        int i9;
        in.swiggy.android.dish.dishviewmodels.r0 r0Var2;
        int i10;
        long j11;
        int i11;
        long j12;
        long j13;
        long j14;
        ObservableBoolean observableBoolean2;
        boolean z20;
        long j15;
        ObservableBoolean observableBoolean3;
        boolean z21;
        in.swiggy.android.dish.dishviewmodels.n nVar2;
        ObservableInt observableInt;
        int i12;
        boolean z22;
        long j16;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableField observableField;
        ObservableInt observableInt4;
        ObservableField observableField2;
        String str7;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        int i13;
        boolean z28;
        MaterialCardView materialCardView;
        Resources resources;
        int i14;
        DlsTextView dlsTextView;
        Resources resources2;
        long j17;
        synchronized (this) {
            j2 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.i0 i0Var3 = this.N;
        if ((15167 & j2) != 0) {
            long j18 = j2 & 12288;
            if (j18 != 0) {
                if (i0Var3 != null) {
                    j3 = 4194304;
                    in.swiggy.android.dls.addbutton.f fVar2 = (in.swiggy.android.dls.addbutton.f) i0Var3.C0.getF87262a();
                    in.swiggy.dls.componentkit.menuitem.rating.e eVar2 = i0Var3.A0;
                    j4 = 8388608;
                    String str8 = i0Var3.H;
                    String str9 = (String) i0Var3.Z.getF87262a();
                    j5 = 14336;
                    boolean z29 = i0Var3.f43577k;
                    String str10 = i0Var3.K;
                    j6 = 12320;
                    boolean z30 = i0Var3.R;
                    boolean zBooleanValue = ((Boolean) i0Var3.V.getF87262a()).booleanValue();
                    boolean z31 = i0Var3.J;
                    SpannableString spannableString2 = i0Var3.I;
                    boolean zBooleanValue2 = ((Boolean) i0Var3.S.getF87262a()).booleanValue();
                    str7 = i0Var3.G;
                    h1 h1Var2 = this.O;
                    if (h1Var2 == null) {
                        h1Var2 = new h1(18);
                        this.O = h1Var2;
                    }
                    h1Var2.b = i0Var3;
                    boolean z32 = i0Var3.f43578l;
                    in.swiggy.android.dish.dishviewmodels.m mVar3 = i0Var3.A;
                    if (mVar3 == null) {
                        Intrinsics.l("dishGridRatingViewModel");
                        throw null;
                    }
                    mVar = mVar3;
                    h1 h1Var3 = h1Var2;
                    str4 = (String) i0Var3.c0.getF87262a();
                    z23 = z32;
                    z4 = z30;
                    str = str10;
                    z25 = z29;
                    str3 = str9;
                    str6 = str8;
                    eVar = eVar2;
                    fVar = fVar2;
                    z5 = zBooleanValue2;
                    spannableString = spannableString2;
                    z2 = zBooleanValue;
                    z24 = z31;
                    h1Var = h1Var3;
                } else {
                    j3 = 4194304;
                    j4 = 8388608;
                    j5 = 14336;
                    j6 = 12320;
                    str4 = null;
                    h1Var = null;
                    spannableString = null;
                    fVar = null;
                    eVar = null;
                    str6 = null;
                    str3 = null;
                    str = null;
                    str7 = null;
                    mVar = null;
                    z23 = false;
                    z24 = false;
                    z2 = false;
                    z5 = false;
                    z25 = false;
                    z4 = false;
                }
                if (j18 != 0) {
                    j2 |= z25 ? 2097152L : FileUtils.ONE_MB;
                }
                if ((j2 & 12288) != 0) {
                    j2 |= z23 ? 134217728L : 67108864L;
                }
                if (str6 != null) {
                    int length = str6.length();
                    z26 = z23;
                    int iCharCount = 0;
                    while (true) {
                        if (iCharCount >= length) {
                            z27 = true;
                            break;
                        } else {
                            int iCodePointAt = str6.codePointAt(iCharCount);
                            if (Character.isWhitespace(iCodePointAt)) {
                                iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                            }
                        }
                    }
                    Resources resources3 = this.y.getResources();
                    if (z25) {
                        i13 = in.swiggy.android.dls.h.spacing_medium;
                    } else {
                        i13 = in.swiggy.android.dls.h.spacing_x_small;
                    }
                    float dimension2 = resources3.getDimension(i13);
                    z3 = !z2;
                    z28 = z27;
                    materialCardView = this.y;
                    if (z26) {
                        resources = materialCardView.getResources();
                        i14 = in.swiggy.android.dls.h.spacing_medium;
                    } else {
                        resources = materialCardView.getResources();
                        i14 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    float dimension3 = resources.getDimension(i14);
                    z11 = !z28;
                    if ((j2 & 12288) != 0) {
                        if (z28) {
                            j17 = 268435456;
                        } else {
                            j17 = 536870912;
                        }
                        j2 |= j17;
                    }
                    f3 = dimension3;
                    dlsTextView = this.I;
                    if (z28) {
                        resources2 = dlsTextView.getResources();
                    } else {
                        resources2 = dlsTextView.getResources();
                    }
                    String str11 = str7;
                    dimension = resources2.getDimension(in.swiggy.android.dls.h.spacing_small);
                    j2 = j2;
                    str2 = str11;
                    z = z24;
                    f2 = dimension2;
                } else {
                    z26 = z23;
                }
                z27 = false;
                Resources resources4 = this.y.getResources();
                if (z25) {
                    i13 = in.swiggy.android.dls.h.spacing_medium;
                } else {
                    i13 = in.swiggy.android.dls.h.spacing_x_small;
                }
                float dimension4 = resources4.getDimension(i13);
                z3 = !z2;
                z28 = z27;
                materialCardView = this.y;
                if (z26) {
                    resources = materialCardView.getResources();
                    i14 = in.swiggy.android.dls.h.spacing_medium;
                } else {
                    resources = materialCardView.getResources();
                    i14 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                float dimension5 = resources.getDimension(i14);
                z11 = !z28;
                if ((j2 & 12288) != 0) {
                    if (z28) {
                        j17 = 536870912;
                    } else {
                        j17 = 268435456;
                    }
                    j2 |= j17;
                }
                f3 = dimension5;
                dlsTextView = this.I;
                if (z28) {
                    resources2 = dlsTextView.getResources();
                } else {
                    resources2 = dlsTextView.getResources();
                }
                String str12 = str7;
                dimension = resources2.getDimension(in.swiggy.android.dls.h.spacing_small);
                j2 = j2;
                str2 = str12;
                z = z24;
                f2 = dimension4;
            } else {
                j3 = 4194304;
                j4 = 8388608;
                j5 = 14336;
                j6 = 12320;
                h1Var = null;
                spannableString = null;
                fVar = null;
                eVar = null;
                str6 = null;
                str3 = null;
                str = null;
                mVar = null;
                str4 = null;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z = false;
                z2 = false;
                z5 = false;
                z3 = false;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z4 = false;
                z11 = false;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                str2 = null;
            }
            long j19 = j2;
            if ((j2 & 12289) != 0) {
                ObservableBoolean observableBoolean4 = i0Var3 != null ? i0Var3.O : null;
                z17 = false;
                R(0, observableBoolean4);
                if (observableBoolean4 != null) {
                    z18 = observableBoolean4.b;
                }
                j10 = j19 & 12800;
                if (j10 != 0) {
                    if (i0Var3 != null) {
                        z19 = i0Var3.p0;
                    } else {
                        z19 = false;
                    }
                    if (j10 != 0) {
                        if (z19) {
                            j19 |= 32768;
                        } else {
                            j19 |= 16384;
                        }
                    }
                    if ((j19 & 12288) != 0) {
                        if (z19) {
                            j19 |= 131072;
                        } else {
                            j19 |= 65536;
                        }
                    }
                } else {
                    z19 = false;
                }
                if ((j19 & 12290) != 0) {
                    z7 = z18;
                    if (i0Var3 != null) {
                        observableField2 = i0Var3.P;
                    } else {
                        observableField2 = null;
                    }
                    z6 = z19;
                    R(1, observableField2);
                    if (observableField2 != null) {
                        i0Var2 = (in.swiggy.dls.componentkit.menuitem.i0) observableField2.e();
                    }
                    if ((j19 & 12292) != 0) {
                        if (i0Var3 != null) {
                            observableInt4 = i0Var3.N;
                        } else {
                            observableInt4 = null;
                        }
                        i0Var = i0Var2;
                        R(2, observableInt4);
                        i9 = observableInt4 != null ? observableInt4.b : 0;
                        if ((j19 & 12296) != 0) {
                            if (i0Var3 != null) {
                                observableField = i0Var3.T;
                            } else {
                                observableField = null;
                            }
                            i2 = i9;
                            R(3, observableField);
                            if (observableField != null) {
                                r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                            }
                            if ((j19 & 12304) != 0) {
                                if (i0Var3 != null) {
                                    observableInt3 = i0Var3.E;
                                } else {
                                    observableInt3 = null;
                                }
                                r0Var = r0Var2;
                                R(4, observableInt3);
                                i10 = observableInt3 != null ? observableInt3.b : 0;
                                if ((j19 & j6) != 0) {
                                    if (i0Var3 != null) {
                                        observableInt2 = i0Var3.F;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    i5 = i10;
                                    R(5, observableInt2);
                                    int i15 = observableInt2 != null ? observableInt2.b : 0;
                                    j11 = j19 & j5;
                                    i4 = i15;
                                    if (j11 != 0) {
                                        if (i0Var3 != null) {
                                            nVar2 = i0Var3.z;
                                            if (nVar2 == null) {
                                                Intrinsics.l("dishHeaderViewModel");
                                                throw null;
                                            }
                                        } else {
                                            nVar2 = null;
                                        }
                                        if (nVar2 != null) {
                                            observableInt = nVar2.o;
                                        } else {
                                            observableInt = null;
                                        }
                                        nVar = nVar2;
                                        R(11, observableInt);
                                        if (observableInt != null) {
                                            i12 = observableInt.b;
                                        } else {
                                            i12 = 0;
                                        }
                                        if (i12 == 0) {
                                            z22 = true;
                                        } else {
                                            z22 = false;
                                        }
                                        if (j11 != 0) {
                                            if (z22) {
                                                j16 = 524288;
                                            } else {
                                                j16 = 262144;
                                            }
                                            j19 |= j16;
                                        }
                                        i11 = z22 ? 8 : 0;
                                        if ((j19 & 12544) != 0) {
                                            if (i0Var3 != null) {
                                                observableBoolean3 = i0Var3.L;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            R(8, observableBoolean3);
                                            if (observableBoolean3 != null) {
                                                z21 = observableBoolean3.b;
                                            } else {
                                                z21 = false;
                                            }
                                            if ((j19 & 17179869184L) != 0) {
                                                if (z21) {
                                                    j19 |= j4;
                                                } else {
                                                    j19 |= j3;
                                                }
                                            }
                                            z10 = !z21;
                                            if ((j19 & 12544) != 0) {
                                                if (z21) {
                                                    j19 |= 4294967296L;
                                                } else {
                                                    j19 |= 8589934592L;
                                                }
                                            }
                                            long j20 = j19;
                                            z9 = z21;
                                            observableBoolean = observableBoolean3;
                                            j12 = j20;
                                        } else {
                                            j12 = j19;
                                            z9 = false;
                                            z10 = false;
                                            observableBoolean = null;
                                        }
                                        j13 = j12 & 13056;
                                        j14 = j12;
                                        if (j13 != 0) {
                                            if (i0Var3 != null) {
                                                observableBoolean2 = i0Var3.M;
                                            } else {
                                                observableBoolean2 = null;
                                            }
                                            R(9, observableBoolean2);
                                            if (observableBoolean2 != null) {
                                                z20 = observableBoolean2.b;
                                            } else {
                                                z20 = false;
                                            }
                                            if (j13 != 0) {
                                                if (z20) {
                                                    j15 = j14 | 34359738368L;
                                                } else {
                                                    j15 = j14 | 17179869184L;
                                                }
                                                str4 = str4;
                                                i3 = i11;
                                                z2 = z2;
                                                z11 = z11;
                                                nVar = nVar;
                                                z8 = z20;
                                                z = z;
                                                str = str;
                                                dimension = dimension;
                                                i2 = i2;
                                                j7 = j15;
                                            } else {
                                                i3 = i11;
                                                z8 = z20;
                                            }
                                            str5 = str6;
                                        } else {
                                            i3 = i11;
                                            z8 = false;
                                        }
                                        j7 = j14;
                                        str5 = str6;
                                    } else {
                                        nVar = null;
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j21 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j21;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    i5 = i10;
                                }
                                j11 = j19 & j5;
                                i4 = i15;
                                if (j11 != 0) {
                                    if (i0Var3 != null) {
                                        nVar2 = i0Var3.z;
                                        if (nVar2 == null) {
                                            Intrinsics.l("dishHeaderViewModel");
                                            throw null;
                                        }
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        observableInt = nVar2.o;
                                    } else {
                                        observableInt = null;
                                    }
                                    nVar = nVar2;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i12 = observableInt.b;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 == 0) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j11 != 0) {
                                        if (z22) {
                                            j16 = 524288;
                                        } else {
                                            j16 = 262144;
                                        }
                                        j19 |= j16;
                                    }
                                    if (z22) {
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j22 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j22;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    nVar = null;
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j23 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j23;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                r0Var = r0Var2;
                            }
                            if ((j19 & j6) != 0) {
                                if (i0Var3 != null) {
                                    observableInt2 = i0Var3.F;
                                } else {
                                    observableInt2 = null;
                                }
                                i5 = i10;
                                R(5, observableInt2);
                                if (observableInt2 != null) {
                                }
                                j11 = j19 & j5;
                                i4 = i15;
                                if (j11 != 0) {
                                    if (i0Var3 != null) {
                                        nVar2 = i0Var3.z;
                                        if (nVar2 == null) {
                                            Intrinsics.l("dishHeaderViewModel");
                                            throw null;
                                        }
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        observableInt = nVar2.o;
                                    } else {
                                        observableInt = null;
                                    }
                                    nVar = nVar2;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i12 = observableInt.b;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 == 0) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j11 != 0) {
                                        if (z22) {
                                            j16 = 524288;
                                        } else {
                                            j16 = 262144;
                                        }
                                        j19 |= j16;
                                    }
                                    if (z22) {
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j24 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j24;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    nVar = null;
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j25 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j25;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                i5 = i10;
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j26 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j26;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j27 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j27;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i2 = i9;
                        }
                        r0Var2 = null;
                        if ((j19 & 12304) != 0) {
                            if (i0Var3 != null) {
                                observableInt3 = i0Var3.E;
                            } else {
                                observableInt3 = null;
                            }
                            r0Var = r0Var2;
                            R(4, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j19 & j6) != 0) {
                                if (i0Var3 != null) {
                                    observableInt2 = i0Var3.F;
                                } else {
                                    observableInt2 = null;
                                }
                                i5 = i10;
                                R(5, observableInt2);
                                if (observableInt2 != null) {
                                }
                                j11 = j19 & j5;
                                i4 = i15;
                                if (j11 != 0) {
                                    if (i0Var3 != null) {
                                        nVar2 = i0Var3.z;
                                        if (nVar2 == null) {
                                            Intrinsics.l("dishHeaderViewModel");
                                            throw null;
                                        }
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        observableInt = nVar2.o;
                                    } else {
                                        observableInt = null;
                                    }
                                    nVar = nVar2;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i12 = observableInt.b;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 == 0) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j11 != 0) {
                                        if (z22) {
                                            j16 = 524288;
                                        } else {
                                            j16 = 262144;
                                        }
                                        j19 |= j16;
                                    }
                                    if (z22) {
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j28 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j28;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    nVar = null;
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j29 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j29;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                i5 = i10;
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j210 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j210;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            r0Var = r0Var2;
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j212 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j212;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j213 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j213;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j214 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j214;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j215 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j215;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i0Var = i0Var2;
                    }
                    if ((j19 & 12296) != 0) {
                        if (i0Var3 != null) {
                            observableField = i0Var3.T;
                        } else {
                            observableField = null;
                        }
                        i2 = i9;
                        R(3, observableField);
                        if (observableField != null) {
                            r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                        }
                        if ((j19 & 12304) != 0) {
                            if (i0Var3 != null) {
                                observableInt3 = i0Var3.E;
                            } else {
                                observableInt3 = null;
                            }
                            r0Var = r0Var2;
                            R(4, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j19 & j6) != 0) {
                                if (i0Var3 != null) {
                                    observableInt2 = i0Var3.F;
                                } else {
                                    observableInt2 = null;
                                }
                                i5 = i10;
                                R(5, observableInt2);
                                if (observableInt2 != null) {
                                }
                                j11 = j19 & j5;
                                i4 = i15;
                                if (j11 != 0) {
                                    if (i0Var3 != null) {
                                        nVar2 = i0Var3.z;
                                        if (nVar2 == null) {
                                            Intrinsics.l("dishHeaderViewModel");
                                            throw null;
                                        }
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        observableInt = nVar2.o;
                                    } else {
                                        observableInt = null;
                                    }
                                    nVar = nVar2;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i12 = observableInt.b;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 == 0) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j11 != 0) {
                                        if (z22) {
                                            j16 = 524288;
                                        } else {
                                            j16 = 262144;
                                        }
                                        j19 |= j16;
                                    }
                                    if (z22) {
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j216 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j216;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    nVar = null;
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j217 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j217;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                i5 = i10;
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j218 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j218;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j219 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j219;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            r0Var = r0Var2;
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j2110 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j2110;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2112 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2112;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2113 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2113;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i2 = i9;
                    }
                    r0Var2 = null;
                    if ((j19 & 12304) != 0) {
                        if (i0Var3 != null) {
                            observableInt3 = i0Var3.E;
                        } else {
                            observableInt3 = null;
                        }
                        r0Var = r0Var2;
                        R(4, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j2114 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j2114;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2115 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2115;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2116 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2116;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2117 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2117;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        r0Var = r0Var2;
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2118 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2118;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2119 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2119;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21110 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21110;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    z7 = z18;
                    z6 = z19;
                }
                i0Var2 = null;
                if ((j19 & 12292) != 0) {
                    if (i0Var3 != null) {
                        observableInt4 = i0Var3.N;
                    } else {
                        observableInt4 = null;
                    }
                    i0Var = i0Var2;
                    R(2, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j19 & 12296) != 0) {
                        if (i0Var3 != null) {
                            observableField = i0Var3.T;
                        } else {
                            observableField = null;
                        }
                        i2 = i9;
                        R(3, observableField);
                        if (observableField != null) {
                            r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                        }
                        if ((j19 & 12304) != 0) {
                            if (i0Var3 != null) {
                                observableInt3 = i0Var3.E;
                            } else {
                                observableInt3 = null;
                            }
                            r0Var = r0Var2;
                            R(4, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j19 & j6) != 0) {
                                if (i0Var3 != null) {
                                    observableInt2 = i0Var3.F;
                                } else {
                                    observableInt2 = null;
                                }
                                i5 = i10;
                                R(5, observableInt2);
                                if (observableInt2 != null) {
                                }
                                j11 = j19 & j5;
                                i4 = i15;
                                if (j11 != 0) {
                                    if (i0Var3 != null) {
                                        nVar2 = i0Var3.z;
                                        if (nVar2 == null) {
                                            Intrinsics.l("dishHeaderViewModel");
                                            throw null;
                                        }
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        observableInt = nVar2.o;
                                    } else {
                                        observableInt = null;
                                    }
                                    nVar = nVar2;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i12 = observableInt.b;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 == 0) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j11 != 0) {
                                        if (z22) {
                                            j16 = 524288;
                                        } else {
                                            j16 = 262144;
                                        }
                                        j19 |= j16;
                                    }
                                    if (z22) {
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j21112 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j21112;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    nVar = null;
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21113 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21113;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                i5 = i10;
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21114 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21114;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21115 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21115;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            r0Var = r0Var2;
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21116 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21116;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21117 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21117;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21118 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21118;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21119 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21119;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i2 = i9;
                    }
                    r0Var2 = null;
                    if ((j19 & 12304) != 0) {
                        if (i0Var3 != null) {
                            observableInt3 = i0Var3.E;
                        } else {
                            observableInt3 = null;
                        }
                        r0Var = r0Var2;
                        R(4, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j211110 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j211110;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211112 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211112;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211113 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211113;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        r0Var = r0Var2;
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211114 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211114;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211115 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211115;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211116 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211116;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j211117 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j211117;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i0Var = i0Var2;
                }
                if ((j19 & 12296) != 0) {
                    if (i0Var3 != null) {
                        observableField = i0Var3.T;
                    } else {
                        observableField = null;
                    }
                    i2 = i9;
                    R(3, observableField);
                    if (observableField != null) {
                        r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                    }
                    if ((j19 & 12304) != 0) {
                        if (i0Var3 != null) {
                            observableInt3 = i0Var3.E;
                        } else {
                            observableInt3 = null;
                        }
                        r0Var = r0Var2;
                        R(4, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j211118 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j211118;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211119 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211119;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111110 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111110;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        r0Var = r0Var2;
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111112 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111112;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111113 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111113;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111114 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111114;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111115 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111115;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i2 = i9;
                }
                r0Var2 = null;
                if ((j19 & 12304) != 0) {
                    if (i0Var3 != null) {
                        observableInt3 = i0Var3.E;
                    } else {
                        observableInt3 = null;
                    }
                    r0Var = r0Var2;
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111116 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111116;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111117 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111117;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111118 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111118;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111119 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111119;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    r0Var = r0Var2;
                }
                if ((j19 & j6) != 0) {
                    if (i0Var3 != null) {
                        observableInt2 = i0Var3.F;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i10;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21111110 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21111110;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i5 = i10;
                }
                j11 = j19 & j5;
                i4 = i15;
                if (j11 != 0) {
                    if (i0Var3 != null) {
                        nVar2 = i0Var3.z;
                        if (nVar2 == null) {
                            Intrinsics.l("dishHeaderViewModel");
                            throw null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        observableInt = nVar2.o;
                    } else {
                        observableInt = null;
                    }
                    nVar = nVar2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.b;
                    } else {
                        i12 = 0;
                    }
                    if (i12 == 0) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (j11 != 0) {
                        if (z22) {
                            j16 = 524288;
                        } else {
                            j16 = 262144;
                        }
                        j19 |= j16;
                    }
                    if (z22) {
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111112 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111112;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    nVar = null;
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j21111113 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j21111113;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                z17 = false;
            }
            z18 = z17;
            j10 = j19 & 12800;
            if (j10 != 0) {
                if (i0Var3 != null) {
                    z19 = i0Var3.p0;
                } else {
                    z19 = false;
                }
                if (j10 != 0) {
                    if (z19) {
                        j19 |= 32768;
                    } else {
                        j19 |= 16384;
                    }
                }
                if ((j19 & 12288) != 0) {
                    if (z19) {
                        j19 |= 131072;
                    } else {
                        j19 |= 65536;
                    }
                }
            } else {
                z19 = false;
            }
            if ((j19 & 12290) != 0) {
                z7 = z18;
                if (i0Var3 != null) {
                    observableField2 = i0Var3.P;
                } else {
                    observableField2 = null;
                }
                z6 = z19;
                R(1, observableField2);
                if (observableField2 != null) {
                    i0Var2 = (in.swiggy.dls.componentkit.menuitem.i0) observableField2.e();
                }
                if ((j19 & 12292) != 0) {
                    if (i0Var3 != null) {
                        observableInt4 = i0Var3.N;
                    } else {
                        observableInt4 = null;
                    }
                    i0Var = i0Var2;
                    R(2, observableInt4);
                    if (observableInt4 != null) {
                    }
                    if ((j19 & 12296) != 0) {
                        if (i0Var3 != null) {
                            observableField = i0Var3.T;
                        } else {
                            observableField = null;
                        }
                        i2 = i9;
                        R(3, observableField);
                        if (observableField != null) {
                            r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                        }
                        if ((j19 & 12304) != 0) {
                            if (i0Var3 != null) {
                                observableInt3 = i0Var3.E;
                            } else {
                                observableInt3 = null;
                            }
                            r0Var = r0Var2;
                            R(4, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j19 & j6) != 0) {
                                if (i0Var3 != null) {
                                    observableInt2 = i0Var3.F;
                                } else {
                                    observableInt2 = null;
                                }
                                i5 = i10;
                                R(5, observableInt2);
                                if (observableInt2 != null) {
                                }
                                j11 = j19 & j5;
                                i4 = i15;
                                if (j11 != 0) {
                                    if (i0Var3 != null) {
                                        nVar2 = i0Var3.z;
                                        if (nVar2 == null) {
                                            Intrinsics.l("dishHeaderViewModel");
                                            throw null;
                                        }
                                    } else {
                                        nVar2 = null;
                                    }
                                    if (nVar2 != null) {
                                        observableInt = nVar2.o;
                                    } else {
                                        observableInt = null;
                                    }
                                    nVar = nVar2;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i12 = observableInt.b;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 == 0) {
                                        z22 = true;
                                    } else {
                                        z22 = false;
                                    }
                                    if (j11 != 0) {
                                        if (z22) {
                                            j16 = 524288;
                                        } else {
                                            j16 = 262144;
                                        }
                                        j19 |= j16;
                                    }
                                    if (z22) {
                                    }
                                    if ((j19 & 12544) != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean3 = i0Var3.L;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        R(8, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            z21 = observableBoolean3.b;
                                        } else {
                                            z21 = false;
                                        }
                                        if ((j19 & 17179869184L) != 0) {
                                            if (z21) {
                                                j19 |= j4;
                                            } else {
                                                j19 |= j3;
                                            }
                                        }
                                        z10 = !z21;
                                        if ((j19 & 12544) != 0) {
                                            if (z21) {
                                                j19 |= 8589934592L;
                                            } else {
                                                j19 |= 4294967296L;
                                            }
                                        }
                                        long j21111114 = j19;
                                        z9 = z21;
                                        observableBoolean = observableBoolean3;
                                        j12 = j21111114;
                                    } else {
                                        j12 = j19;
                                        z9 = false;
                                        z10 = false;
                                        observableBoolean = null;
                                    }
                                    j13 = j12 & 13056;
                                    j14 = j12;
                                    if (j13 != 0) {
                                        if (i0Var3 != null) {
                                            observableBoolean2 = i0Var3.M;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        R(9, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            z20 = observableBoolean2.b;
                                        } else {
                                            z20 = false;
                                        }
                                        if (j13 != 0) {
                                            if (z20) {
                                                j15 = j14 | 34359738368L;
                                            } else {
                                                j15 = j14 | 17179869184L;
                                            }
                                            str4 = str4;
                                            i3 = i11;
                                            z2 = z2;
                                            z11 = z11;
                                            nVar = nVar;
                                            z8 = z20;
                                            z = z;
                                            str = str;
                                            dimension = dimension;
                                            i2 = i2;
                                            j7 = j15;
                                        } else {
                                            i3 = i11;
                                            z8 = z20;
                                        }
                                        str5 = str6;
                                    } else {
                                        i3 = i11;
                                        z8 = false;
                                    }
                                    j7 = j14;
                                    str5 = str6;
                                } else {
                                    nVar = null;
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21111115 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21111115;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                i5 = i10;
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21111116 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21111116;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21111117 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21111117;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            r0Var = r0Var2;
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21111118 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21111118;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21111119 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21111119;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111110 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111110;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111111 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111111;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i2 = i9;
                    }
                    r0Var2 = null;
                    if ((j19 & 12304) != 0) {
                        if (i0Var3 != null) {
                            observableInt3 = i0Var3.E;
                        } else {
                            observableInt3 = null;
                        }
                        r0Var = r0Var2;
                        R(4, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j211111112 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j211111112;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111113 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111113;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111114 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111114;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111115 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111115;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        r0Var = r0Var2;
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111116 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111116;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111117 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111117;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111118 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111118;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j211111119 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j211111119;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i0Var = i0Var2;
                }
                if ((j19 & 12296) != 0) {
                    if (i0Var3 != null) {
                        observableField = i0Var3.T;
                    } else {
                        observableField = null;
                    }
                    i2 = i9;
                    R(3, observableField);
                    if (observableField != null) {
                        r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                    }
                    if ((j19 & 12304) != 0) {
                        if (i0Var3 != null) {
                            observableInt3 = i0Var3.E;
                        } else {
                            observableInt3 = null;
                        }
                        r0Var = r0Var2;
                        R(4, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j2111111110 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j2111111110;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111111111 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111111111;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111111112 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111111112;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111113 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111113;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        r0Var = r0Var2;
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111111114 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111111114;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111115 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111115;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111116 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111116;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111111117 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111111117;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i2 = i9;
                }
                r0Var2 = null;
                if ((j19 & 12304) != 0) {
                    if (i0Var3 != null) {
                        observableInt3 = i0Var3.E;
                    } else {
                        observableInt3 = null;
                    }
                    r0Var = r0Var2;
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111111118 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111111118;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111119 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111119;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21111111110 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21111111110;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111111 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111111;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    r0Var = r0Var2;
                }
                if ((j19 & j6) != 0) {
                    if (i0Var3 != null) {
                        observableInt2 = i0Var3.F;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i10;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21111111112 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21111111112;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111113 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111113;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i5 = i10;
                }
                j11 = j19 & j5;
                i4 = i15;
                if (j11 != 0) {
                    if (i0Var3 != null) {
                        nVar2 = i0Var3.z;
                        if (nVar2 == null) {
                            Intrinsics.l("dishHeaderViewModel");
                            throw null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        observableInt = nVar2.o;
                    } else {
                        observableInt = null;
                    }
                    nVar = nVar2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.b;
                    } else {
                        i12 = 0;
                    }
                    if (i12 == 0) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (j11 != 0) {
                        if (z22) {
                            j16 = 524288;
                        } else {
                            j16 = 262144;
                        }
                        j19 |= j16;
                    }
                    if (z22) {
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111114 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111114;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    nVar = null;
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j21111111115 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j21111111115;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                z7 = z18;
                z6 = z19;
            }
            i0Var2 = null;
            if ((j19 & 12292) != 0) {
                if (i0Var3 != null) {
                    observableInt4 = i0Var3.N;
                } else {
                    observableInt4 = null;
                }
                i0Var = i0Var2;
                R(2, observableInt4);
                if (observableInt4 != null) {
                }
                if ((j19 & 12296) != 0) {
                    if (i0Var3 != null) {
                        observableField = i0Var3.T;
                    } else {
                        observableField = null;
                    }
                    i2 = i9;
                    R(3, observableField);
                    if (observableField != null) {
                        r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                    }
                    if ((j19 & 12304) != 0) {
                        if (i0Var3 != null) {
                            observableInt3 = i0Var3.E;
                        } else {
                            observableInt3 = null;
                        }
                        r0Var = r0Var2;
                        R(4, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j19 & j6) != 0) {
                            if (i0Var3 != null) {
                                observableInt2 = i0Var3.F;
                            } else {
                                observableInt2 = null;
                            }
                            i5 = i10;
                            R(5, observableInt2);
                            if (observableInt2 != null) {
                            }
                            j11 = j19 & j5;
                            i4 = i15;
                            if (j11 != 0) {
                                if (i0Var3 != null) {
                                    nVar2 = i0Var3.z;
                                    if (nVar2 == null) {
                                        Intrinsics.l("dishHeaderViewModel");
                                        throw null;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                                if (nVar2 != null) {
                                    observableInt = nVar2.o;
                                } else {
                                    observableInt = null;
                                }
                                nVar = nVar2;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i12 = observableInt.b;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 == 0) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (j11 != 0) {
                                    if (z22) {
                                        j16 = 524288;
                                    } else {
                                        j16 = 262144;
                                    }
                                    j19 |= j16;
                                }
                                if (z22) {
                                }
                                if ((j19 & 12544) != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean3 = i0Var3.L;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(8, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z21 = observableBoolean3.b;
                                    } else {
                                        z21 = false;
                                    }
                                    if ((j19 & 17179869184L) != 0) {
                                        if (z21) {
                                            j19 |= j4;
                                        } else {
                                            j19 |= j3;
                                        }
                                    }
                                    z10 = !z21;
                                    if ((j19 & 12544) != 0) {
                                        if (z21) {
                                            j19 |= 8589934592L;
                                        } else {
                                            j19 |= 4294967296L;
                                        }
                                    }
                                    long j21111111116 = j19;
                                    z9 = z21;
                                    observableBoolean = observableBoolean3;
                                    j12 = j21111111116;
                                } else {
                                    j12 = j19;
                                    z9 = false;
                                    z10 = false;
                                    observableBoolean = null;
                                }
                                j13 = j12 & 13056;
                                j14 = j12;
                                if (j13 != 0) {
                                    if (i0Var3 != null) {
                                        observableBoolean2 = i0Var3.M;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(9, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z20 = observableBoolean2.b;
                                    } else {
                                        z20 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z20) {
                                            j15 = j14 | 34359738368L;
                                        } else {
                                            j15 = j14 | 17179869184L;
                                        }
                                        str4 = str4;
                                        i3 = i11;
                                        z2 = z2;
                                        z11 = z11;
                                        nVar = nVar;
                                        z8 = z20;
                                        z = z;
                                        str = str;
                                        dimension = dimension;
                                        i2 = i2;
                                        j7 = j15;
                                    } else {
                                        i3 = i11;
                                        z8 = z20;
                                    }
                                    str5 = str6;
                                } else {
                                    i3 = i11;
                                    z8 = false;
                                }
                                j7 = j14;
                                str5 = str6;
                            } else {
                                nVar = null;
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21111111117 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21111111117;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            i5 = i10;
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j21111111118 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j21111111118;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21111111119 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21111111119;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        r0Var = r0Var2;
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111111110 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111111110;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111111111 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111111111;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111111112 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111111112;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j211111111113 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j211111111113;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i2 = i9;
                }
                r0Var2 = null;
                if ((j19 & 12304) != 0) {
                    if (i0Var3 != null) {
                        observableInt3 = i0Var3.E;
                    } else {
                        observableInt3 = null;
                    }
                    r0Var = r0Var2;
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j211111111114 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j211111111114;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111111115 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111111115;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111111116 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111111116;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j211111111117 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j211111111117;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    r0Var = r0Var2;
                }
                if ((j19 & j6) != 0) {
                    if (i0Var3 != null) {
                        observableInt2 = i0Var3.F;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i10;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j211111111118 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j211111111118;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j211111111119 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j211111111119;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i5 = i10;
                }
                j11 = j19 & j5;
                i4 = i15;
                if (j11 != 0) {
                    if (i0Var3 != null) {
                        nVar2 = i0Var3.z;
                        if (nVar2 == null) {
                            Intrinsics.l("dishHeaderViewModel");
                            throw null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        observableInt = nVar2.o;
                    } else {
                        observableInt = null;
                    }
                    nVar = nVar2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.b;
                    } else {
                        i12 = 0;
                    }
                    if (i12 == 0) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (j11 != 0) {
                        if (z22) {
                            j16 = 524288;
                        } else {
                            j16 = 262144;
                        }
                        j19 |= j16;
                    }
                    if (z22) {
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111111111110 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111111111110;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    nVar = null;
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j2111111111111 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j2111111111111;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                i0Var = i0Var2;
            }
            if ((j19 & 12296) != 0) {
                if (i0Var3 != null) {
                    observableField = i0Var3.T;
                } else {
                    observableField = null;
                }
                i2 = i9;
                R(3, observableField);
                if (observableField != null) {
                    r0Var2 = (in.swiggy.android.dish.dishviewmodels.r0) observableField.e();
                }
                if ((j19 & 12304) != 0) {
                    if (i0Var3 != null) {
                        observableInt3 = i0Var3.E;
                    } else {
                        observableInt3 = null;
                    }
                    r0Var = r0Var2;
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j19 & j6) != 0) {
                        if (i0Var3 != null) {
                            observableInt2 = i0Var3.F;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i10;
                        R(5, observableInt2);
                        if (observableInt2 != null) {
                        }
                        j11 = j19 & j5;
                        i4 = i15;
                        if (j11 != 0) {
                            if (i0Var3 != null) {
                                nVar2 = i0Var3.z;
                                if (nVar2 == null) {
                                    Intrinsics.l("dishHeaderViewModel");
                                    throw null;
                                }
                            } else {
                                nVar2 = null;
                            }
                            if (nVar2 != null) {
                                observableInt = nVar2.o;
                            } else {
                                observableInt = null;
                            }
                            nVar = nVar2;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i12 = observableInt.b;
                            } else {
                                i12 = 0;
                            }
                            if (i12 == 0) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            if (j11 != 0) {
                                if (z22) {
                                    j16 = 524288;
                                } else {
                                    j16 = 262144;
                                }
                                j19 |= j16;
                            }
                            if (z22) {
                            }
                            if ((j19 & 12544) != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean3 = i0Var3.L;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(8, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z21 = observableBoolean3.b;
                                } else {
                                    z21 = false;
                                }
                                if ((j19 & 17179869184L) != 0) {
                                    if (z21) {
                                        j19 |= j4;
                                    } else {
                                        j19 |= j3;
                                    }
                                }
                                z10 = !z21;
                                if ((j19 & 12544) != 0) {
                                    if (z21) {
                                        j19 |= 8589934592L;
                                    } else {
                                        j19 |= 4294967296L;
                                    }
                                }
                                long j2111111111112 = j19;
                                z9 = z21;
                                observableBoolean = observableBoolean3;
                                j12 = j2111111111112;
                            } else {
                                j12 = j19;
                                z9 = false;
                                z10 = false;
                                observableBoolean = null;
                            }
                            j13 = j12 & 13056;
                            j14 = j12;
                            if (j13 != 0) {
                                if (i0Var3 != null) {
                                    observableBoolean2 = i0Var3.M;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(9, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z20 = observableBoolean2.b;
                                } else {
                                    z20 = false;
                                }
                                if (j13 != 0) {
                                    if (z20) {
                                        j15 = j14 | 34359738368L;
                                    } else {
                                        j15 = j14 | 17179869184L;
                                    }
                                    str4 = str4;
                                    i3 = i11;
                                    z2 = z2;
                                    z11 = z11;
                                    nVar = nVar;
                                    z8 = z20;
                                    z = z;
                                    str = str;
                                    dimension = dimension;
                                    i2 = i2;
                                    j7 = j15;
                                } else {
                                    i3 = i11;
                                    z8 = z20;
                                }
                                str5 = str6;
                            } else {
                                i3 = i11;
                                z8 = false;
                            }
                            j7 = j14;
                            str5 = str6;
                        } else {
                            nVar = null;
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111111113 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111111113;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        i5 = i10;
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111111114 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111111114;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111111111115 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111111111115;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    r0Var = r0Var2;
                }
                if ((j19 & j6) != 0) {
                    if (i0Var3 != null) {
                        observableInt2 = i0Var3.F;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i10;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j2111111111116 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j2111111111116;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111111111117 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111111111117;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i5 = i10;
                }
                j11 = j19 & j5;
                i4 = i15;
                if (j11 != 0) {
                    if (i0Var3 != null) {
                        nVar2 = i0Var3.z;
                        if (nVar2 == null) {
                            Intrinsics.l("dishHeaderViewModel");
                            throw null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        observableInt = nVar2.o;
                    } else {
                        observableInt = null;
                    }
                    nVar = nVar2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.b;
                    } else {
                        i12 = 0;
                    }
                    if (i12 == 0) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (j11 != 0) {
                        if (z22) {
                            j16 = 524288;
                        } else {
                            j16 = 262144;
                        }
                        j19 |= j16;
                    }
                    if (z22) {
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j2111111111118 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j2111111111118;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    nVar = null;
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j2111111111119 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j2111111111119;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                i2 = i9;
            }
            r0Var2 = null;
            if ((j19 & 12304) != 0) {
                if (i0Var3 != null) {
                    observableInt3 = i0Var3.E;
                } else {
                    observableInt3 = null;
                }
                r0Var = r0Var2;
                R(4, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j19 & j6) != 0) {
                    if (i0Var3 != null) {
                        observableInt2 = i0Var3.F;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i10;
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                    }
                    j11 = j19 & j5;
                    i4 = i15;
                    if (j11 != 0) {
                        if (i0Var3 != null) {
                            nVar2 = i0Var3.z;
                            if (nVar2 == null) {
                                Intrinsics.l("dishHeaderViewModel");
                                throw null;
                            }
                        } else {
                            nVar2 = null;
                        }
                        if (nVar2 != null) {
                            observableInt = nVar2.o;
                        } else {
                            observableInt = null;
                        }
                        nVar = nVar2;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                        if (i12 == 0) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (j11 != 0) {
                            if (z22) {
                                j16 = 524288;
                            } else {
                                j16 = 262144;
                            }
                            j19 |= j16;
                        }
                        if (z22) {
                        }
                        if ((j19 & 12544) != 0) {
                            if (i0Var3 != null) {
                                observableBoolean3 = i0Var3.L;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(8, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z21 = observableBoolean3.b;
                            } else {
                                z21 = false;
                            }
                            if ((j19 & 17179869184L) != 0) {
                                if (z21) {
                                    j19 |= j4;
                                } else {
                                    j19 |= j3;
                                }
                            }
                            z10 = !z21;
                            if ((j19 & 12544) != 0) {
                                if (z21) {
                                    j19 |= 8589934592L;
                                } else {
                                    j19 |= 4294967296L;
                                }
                            }
                            long j21111111111110 = j19;
                            z9 = z21;
                            observableBoolean = observableBoolean3;
                            j12 = j21111111111110;
                        } else {
                            j12 = j19;
                            z9 = false;
                            z10 = false;
                            observableBoolean = null;
                        }
                        j13 = j12 & 13056;
                        j14 = j12;
                        if (j13 != 0) {
                            if (i0Var3 != null) {
                                observableBoolean2 = i0Var3.M;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(9, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z20 = observableBoolean2.b;
                            } else {
                                z20 = false;
                            }
                            if (j13 != 0) {
                                if (z20) {
                                    j15 = j14 | 34359738368L;
                                } else {
                                    j15 = j14 | 17179869184L;
                                }
                                str4 = str4;
                                i3 = i11;
                                z2 = z2;
                                z11 = z11;
                                nVar = nVar;
                                z8 = z20;
                                z = z;
                                str = str;
                                dimension = dimension;
                                i2 = i2;
                                j7 = j15;
                            } else {
                                i3 = i11;
                                z8 = z20;
                            }
                            str5 = str6;
                        } else {
                            i3 = i11;
                            z8 = false;
                        }
                        j7 = j14;
                        str5 = str6;
                    } else {
                        nVar = null;
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111111111 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111111111;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    i5 = i10;
                }
                j11 = j19 & j5;
                i4 = i15;
                if (j11 != 0) {
                    if (i0Var3 != null) {
                        nVar2 = i0Var3.z;
                        if (nVar2 == null) {
                            Intrinsics.l("dishHeaderViewModel");
                            throw null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        observableInt = nVar2.o;
                    } else {
                        observableInt = null;
                    }
                    nVar = nVar2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.b;
                    } else {
                        i12 = 0;
                    }
                    if (i12 == 0) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (j11 != 0) {
                        if (z22) {
                            j16 = 524288;
                        } else {
                            j16 = 262144;
                        }
                        j19 |= j16;
                    }
                    if (z22) {
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111111112 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111111112;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    nVar = null;
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j21111111111113 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j21111111111113;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                r0Var = r0Var2;
            }
            if ((j19 & j6) != 0) {
                if (i0Var3 != null) {
                    observableInt2 = i0Var3.F;
                } else {
                    observableInt2 = null;
                }
                i5 = i10;
                R(5, observableInt2);
                if (observableInt2 != null) {
                }
                j11 = j19 & j5;
                i4 = i15;
                if (j11 != 0) {
                    if (i0Var3 != null) {
                        nVar2 = i0Var3.z;
                        if (nVar2 == null) {
                            Intrinsics.l("dishHeaderViewModel");
                            throw null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (nVar2 != null) {
                        observableInt = nVar2.o;
                    } else {
                        observableInt = null;
                    }
                    nVar = nVar2;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i12 = observableInt.b;
                    } else {
                        i12 = 0;
                    }
                    if (i12 == 0) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    if (j11 != 0) {
                        if (z22) {
                            j16 = 524288;
                        } else {
                            j16 = 262144;
                        }
                        j19 |= j16;
                    }
                    if (z22) {
                    }
                    if ((j19 & 12544) != 0) {
                        if (i0Var3 != null) {
                            observableBoolean3 = i0Var3.L;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(8, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z21 = observableBoolean3.b;
                        } else {
                            z21 = false;
                        }
                        if ((j19 & 17179869184L) != 0) {
                            if (z21) {
                                j19 |= j4;
                            } else {
                                j19 |= j3;
                            }
                        }
                        z10 = !z21;
                        if ((j19 & 12544) != 0) {
                            if (z21) {
                                j19 |= 8589934592L;
                            } else {
                                j19 |= 4294967296L;
                            }
                        }
                        long j21111111111114 = j19;
                        z9 = z21;
                        observableBoolean = observableBoolean3;
                        j12 = j21111111111114;
                    } else {
                        j12 = j19;
                        z9 = false;
                        z10 = false;
                        observableBoolean = null;
                    }
                    j13 = j12 & 13056;
                    j14 = j12;
                    if (j13 != 0) {
                        if (i0Var3 != null) {
                            observableBoolean2 = i0Var3.M;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(9, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z20 = observableBoolean2.b;
                        } else {
                            z20 = false;
                        }
                        if (j13 != 0) {
                            if (z20) {
                                j15 = j14 | 34359738368L;
                            } else {
                                j15 = j14 | 17179869184L;
                            }
                            str4 = str4;
                            i3 = i11;
                            z2 = z2;
                            z11 = z11;
                            nVar = nVar;
                            z8 = z20;
                            z = z;
                            str = str;
                            dimension = dimension;
                            i2 = i2;
                            j7 = j15;
                        } else {
                            i3 = i11;
                            z8 = z20;
                        }
                        str5 = str6;
                    } else {
                        i3 = i11;
                        z8 = false;
                    }
                    j7 = j14;
                    str5 = str6;
                } else {
                    nVar = null;
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j21111111111115 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j21111111111115;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                i5 = i10;
            }
            j11 = j19 & j5;
            i4 = i15;
            if (j11 != 0) {
                if (i0Var3 != null) {
                    nVar2 = i0Var3.z;
                    if (nVar2 == null) {
                        Intrinsics.l("dishHeaderViewModel");
                        throw null;
                    }
                } else {
                    nVar2 = null;
                }
                if (nVar2 != null) {
                    observableInt = nVar2.o;
                } else {
                    observableInt = null;
                }
                nVar = nVar2;
                R(11, observableInt);
                if (observableInt != null) {
                    i12 = observableInt.b;
                } else {
                    i12 = 0;
                }
                if (i12 == 0) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                if (j11 != 0) {
                    if (z22) {
                        j16 = 524288;
                    } else {
                        j16 = 262144;
                    }
                    j19 |= j16;
                }
                if (z22) {
                }
                if ((j19 & 12544) != 0) {
                    if (i0Var3 != null) {
                        observableBoolean3 = i0Var3.L;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z21 = observableBoolean3.b;
                    } else {
                        z21 = false;
                    }
                    if ((j19 & 17179869184L) != 0) {
                        if (z21) {
                            j19 |= j4;
                        } else {
                            j19 |= j3;
                        }
                    }
                    z10 = !z21;
                    if ((j19 & 12544) != 0) {
                        if (z21) {
                            j19 |= 8589934592L;
                        } else {
                            j19 |= 4294967296L;
                        }
                    }
                    long j21111111111116 = j19;
                    z9 = z21;
                    observableBoolean = observableBoolean3;
                    j12 = j21111111111116;
                } else {
                    j12 = j19;
                    z9 = false;
                    z10 = false;
                    observableBoolean = null;
                }
                j13 = j12 & 13056;
                j14 = j12;
                if (j13 != 0) {
                    if (i0Var3 != null) {
                        observableBoolean2 = i0Var3.M;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(9, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z20 = observableBoolean2.b;
                    } else {
                        z20 = false;
                    }
                    if (j13 != 0) {
                        if (z20) {
                            j15 = j14 | 34359738368L;
                        } else {
                            j15 = j14 | 17179869184L;
                        }
                        str4 = str4;
                        i3 = i11;
                        z2 = z2;
                        z11 = z11;
                        nVar = nVar;
                        z8 = z20;
                        z = z;
                        str = str;
                        dimension = dimension;
                        i2 = i2;
                        j7 = j15;
                    } else {
                        i3 = i11;
                        z8 = z20;
                    }
                    str5 = str6;
                } else {
                    i3 = i11;
                    z8 = false;
                }
                j7 = j14;
                str5 = str6;
            } else {
                nVar = null;
            }
            if ((j19 & 12544) != 0) {
                if (i0Var3 != null) {
                    observableBoolean3 = i0Var3.L;
                } else {
                    observableBoolean3 = null;
                }
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                    z21 = observableBoolean3.b;
                } else {
                    z21 = false;
                }
                if ((j19 & 17179869184L) != 0) {
                    if (z21) {
                        j19 |= j4;
                    } else {
                        j19 |= j3;
                    }
                }
                z10 = !z21;
                if ((j19 & 12544) != 0) {
                    if (z21) {
                        j19 |= 8589934592L;
                    } else {
                        j19 |= 4294967296L;
                    }
                }
                long j21111111111117 = j19;
                z9 = z21;
                observableBoolean = observableBoolean3;
                j12 = j21111111111117;
            } else {
                j12 = j19;
                z9 = false;
                z10 = false;
                observableBoolean = null;
            }
            j13 = j12 & 13056;
            j14 = j12;
            if (j13 != 0) {
                if (i0Var3 != null) {
                    observableBoolean2 = i0Var3.M;
                } else {
                    observableBoolean2 = null;
                }
                R(9, observableBoolean2);
                if (observableBoolean2 != null) {
                    z20 = observableBoolean2.b;
                } else {
                    z20 = false;
                }
                if (j13 != 0) {
                    if (z20) {
                        j15 = j14 | 34359738368L;
                    } else {
                        j15 = j14 | 17179869184L;
                    }
                    str4 = str4;
                    i3 = i11;
                    z2 = z2;
                    z11 = z11;
                    nVar = nVar;
                    z8 = z20;
                    z = z;
                    str = str;
                    dimension = dimension;
                    i2 = i2;
                    j7 = j15;
                } else {
                    i3 = i11;
                    z8 = z20;
                }
                str5 = str6;
            } else {
                i3 = i11;
                z8 = false;
            }
            j7 = j14;
            str5 = str6;
        } else {
            j3 = 4194304;
            j4 = 8388608;
            j5 = 14336;
            j6 = 12320;
            str = null;
            nVar = null;
            eVar = null;
            fVar = null;
            spannableString = null;
            str2 = null;
            h1Var = null;
            r0Var = null;
            i0Var = null;
            mVar = null;
            observableBoolean = null;
            str3 = null;
            str4 = null;
            str5 = null;
            j7 = j2;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            z5 = false;
            z6 = false;
            z7 = false;
            i3 = 0;
            z8 = false;
            i4 = 0;
            i5 = 0;
            z9 = false;
            z10 = false;
            z11 = false;
        }
        if ((j7 & 25769803776L) != 0) {
            if ((j7 & 8589934592L) != 0) {
                if (i0Var3 != null) {
                    z6 = i0Var3.p0;
                }
                if ((j7 & 12800) != 0) {
                    j9 = z6 ? j7 | 32768 : j7 | 16384;
                } else {
                    j9 = j7;
                }
                if ((j9 & 12288) != 0) {
                    j8 = z6 ? j9 | 131072 : j9 | 65536;
                } else {
                    j8 = j9;
                }
                z16 = !z6;
            } else {
                j8 = j7;
                z16 = false;
            }
            long j30 = j8 & 17179869184L;
            if (j30 != 0) {
                z12 = z16;
                ObservableBoolean observableBoolean5 = i0Var3 != null ? i0Var3.L : observableBoolean;
                R(8, observableBoolean5);
                if (observableBoolean5 != null) {
                    z9 = observableBoolean5.b;
                }
                if (j30 != 0) {
                    j8 = z9 ? j8 | j4 : j8 | j3;
                }
                if (!z9) {
                    i6 = 8;
                }
            } else {
                str = str;
                z12 = z16;
            }
            i6 = 0;
        } else {
            str = str;
            dimension = dimension;
            j8 = j7;
            i6 = 0;
            z12 = false;
        }
        if ((j8 & 12544) == 0 || !z10) {
            z12 = false;
        }
        if ((j8 & 13056) == 0) {
            i6 = 0;
        } else if (z8) {
            i6 = 4;
        }
        long j31 = j8 & 65536;
        if (j31 != 0) {
            z13 = !z;
            if (j31 != 0) {
                j8 = !z ? j8 | 2147483648L : j8 | FileUtils.ONE_GB;
            }
        } else {
            z13 = false;
        }
        boolean z33 = (j8 & 32768) != 0 ? !z8 : false;
        if ((j8 & 12800) != 0) {
            if (!z6) {
                z33 = false;
            }
            z14 = z33;
        } else {
            z14 = false;
        }
        if ((j8 & 2147483648L) != 0) {
            if (i0Var3 != null) {
                mVar2 = i0Var3.A;
                if (mVar2 == null) {
                    Intrinsics.l("dishGridRatingViewModel");
                    throw null;
                }
            } else {
                mVar2 = mVar;
            }
            String str13 = mVar2 != null ? mVar2.f43621a : null;
            z15 = !(str13 != null ? str13.isEmpty() : false);
        } else {
            mVar2 = mVar;
            z15 = false;
        }
        long j32 = j8 & 65536;
        if (j32 == 0) {
            i7 = 0;
        } else {
            if (!z13) {
                z15 = false;
            }
            if (j32 != 0) {
                j8 |= z15 ? 33554432L : 16777216L;
            }
            if (z15) {
                i7 = 0;
            } else {
                i7 = 8;
            }
        }
        long j33 = j8 & 12288;
        if (j33 != 0) {
            if (z6) {
                i7 = 8;
            }
            i8 = i7;
        } else {
            i8 = 0;
        }
        if (j33 != 0) {
            this.w.setDataModel(fVar);
            com.facebook.appevents.c.z0(this.w, z3);
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z2);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(225, i0Var3);
            }
            kotlin.jvm.internal.m.i0(this.y, f2);
            kotlin.jvm.internal.m.f0(this.y, f3);
            com.facebook.appevents.c.o0(this.y, h1Var);
            com.bumptech.glide.d.y0(this.A, str2);
            this.B.setDataModel(eVar);
            this.C.a0(mVar2);
            this.D.a0(mVar2);
            this.E.setDataModel(eVar);
            this.F.c0(nVar);
            com.facebook.appevents.c.z0(this.G, z4);
            com.facebook.appevents.c.o0(this.G, h1Var);
            com.google.android.play.core.splitinstall.l.P(this.G, str3, str4, Boolean.valueOf(z5), Boolean.TRUE, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.H, spannableString);
            com.facebook.appevents.c.z0(this.H, z);
            com.bumptech.glide.d.y0(this.I, str);
            kotlin.jvm.internal.m.j0(this.I, dimension);
            com.bumptech.glide.d.y0(this.J, str5);
            boolean z34 = z11;
            com.facebook.appevents.c.z0(this.J, z34);
            com.facebook.appevents.c.z0(this.K, z34);
            kotlin.jvm.internal.m.d(this.L, i8);
        }
        if ((j8 & 12290) != 0) {
            this.w.l(i0Var);
        }
        if ((j8 & 12304) != 0) {
            kotlin.jvm.internal.m.k0(i5, this.y);
        }
        if ((j8 & j6) != 0) {
            int i16 = i4;
            kotlin.jvm.internal.m.c0(i16, this.y);
            kotlin.jvm.internal.m.c0(i16, this.z);
        }
        if ((j8 & 12800) != 0) {
            com.facebook.appevents.c.z0(this.B, z14);
            com.facebook.appevents.c.z0(this.E, z8);
        }
        if ((j8 & 12544) != 0) {
            this.C.Z(Boolean.valueOf(z12));
        }
        if ((j8 & 13056) != 0) {
            kotlin.jvm.internal.m.d(this.D.f10142e, i6);
        }
        if ((j8 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.F.f10142e, i3);
        }
        if ((j8 & 12289) != 0) {
            in.swiggy.android.discovery.services.b0.Y(this.I, z7);
        }
        if ((j8 & 12296) != 0 && this.M.m()) {
            ((androidx.databinding.z) this.M.b).N(225, r0Var);
        }
        if ((j8 & 12292) != 0 && !this.M.m()) {
            kotlin.jvm.internal.m.d((ViewStub) this.M.f6552a, i2);
        }
        this.F.h();
        this.D.h();
        this.C.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.M.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.F.p() || this.D.p() || this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = 8192L;
        }
        this.F.t();
        this.D.t();
        this.C.t();
        C();
    }
}
