package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.commonsui.view.RoundedFrameLayout;
import in.swiggy.android.customisationsheets.sheets.ui.DlsCustomEllipsisTextView;
import in.swiggy.android.dish.badge.OneColDishBadgeSlotProvider$BadgePosition;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z S;
    public static final SparseIntArray T;
    public final BadgeSlotView A;
    public final BadgeSlotView B;
    public final BadgeSlotView C;
    public final DlsCustomEllipsisTextView D;
    public final LinearLayout E;
    public final w F;
    public final androidx.compose.runtime.internal.b G;
    public final a0 H;
    public final AppCompatImageView I;
    public final ShapeableImageView J;
    public final DlsTextView K;
    public final ConstraintLayout L;
    public final c0 M;
    public final ShapeableImageView N;
    public in.swiggy.android.dish.dishviewmodels.c0 O;
    public final UnavailableItemButton P;
    public p Q;
    public long R;
    public final AddItemButton w;
    public final androidx.compose.runtime.internal.b x;
    public final RoundedFrameLayout y;
    public final BadgeSlotView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(22);
        S = zVar;
        zVar.Q(0, new String[]{"layout_dish_v4_header_layout", "layout_dish_v4_name_layout", "layout_dish_rating_layout"}, new int[]{16, 17, 18}, new int[]{in.swiggy.android.dish.h.layout_dish_v4_header_layout, in.swiggy.android.dish.h.layout_dish_v4_name_layout, in.swiggy.android.dish.h.layout_dish_rating_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.guiltFree_tag, 10);
        sparseIntArray.put(in.swiggy.android.dish.g.allergen_info, 15);
        sparseIntArray.put(in.swiggy.android.dish.g.add_layout, 19);
        sparseIntArray.put(in.swiggy.android.dish.g.tags_layout, 20);
        sparseIntArray.put(in.swiggy.android.dish.g.item_chevron_icon, 21);
    }

    public e0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 22, S, T);
        AddItemButton addItemButton = (AddItemButton) objArrX[7];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[15]);
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) objArrX[3];
        BadgeSlotView badgeSlotView = (BadgeSlotView) objArrX[11];
        BadgeSlotView badgeSlotView2 = (BadgeSlotView) objArrX[9];
        BadgeSlotView badgeSlotView3 = (BadgeSlotView) objArrX[5];
        BadgeSlotView badgeSlotView4 = (BadgeSlotView) objArrX[6];
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView = (DlsCustomEllipsisTextView) objArrX[14];
        LinearLayout linearLayout = (LinearLayout) objArrX[12];
        w wVar = (w) objArrX[18];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[10]);
        a0 a0Var = (a0) objArrX[16];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[13];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        c0 c0Var = (c0) objArrX[17];
        ShapeableImageView shapeableImageView2 = (ShapeableImageView) objArrX[2];
        super(19, view, gVar);
        this.w = addItemButton;
        this.x = bVar;
        this.y = roundedFrameLayout;
        this.z = badgeSlotView;
        this.A = badgeSlotView2;
        this.B = badgeSlotView3;
        this.C = badgeSlotView4;
        this.D = dlsCustomEllipsisTextView;
        this.E = linearLayout;
        this.F = wVar;
        this.G = bVar2;
        this.H = a0Var;
        this.I = appCompatImageView;
        this.J = shapeableImageView;
        this.K = dlsTextView;
        this.L = constraintLayout;
        this.M = c0Var;
        this.N = shapeableImageView2;
        this.R = -1L;
        addItemButton.setTag(null);
        bVar.f6555e = this;
        roundedFrameLayout.setTag(null);
        badgeSlotView.setTag(null);
        badgeSlotView2.setTag(null);
        badgeSlotView3.setTag(null);
        badgeSlotView4.setTag(null);
        dlsCustomEllipsisTextView.setTag(null);
        linearLayout.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        bVar2.f6555e = this;
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        appCompatImageView.setTag(null);
        shapeableImageView.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) objArrX[8];
        this.P = unavailableItemButton;
        unavailableItemButton.setTag(null);
        if (c0Var != null) {
            c0Var.f10148k = this;
        }
        shapeableImageView2.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.M.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.O = (in.swiggy.android.dish.dishviewmodels.c0) obj;
        synchronized (this) {
            this.R |= 524288;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0249  */
    /* JADX WARN: Code duplicated, block: B:105:0x0255  */
    /* JADX WARN: Code duplicated, block: B:106:0x0259  */
    /* JADX WARN: Code duplicated, block: B:109:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0269  */
    /* JADX WARN: Code duplicated, block: B:111:0x026e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0274 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0276  */
    /* JADX WARN: Code duplicated, block: B:116:0x0279  */
    /* JADX WARN: Code duplicated, block: B:117:0x027f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x028b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0294  */
    /* JADX WARN: Code duplicated, block: B:124:0x0298  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:136:0x0305  */
    /* JADX WARN: Code duplicated, block: B:138:0x0309  */
    /* JADX WARN: Code duplicated, block: B:139:0x0310  */
    /* JADX WARN: Code duplicated, block: B:141:0x031f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0335  */
    /* JADX WARN: Code duplicated, block: B:146:0x0339  */
    /* JADX WARN: Code duplicated, block: B:148:0x033e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0348  */
    /* JADX WARN: Code duplicated, block: B:152:0x034b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0359 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x035b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0360  */
    /* JADX WARN: Code duplicated, block: B:162:0x036a  */
    /* JADX WARN: Code duplicated, block: B:163:0x036d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0371 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x0373  */
    /* JADX WARN: Code duplicated, block: B:168:0x037c  */
    /* JADX WARN: Code duplicated, block: B:169:0x0382  */
    /* JADX WARN: Code duplicated, block: B:172:0x038e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x0390  */
    /* JADX WARN: Code duplicated, block: B:174:0x0393  */
    /* JADX WARN: Code duplicated, block: B:177:0x039c  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:187:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:188:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:198:0x03da  */
    /* JADX WARN: Code duplicated, block: B:199:0x042b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0172  */
    /* JADX WARN: Code duplicated, block: B:38:0x0177  */
    /* JADX WARN: Code duplicated, block: B:41:0x0180  */
    /* JADX WARN: Code duplicated, block: B:42:0x0187  */
    /* JADX WARN: Code duplicated, block: B:46:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0193  */
    /* JADX WARN: Code duplicated, block: B:49:0x0199  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01be  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x01db  */
    /* JADX WARN: Code duplicated, block: B:73:0x01df  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0200  */
    /* JADX WARN: Code duplicated, block: B:86:0x0215  */
    /* JADX WARN: Code duplicated, block: B:89:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0225  */
    /* JADX WARN: Code duplicated, block: B:92:0x022b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0231  */
    /* JADX WARN: Code duplicated, block: B:95:0x0234  */
    /* JADX WARN: Code duplicated, block: B:97:0x0238  */
    /* JADX WARN: Code duplicated, block: B:98:0x023d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int iIntValue;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean zIsEmpty;
        boolean zBooleanValue;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str;
        in.swiggy.android.dish.badge.h hVar;
        in.swiggy.android.dls.addbutton.f fVar;
        Function0 function0;
        in.swiggy.android.dish.dishviewmodels.n nVar;
        in.swiggy.android.menucommons.viewmodel.b bVar;
        p pVar;
        com.google.android.exoplayer2.text.pgs.c cVar;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar2;
        String str2;
        String str3;
        String str4;
        String str5;
        in.swiggy.android.dish.dishviewmodels.g gVar;
        in.swiggy.android.dish.dishviewmodels.q qVar;
        String str6;
        in.swiggy.android.dls.imageloading.g gVar2;
        in.swiggy.android.dls.imageloading.h hVar2;
        in.swiggy.dls.common_component_kit.model.l lVar;
        String str7;
        long j8;
        float fFloatValue;
        float f2;
        float f3;
        int i8;
        in.swiggy.android.dish.dishviewmodels.l lVar2;
        boolean zG;
        boolean z11;
        boolean z12;
        boolean z13;
        String str8;
        boolean z14;
        boolean z15;
        int i9;
        boolean z16;
        boolean z17;
        int iIntValue2;
        int iIntValue3;
        boolean zD4;
        boolean zO4;
        boolean zIsEmpty2;
        boolean z18;
        String str9;
        in.swiggy.android.dish.badge.h hVar3;
        String str10;
        String str11;
        String str12;
        String str13;
        in.swiggy.android.dls.addbutton.f fVar2;
        com.google.android.exoplayer2.text.pgs.c cVar3;
        p pVar2;
        in.swiggy.android.dish.dishviewmodels.q qVarH4;
        in.swiggy.android.menucommons.viewmodel.b bVarI4;
        in.swiggy.android.dish.dishviewmodels.n nVarG4;
        Function0 function0K4;
        String str14;
        in.swiggy.android.dish.badge.h hVar4;
        int i10;
        in.swiggy.android.dish.dishviewmodels.g gVar3;
        in.swiggy.android.dish.dishviewmodels.g gVar4;
        boolean z19;
        boolean z20;
        in.swiggy.android.dish.dishviewmodels.l lVar3;
        in.swiggy.android.dish.dishviewmodels.l lVar4;
        int i11;
        long j9;
        int i12;
        boolean z21;
        boolean z22;
        long j10;
        boolean z23;
        long j11;
        boolean z24;
        long j12;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar4;
        in.swiggy.dls.common_component_kit.model.l lVar5;
        String str15;
        in.swiggy.android.dls.imageloading.h hVar5;
        in.swiggy.android.dls.imageloading.g gVar5;
        float fD;
        float f4;
        in.swiggy.dls.common_component_kit.model.l lVar6;
        int i13;
        long j13;
        int i14;
        long j14;
        boolean z25;
        long j15;
        String str16;
        String str17;
        int i15;
        int i16;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        boolean z26;
        ObservableInt observableInt3;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar5;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        Float f5;
        Float f6;
        String str18;
        boolean zV4;
        ObservableBoolean observableBoolean2;
        String str19;
        boolean z27;
        boolean zIsEmpty3;
        long j16;
        long j17;
        ObservableInt observableInt4;
        ObservableField observableField6;
        ObservableBoolean observableBoolean3;
        ObservableField observableField7;
        synchronized (this) {
            j2 = this.R;
            this.R = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.O;
        boolean z28 = false;
        if ((2093046 & j2) != 0) {
            j3 = 1835008;
            if ((j2 & 1572864) != 0) {
                if (c0Var != null) {
                    iIntValue2 = ((Number) c0Var.x2.getF87262a()).intValue();
                    fFloatValue = ((Number) c0Var.C2.getF87262a()).floatValue();
                    qVarH4 = c0Var.h4();
                    bVarI4 = c0Var.i4();
                    nVarG4 = c0Var.g4();
                    j4 = 1703936;
                    str12 = c0Var.v;
                    str13 = (String) c0Var.X2.getF87262a();
                    j5 = 1638400;
                    iIntValue3 = ((Number) c0Var.P2.getF87262a()).intValue();
                    fVar2 = (in.swiggy.android.dls.addbutton.f) c0Var.l3.getF87262a();
                    function0K4 = c0Var.k4();
                    j6 = 268435456;
                    cVar3 = c0Var.j3;
                    iIntValue = ((Number) c0Var.R2.getF87262a()).intValue();
                    j7 = 1605632;
                    pVar2 = this.Q;
                    if (pVar2 == null) {
                        pVar2 = new p(5);
                        this.Q = pVar2;
                    }
                    pVar2.b = c0Var;
                    str11 = (String) c0Var.D2.getF87262a();
                    zD4 = c0Var.d4();
                    zBooleanValue = ((Boolean) c0Var.L2.getF87262a()).booleanValue();
                    str10 = c0Var.s;
                    zO4 = c0Var.o4();
                    str9 = (String) c0Var.E2.getF87262a();
                    hVar3 = (in.swiggy.android.dish.badge.h) c0Var.A2.getF87262a();
                } else {
                    j4 = 1703936;
                    j5 = 1638400;
                    j6 = 268435456;
                    j7 = 1605632;
                    zBooleanValue = false;
                    iIntValue2 = 0;
                    iIntValue3 = 0;
                    iIntValue = 0;
                    zD4 = false;
                    zO4 = false;
                    str9 = null;
                    hVar3 = null;
                    str10 = null;
                    str11 = null;
                    str12 = null;
                    str13 = null;
                    fVar2 = null;
                    cVar3 = null;
                    pVar2 = null;
                    qVarH4 = null;
                    bVarI4 = null;
                    nVarG4 = null;
                    function0K4 = null;
                    fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                zIsEmpty2 = str13 != null ? str13.isEmpty() : false;
                z18 = !zIsEmpty2;
            } else {
                j2 = j2;
                j4 = 1703936;
                j5 = 1638400;
                j6 = 268435456;
                j7 = 1605632;
                zBooleanValue = false;
                iIntValue2 = 0;
                iIntValue3 = 0;
                iIntValue = 0;
                zD4 = false;
                zO4 = false;
                zIsEmpty2 = false;
                z18 = false;
                str9 = null;
                hVar3 = null;
                str10 = null;
                str11 = null;
                str12 = null;
                str13 = null;
                fVar2 = null;
                cVar3 = null;
                pVar2 = null;
                qVarH4 = null;
                bVarI4 = null;
                nVarG4 = null;
                function0K4 = null;
                fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 1572866) != 0) {
                str14 = str9;
                ObservableInt observableInt5 = c0Var != null ? c0Var.i2 : null;
                hVar4 = hVar3;
                R(1, observableInt5);
                if (observableInt5 != null) {
                    i10 = observableInt5.b;
                }
                if ((j2 & 1572868) != 0) {
                    if (c0Var != null) {
                        observableField7 = c0Var.W1;
                    } else {
                        observableField7 = null;
                    }
                    i7 = i10;
                    R(2, observableField7);
                    if (observableField7 != null) {
                        gVar3 = (in.swiggy.android.dish.dishviewmodels.g) observableField7.e();
                    }
                    if ((j2 & 1572880) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.w2;
                        } else {
                            observableBoolean3 = null;
                        }
                        gVar4 = gVar3;
                        R(4, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z19 = observableBoolean3.b;
                        }
                        if ((j2 & 1572928) != 0) {
                            if (c0Var != null) {
                                observableField6 = c0Var.V1;
                            } else {
                                observableField6 = null;
                            }
                            z3 = z19;
                            R(6, observableField6);
                            if (observableField6 != null) {
                                lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                            } else {
                                lVar3 = null;
                            }
                            if (lVar3 != null) {
                                z20 = lVar3.b;
                            } else {
                                z20 = false;
                            }
                        } else {
                            z3 = z19;
                            z20 = false;
                            lVar3 = null;
                        }
                        if ((j2 & 1572992) != 0) {
                            lVar4 = lVar3;
                            if (c0Var != null) {
                                observableInt4 = c0Var.h2;
                            } else {
                                observableInt4 = null;
                            }
                            z5 = z20;
                            R(7, observableInt4);
                            if (observableInt4 != null) {
                                i11 = observableInt4.b;
                            }
                            j9 = j2 & 1573120;
                            i12 = i11;
                            if (j9 != 0) {
                                if (c0Var != null) {
                                    ObservableBoolean observableBoolean4 = c0Var.m2;
                                    String strE4 = c0Var.e4();
                                    z21 = c0Var.w;
                                    observableBoolean2 = observableBoolean4;
                                    str19 = strE4;
                                } else {
                                    z21 = false;
                                    observableBoolean2 = null;
                                    str19 = null;
                                }
                                R(8, observableBoolean2);
                                if (j9 != 0) {
                                    if (z21) {
                                        j17 = 16777216;
                                    } else {
                                        j17 = 8388608;
                                    }
                                    j2 |= j17;
                                }
                                if (observableBoolean2 != null) {
                                    z27 = observableBoolean2.b;
                                } else {
                                    z27 = false;
                                }
                                if (str19 != null) {
                                    zIsEmpty3 = str19.isEmpty();
                                } else {
                                    zIsEmpty3 = false;
                                }
                                z22 = !zIsEmpty3;
                                if ((j2 & 1573120) != 0) {
                                    if (zIsEmpty3) {
                                        j16 = 33554432;
                                    } else {
                                        j16 = 67108864;
                                    }
                                    j2 |= j16;
                                }
                                long j18 = j2;
                                z23 = z27;
                                j10 = j18;
                            } else {
                                z21 = false;
                                z22 = false;
                                j10 = j2;
                                z23 = false;
                            }
                            j11 = j10 & 1574912;
                            if (j11 != 0) {
                                if (c0Var != null) {
                                    zV4 = c0Var.v4();
                                } else {
                                    zV4 = false;
                                }
                                z24 = !zV4;
                                if (j11 != 0) {
                                    if (zV4) {
                                        j10 |= 2097152;
                                    } else {
                                        j10 |= 4194304;
                                    }
                                }
                            } else {
                                z24 = false;
                            }
                            j12 = j10;
                            if ((j10 & 1582624) != 0) {
                                if (c0Var != null) {
                                    cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                                } else {
                                    cVar5 = null;
                                }
                                if (cVar5 != null) {
                                    ObservableField observableField8 = cVar5.f81045f;
                                    gVar5 = cVar5.b;
                                    ObservableField observableField9 = cVar5.f81042c;
                                    ObservableField observableField10 = cVar5.f81043d;
                                    ObservableField observableField11 = cVar5.f81044e;
                                    hVar5 = cVar5.f81041a;
                                    observableField3 = observableField8;
                                    observableField2 = observableField9;
                                    observableField4 = observableField10;
                                    observableField5 = observableField11;
                                } else {
                                    observableField2 = null;
                                    observableField3 = null;
                                    observableField4 = null;
                                    observableField5 = null;
                                    hVar5 = null;
                                    gVar5 = null;
                                }
                                R(5, observableField3);
                                R(9, observableField2);
                                R(10, observableField4);
                                R(13, observableField5);
                                if (observableField3 != null) {
                                    lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                                } else {
                                    lVar5 = null;
                                }
                                if (observableField2 != null) {
                                    f5 = (Float) observableField2.e();
                                } else {
                                    f5 = null;
                                }
                                if (observableField4 != null) {
                                    f6 = (Float) observableField4.e();
                                } else {
                                    f6 = null;
                                }
                                if (observableField5 != null) {
                                    str18 = (String) observableField5.e();
                                } else {
                                    str18 = null;
                                }
                                float fD2 = androidx.databinding.z.D(f5);
                                fD = androidx.databinding.z.D(f6);
                                str15 = str18;
                                f4 = fD2;
                                cVar4 = cVar5;
                            } else {
                                zBooleanValue = zBooleanValue;
                                str10 = str10;
                                cVar4 = null;
                                lVar5 = null;
                                str15 = null;
                                hVar5 = null;
                                gVar5 = null;
                                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            if ((j12 & 1589248) != 0) {
                                cVar2 = cVar4;
                                if (c0Var != null) {
                                    observableInt3 = c0Var.x;
                                } else {
                                    observableInt3 = null;
                                }
                                lVar6 = lVar5;
                                R(14, observableInt3);
                                if (observableInt3 != null) {
                                    i13 = observableInt3.b;
                                }
                                j13 = j12 & j7;
                                i14 = i13;
                                if (j13 != 0) {
                                    if (c0Var != null) {
                                        observableBoolean = c0Var.e2;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(15, observableBoolean);
                                    if (observableBoolean != null) {
                                        z26 = observableBoolean.b;
                                    } else {
                                        z26 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z26) {
                                            j12 |= j6;
                                        } else {
                                            j12 |= 134217728;
                                        }
                                    }
                                    long j19 = j12;
                                    z25 = z26;
                                    j14 = j19;
                                } else {
                                    j14 = j12;
                                    z25 = false;
                                }
                                j15 = j14;
                                if ((j14 & j5) == 0) {
                                    str16 = null;
                                } else {
                                    if (c0Var != null) {
                                        observableField = c0Var.o2;
                                    } else {
                                        observableField = null;
                                    }
                                    R(16, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    } else {
                                        str16 = null;
                                    }
                                }
                                if ((j15 & j4) != 0) {
                                    if (c0Var != null) {
                                        observableInt2 = c0Var.f3;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    str17 = str16;
                                    R(17, observableInt2);
                                    if (observableInt2 != null) {
                                        i15 = observableInt2.b;
                                    }
                                    if ((j15 & 1835008) != 0) {
                                        if (c0Var != null) {
                                            observableInt = c0Var.g2;
                                        } else {
                                            observableInt = null;
                                        }
                                        i16 = i15;
                                        R(18, observableInt);
                                        if (observableInt != null) {
                                            int i17 = observableInt.b;
                                            in.swiggy.android.dish.dishviewmodels.n nVar2 = nVarG4;
                                            str3 = str13;
                                            nVar = nVar2;
                                            p pVar3 = pVar2;
                                            cVar = cVar3;
                                            pVar = pVar3;
                                            i2 = iIntValue3;
                                            bVar = bVarI4;
                                            boolean z29 = z23;
                                            i8 = i17;
                                            str = str12;
                                            function0 = function0K4;
                                            str4 = str14;
                                            i6 = iIntValue2;
                                            z6 = z18;
                                            i5 = i14;
                                            z8 = z22;
                                            zIsEmpty = zIsEmpty2;
                                            gVar = gVar4;
                                            str6 = str10;
                                            str7 = str15;
                                            fVar = fVar2;
                                            z2 = zD4;
                                            i4 = i16;
                                            boolean z30 = z21;
                                            f3 = fD;
                                            i3 = i12;
                                            f2 = f4;
                                            hVar = hVar4;
                                            qVar = qVarH4;
                                            j8 = j15;
                                            z9 = z24;
                                            z10 = z25;
                                            hVar2 = hVar5;
                                            gVar2 = gVar5;
                                            lVar2 = lVar4;
                                            str2 = str11;
                                            z4 = zO4;
                                            z = z29;
                                            str5 = str17;
                                            lVar = lVar6;
                                            z7 = z30;
                                        }
                                    } else {
                                        i16 = i15;
                                    }
                                    in.swiggy.android.dish.dishviewmodels.n nVar3 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar3;
                                    p pVar4 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar4;
                                    str = str12;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z31 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z23;
                                    str5 = str17;
                                    lVar = lVar6;
                                    i8 = 0;
                                    z7 = z31;
                                } else {
                                    str17 = str16;
                                }
                                i15 = 0;
                                if ((j15 & 1835008) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.g2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i16 = i15;
                                    R(18, observableInt);
                                    if (observableInt != null) {
                                        int i18 = observableInt.b;
                                        in.swiggy.android.dish.dishviewmodels.n nVar4 = nVarG4;
                                        str3 = str13;
                                        nVar = nVar4;
                                        p pVar5 = pVar2;
                                        cVar = cVar3;
                                        pVar = pVar5;
                                        i2 = iIntValue3;
                                        bVar = bVarI4;
                                        boolean z210 = z23;
                                        i8 = i18;
                                        str = str12;
                                        function0 = function0K4;
                                        str4 = str14;
                                        i6 = iIntValue2;
                                        z6 = z18;
                                        i5 = i14;
                                        z8 = z22;
                                        zIsEmpty = zIsEmpty2;
                                        gVar = gVar4;
                                        str6 = str10;
                                        str7 = str15;
                                        fVar = fVar2;
                                        z2 = zD4;
                                        i4 = i16;
                                        boolean z32 = z21;
                                        f3 = fD;
                                        i3 = i12;
                                        f2 = f4;
                                        hVar = hVar4;
                                        qVar = qVarH4;
                                        j8 = j15;
                                        z9 = z24;
                                        z10 = z25;
                                        hVar2 = hVar5;
                                        gVar2 = gVar5;
                                        lVar2 = lVar4;
                                        str2 = str11;
                                        z4 = zO4;
                                        z = z210;
                                        str5 = str17;
                                        lVar = lVar6;
                                        z7 = z32;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                in.swiggy.android.dish.dishviewmodels.n nVar5 = nVarG4;
                                str3 = str13;
                                nVar = nVar5;
                                p pVar6 = pVar2;
                                cVar = cVar3;
                                pVar = pVar6;
                                str = str12;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z33 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z23;
                                str5 = str17;
                                lVar = lVar6;
                                i8 = 0;
                                z7 = z33;
                            } else {
                                cVar2 = cVar4;
                                lVar6 = lVar5;
                            }
                            i13 = 0;
                            j13 = j12 & j7;
                            i14 = i13;
                            if (j13 != 0) {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.e2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(15, observableBoolean);
                                if (observableBoolean != null) {
                                    z26 = observableBoolean.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j12 |= j6;
                                    } else {
                                        j12 |= 134217728;
                                    }
                                }
                                long j110 = j12;
                                z25 = z26;
                                j14 = j110;
                            } else {
                                j14 = j12;
                                z25 = false;
                            }
                            j15 = j14;
                            if ((j14 & j5) == 0) {
                                str16 = null;
                            } else {
                                if (c0Var != null) {
                                    observableField = c0Var.o2;
                                } else {
                                    observableField = null;
                                }
                                R(16, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                } else {
                                    str16 = null;
                                }
                            }
                            if ((j15 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt2 = c0Var.f3;
                                } else {
                                    observableInt2 = null;
                                }
                                str17 = str16;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i15 = observableInt2.b;
                                }
                                if ((j15 & 1835008) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.g2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i16 = i15;
                                    R(18, observableInt);
                                    if (observableInt != null) {
                                        int i19 = observableInt.b;
                                        in.swiggy.android.dish.dishviewmodels.n nVar6 = nVarG4;
                                        str3 = str13;
                                        nVar = nVar6;
                                        p pVar7 = pVar2;
                                        cVar = cVar3;
                                        pVar = pVar7;
                                        i2 = iIntValue3;
                                        bVar = bVarI4;
                                        boolean z211 = z23;
                                        i8 = i19;
                                        str = str12;
                                        function0 = function0K4;
                                        str4 = str14;
                                        i6 = iIntValue2;
                                        z6 = z18;
                                        i5 = i14;
                                        z8 = z22;
                                        zIsEmpty = zIsEmpty2;
                                        gVar = gVar4;
                                        str6 = str10;
                                        str7 = str15;
                                        fVar = fVar2;
                                        z2 = zD4;
                                        i4 = i16;
                                        boolean z34 = z21;
                                        f3 = fD;
                                        i3 = i12;
                                        f2 = f4;
                                        hVar = hVar4;
                                        qVar = qVarH4;
                                        j8 = j15;
                                        z9 = z24;
                                        z10 = z25;
                                        hVar2 = hVar5;
                                        gVar2 = gVar5;
                                        lVar2 = lVar4;
                                        str2 = str11;
                                        z4 = zO4;
                                        z = z211;
                                        str5 = str17;
                                        lVar = lVar6;
                                        z7 = z34;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                in.swiggy.android.dish.dishviewmodels.n nVar7 = nVarG4;
                                str3 = str13;
                                nVar = nVar7;
                                p pVar8 = pVar2;
                                cVar = cVar3;
                                pVar = pVar8;
                                str = str12;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z35 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z23;
                                str5 = str17;
                                lVar = lVar6;
                                i8 = 0;
                                z7 = z35;
                            } else {
                                str17 = str16;
                            }
                            i15 = 0;
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i110 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar8 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar8;
                                    p pVar9 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar9;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z212 = z23;
                                    i8 = i110;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z36 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z212;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z36;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar9 = nVarG4;
                            str3 = str13;
                            nVar = nVar9;
                            p pVar10 = pVar2;
                            cVar = cVar3;
                            pVar = pVar10;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z37 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z37;
                        } else {
                            lVar4 = lVar3;
                            z5 = z20;
                        }
                        i11 = 0;
                        j9 = j2 & 1573120;
                        i12 = i11;
                        if (j9 != 0) {
                            if (c0Var != null) {
                                ObservableBoolean observableBoolean5 = c0Var.m2;
                                String strE5 = c0Var.e4();
                                z21 = c0Var.w;
                                observableBoolean2 = observableBoolean5;
                                str19 = strE5;
                            } else {
                                z21 = false;
                                observableBoolean2 = null;
                                str19 = null;
                            }
                            R(8, observableBoolean2);
                            if (j9 != 0) {
                                if (z21) {
                                    j17 = 16777216;
                                } else {
                                    j17 = 8388608;
                                }
                                j2 |= j17;
                            }
                            if (observableBoolean2 != null) {
                                z27 = observableBoolean2.b;
                            } else {
                                z27 = false;
                            }
                            if (str19 != null) {
                                zIsEmpty3 = str19.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            z22 = !zIsEmpty3;
                            if ((j2 & 1573120) != 0) {
                                if (zIsEmpty3) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j2 |= j16;
                            }
                            long j111 = j2;
                            z23 = z27;
                            j10 = j111;
                        } else {
                            z21 = false;
                            z22 = false;
                            j10 = j2;
                            z23 = false;
                        }
                        j11 = j10 & 1574912;
                        if (j11 != 0) {
                            if (c0Var != null) {
                                zV4 = c0Var.v4();
                            } else {
                                zV4 = false;
                            }
                            z24 = !zV4;
                            if (j11 != 0) {
                                if (zV4) {
                                    j10 |= 4194304;
                                } else {
                                    j10 |= 2097152;
                                }
                            }
                        } else {
                            z24 = false;
                        }
                        j12 = j10;
                        if ((j10 & 1582624) != 0) {
                            if (c0Var != null) {
                                cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                            } else {
                                cVar5 = null;
                            }
                            if (cVar5 != null) {
                                ObservableField observableField12 = cVar5.f81045f;
                                gVar5 = cVar5.b;
                                ObservableField observableField13 = cVar5.f81042c;
                                ObservableField observableField14 = cVar5.f81043d;
                                ObservableField observableField15 = cVar5.f81044e;
                                hVar5 = cVar5.f81041a;
                                observableField3 = observableField12;
                                observableField2 = observableField13;
                                observableField4 = observableField14;
                                observableField5 = observableField15;
                            } else {
                                observableField2 = null;
                                observableField3 = null;
                                observableField4 = null;
                                observableField5 = null;
                                hVar5 = null;
                                gVar5 = null;
                            }
                            R(5, observableField3);
                            R(9, observableField2);
                            R(10, observableField4);
                            R(13, observableField5);
                            if (observableField3 != null) {
                                lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                            } else {
                                lVar5 = null;
                            }
                            if (observableField2 != null) {
                                f5 = (Float) observableField2.e();
                            } else {
                                f5 = null;
                            }
                            if (observableField4 != null) {
                                f6 = (Float) observableField4.e();
                            } else {
                                f6 = null;
                            }
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            float fD3 = androidx.databinding.z.D(f5);
                            fD = androidx.databinding.z.D(f6);
                            str15 = str18;
                            f4 = fD3;
                            cVar4 = cVar5;
                        } else {
                            zBooleanValue = zBooleanValue;
                            str10 = str10;
                            cVar4 = null;
                            lVar5 = null;
                            str15 = null;
                            hVar5 = null;
                            gVar5 = null;
                            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 1589248) != 0) {
                            cVar2 = cVar4;
                            if (c0Var != null) {
                                observableInt3 = c0Var.x;
                            } else {
                                observableInt3 = null;
                            }
                            lVar6 = lVar5;
                            R(14, observableInt3);
                            if (observableInt3 != null) {
                                i13 = observableInt3.b;
                            }
                            j13 = j12 & j7;
                            i14 = i13;
                            if (j13 != 0) {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.e2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(15, observableBoolean);
                                if (observableBoolean != null) {
                                    z26 = observableBoolean.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j12 |= j6;
                                    } else {
                                        j12 |= 134217728;
                                    }
                                }
                                long j112 = j12;
                                z25 = z26;
                                j14 = j112;
                            } else {
                                j14 = j12;
                                z25 = false;
                            }
                            j15 = j14;
                            if ((j14 & j5) == 0) {
                                str16 = null;
                            } else {
                                if (c0Var != null) {
                                    observableField = c0Var.o2;
                                } else {
                                    observableField = null;
                                }
                                R(16, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                } else {
                                    str16 = null;
                                }
                            }
                            if ((j15 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt2 = c0Var.f3;
                                } else {
                                    observableInt2 = null;
                                }
                                str17 = str16;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i15 = observableInt2.b;
                                }
                                if ((j15 & 1835008) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.g2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i16 = i15;
                                    R(18, observableInt);
                                    if (observableInt != null) {
                                        int i111 = observableInt.b;
                                        in.swiggy.android.dish.dishviewmodels.n nVar10 = nVarG4;
                                        str3 = str13;
                                        nVar = nVar10;
                                        p pVar11 = pVar2;
                                        cVar = cVar3;
                                        pVar = pVar11;
                                        i2 = iIntValue3;
                                        bVar = bVarI4;
                                        boolean z213 = z23;
                                        i8 = i111;
                                        str = str12;
                                        function0 = function0K4;
                                        str4 = str14;
                                        i6 = iIntValue2;
                                        z6 = z18;
                                        i5 = i14;
                                        z8 = z22;
                                        zIsEmpty = zIsEmpty2;
                                        gVar = gVar4;
                                        str6 = str10;
                                        str7 = str15;
                                        fVar = fVar2;
                                        z2 = zD4;
                                        i4 = i16;
                                        boolean z38 = z21;
                                        f3 = fD;
                                        i3 = i12;
                                        f2 = f4;
                                        hVar = hVar4;
                                        qVar = qVarH4;
                                        j8 = j15;
                                        z9 = z24;
                                        z10 = z25;
                                        hVar2 = hVar5;
                                        gVar2 = gVar5;
                                        lVar2 = lVar4;
                                        str2 = str11;
                                        z4 = zO4;
                                        z = z213;
                                        str5 = str17;
                                        lVar = lVar6;
                                        z7 = z38;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                in.swiggy.android.dish.dishviewmodels.n nVar11 = nVarG4;
                                str3 = str13;
                                nVar = nVar11;
                                p pVar12 = pVar2;
                                cVar = cVar3;
                                pVar = pVar12;
                                str = str12;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z39 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z23;
                                str5 = str17;
                                lVar = lVar6;
                                i8 = 0;
                                z7 = z39;
                            } else {
                                str17 = str16;
                            }
                            i15 = 0;
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i112 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar12 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar12;
                                    p pVar13 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar13;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z214 = z23;
                                    i8 = i112;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z310 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z214;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z310;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar13 = nVarG4;
                            str3 = str13;
                            nVar = nVar13;
                            p pVar14 = pVar2;
                            cVar = cVar3;
                            pVar = pVar14;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z311;
                        } else {
                            cVar2 = cVar4;
                            lVar6 = lVar5;
                        }
                        i13 = 0;
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j113 = j12;
                            z25 = z26;
                            j14 = j113;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i113 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar14 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar14;
                                    p pVar15 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar15;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z215 = z23;
                                    i8 = i113;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z312 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z215;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z312;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar15 = nVarG4;
                            str3 = str13;
                            nVar = nVar15;
                            p pVar16 = pVar2;
                            cVar = cVar3;
                            pVar = pVar16;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z313 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z313;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i114 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar16 = nVarG4;
                                str3 = str13;
                                nVar = nVar16;
                                p pVar17 = pVar2;
                                cVar = cVar3;
                                pVar = pVar17;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z216 = z23;
                                i8 = i114;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z314 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z216;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z314;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar17 = nVarG4;
                        str3 = str13;
                        nVar = nVar17;
                        p pVar18 = pVar2;
                        cVar = cVar3;
                        pVar = pVar18;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z315 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z315;
                    } else {
                        gVar4 = gVar3;
                    }
                    z19 = false;
                    if ((j2 & 1572928) != 0) {
                        if (c0Var != null) {
                            observableField6 = c0Var.V1;
                        } else {
                            observableField6 = null;
                        }
                        z3 = z19;
                        R(6, observableField6);
                        if (observableField6 != null) {
                            lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                        } else {
                            lVar3 = null;
                        }
                        if (lVar3 != null) {
                            z20 = lVar3.b;
                        } else {
                            z20 = false;
                        }
                    } else {
                        z3 = z19;
                        z20 = false;
                        lVar3 = null;
                    }
                    if ((j2 & 1572992) != 0) {
                        lVar4 = lVar3;
                        if (c0Var != null) {
                            observableInt4 = c0Var.h2;
                        } else {
                            observableInt4 = null;
                        }
                        z5 = z20;
                        R(7, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        }
                        j9 = j2 & 1573120;
                        i12 = i11;
                        if (j9 != 0) {
                            if (c0Var != null) {
                                ObservableBoolean observableBoolean6 = c0Var.m2;
                                String strE6 = c0Var.e4();
                                z21 = c0Var.w;
                                observableBoolean2 = observableBoolean6;
                                str19 = strE6;
                            } else {
                                z21 = false;
                                observableBoolean2 = null;
                                str19 = null;
                            }
                            R(8, observableBoolean2);
                            if (j9 != 0) {
                                if (z21) {
                                    j17 = 16777216;
                                } else {
                                    j17 = 8388608;
                                }
                                j2 |= j17;
                            }
                            if (observableBoolean2 != null) {
                                z27 = observableBoolean2.b;
                            } else {
                                z27 = false;
                            }
                            if (str19 != null) {
                                zIsEmpty3 = str19.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            z22 = !zIsEmpty3;
                            if ((j2 & 1573120) != 0) {
                                if (zIsEmpty3) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j2 |= j16;
                            }
                            long j114 = j2;
                            z23 = z27;
                            j10 = j114;
                        } else {
                            z21 = false;
                            z22 = false;
                            j10 = j2;
                            z23 = false;
                        }
                        j11 = j10 & 1574912;
                        if (j11 != 0) {
                            if (c0Var != null) {
                                zV4 = c0Var.v4();
                            } else {
                                zV4 = false;
                            }
                            z24 = !zV4;
                            if (j11 != 0) {
                                if (zV4) {
                                    j10 |= 4194304;
                                } else {
                                    j10 |= 2097152;
                                }
                            }
                        } else {
                            z24 = false;
                        }
                        j12 = j10;
                        if ((j10 & 1582624) != 0) {
                            if (c0Var != null) {
                                cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                            } else {
                                cVar5 = null;
                            }
                            if (cVar5 != null) {
                                ObservableField observableField16 = cVar5.f81045f;
                                gVar5 = cVar5.b;
                                ObservableField observableField17 = cVar5.f81042c;
                                ObservableField observableField18 = cVar5.f81043d;
                                ObservableField observableField19 = cVar5.f81044e;
                                hVar5 = cVar5.f81041a;
                                observableField3 = observableField16;
                                observableField2 = observableField17;
                                observableField4 = observableField18;
                                observableField5 = observableField19;
                            } else {
                                observableField2 = null;
                                observableField3 = null;
                                observableField4 = null;
                                observableField5 = null;
                                hVar5 = null;
                                gVar5 = null;
                            }
                            R(5, observableField3);
                            R(9, observableField2);
                            R(10, observableField4);
                            R(13, observableField5);
                            if (observableField3 != null) {
                                lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                            } else {
                                lVar5 = null;
                            }
                            if (observableField2 != null) {
                                f5 = (Float) observableField2.e();
                            } else {
                                f5 = null;
                            }
                            if (observableField4 != null) {
                                f6 = (Float) observableField4.e();
                            } else {
                                f6 = null;
                            }
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            float fD4 = androidx.databinding.z.D(f5);
                            fD = androidx.databinding.z.D(f6);
                            str15 = str18;
                            f4 = fD4;
                            cVar4 = cVar5;
                        } else {
                            zBooleanValue = zBooleanValue;
                            str10 = str10;
                            cVar4 = null;
                            lVar5 = null;
                            str15 = null;
                            hVar5 = null;
                            gVar5 = null;
                            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 1589248) != 0) {
                            cVar2 = cVar4;
                            if (c0Var != null) {
                                observableInt3 = c0Var.x;
                            } else {
                                observableInt3 = null;
                            }
                            lVar6 = lVar5;
                            R(14, observableInt3);
                            if (observableInt3 != null) {
                                i13 = observableInt3.b;
                            }
                            j13 = j12 & j7;
                            i14 = i13;
                            if (j13 != 0) {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.e2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(15, observableBoolean);
                                if (observableBoolean != null) {
                                    z26 = observableBoolean.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j12 |= j6;
                                    } else {
                                        j12 |= 134217728;
                                    }
                                }
                                long j115 = j12;
                                z25 = z26;
                                j14 = j115;
                            } else {
                                j14 = j12;
                                z25 = false;
                            }
                            j15 = j14;
                            if ((j14 & j5) == 0) {
                                str16 = null;
                            } else {
                                if (c0Var != null) {
                                    observableField = c0Var.o2;
                                } else {
                                    observableField = null;
                                }
                                R(16, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                } else {
                                    str16 = null;
                                }
                            }
                            if ((j15 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt2 = c0Var.f3;
                                } else {
                                    observableInt2 = null;
                                }
                                str17 = str16;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i15 = observableInt2.b;
                                }
                                if ((j15 & 1835008) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.g2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i16 = i15;
                                    R(18, observableInt);
                                    if (observableInt != null) {
                                        int i115 = observableInt.b;
                                        in.swiggy.android.dish.dishviewmodels.n nVar18 = nVarG4;
                                        str3 = str13;
                                        nVar = nVar18;
                                        p pVar19 = pVar2;
                                        cVar = cVar3;
                                        pVar = pVar19;
                                        i2 = iIntValue3;
                                        bVar = bVarI4;
                                        boolean z217 = z23;
                                        i8 = i115;
                                        str = str12;
                                        function0 = function0K4;
                                        str4 = str14;
                                        i6 = iIntValue2;
                                        z6 = z18;
                                        i5 = i14;
                                        z8 = z22;
                                        zIsEmpty = zIsEmpty2;
                                        gVar = gVar4;
                                        str6 = str10;
                                        str7 = str15;
                                        fVar = fVar2;
                                        z2 = zD4;
                                        i4 = i16;
                                        boolean z316 = z21;
                                        f3 = fD;
                                        i3 = i12;
                                        f2 = f4;
                                        hVar = hVar4;
                                        qVar = qVarH4;
                                        j8 = j15;
                                        z9 = z24;
                                        z10 = z25;
                                        hVar2 = hVar5;
                                        gVar2 = gVar5;
                                        lVar2 = lVar4;
                                        str2 = str11;
                                        z4 = zO4;
                                        z = z217;
                                        str5 = str17;
                                        lVar = lVar6;
                                        z7 = z316;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                in.swiggy.android.dish.dishviewmodels.n nVar19 = nVarG4;
                                str3 = str13;
                                nVar = nVar19;
                                p pVar110 = pVar2;
                                cVar = cVar3;
                                pVar = pVar110;
                                str = str12;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z317 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z23;
                                str5 = str17;
                                lVar = lVar6;
                                i8 = 0;
                                z7 = z317;
                            } else {
                                str17 = str16;
                            }
                            i15 = 0;
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i116 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar110 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar110;
                                    p pVar111 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar111;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z218 = z23;
                                    i8 = i116;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z318 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z218;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z318;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar111 = nVarG4;
                            str3 = str13;
                            nVar = nVar111;
                            p pVar112 = pVar2;
                            cVar = cVar3;
                            pVar = pVar112;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z319 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z319;
                        } else {
                            cVar2 = cVar4;
                            lVar6 = lVar5;
                        }
                        i13 = 0;
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j116 = j12;
                            z25 = z26;
                            j14 = j116;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i117 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar112 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar112;
                                    p pVar113 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar113;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z219 = z23;
                                    i8 = i117;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z3110 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z219;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z3110;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar113 = nVarG4;
                            str3 = str13;
                            nVar = nVar113;
                            p pVar114 = pVar2;
                            cVar = cVar3;
                            pVar = pVar114;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z3111;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i118 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar114 = nVarG4;
                                str3 = str13;
                                nVar = nVar114;
                                p pVar115 = pVar2;
                                cVar = cVar3;
                                pVar = pVar115;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2110 = z23;
                                i8 = i118;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3112 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2110;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3112;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar115 = nVarG4;
                        str3 = str13;
                        nVar = nVar115;
                        p pVar116 = pVar2;
                        cVar = cVar3;
                        pVar = pVar116;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3113 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3113;
                    } else {
                        lVar4 = lVar3;
                        z5 = z20;
                    }
                    i11 = 0;
                    j9 = j2 & 1573120;
                    i12 = i11;
                    if (j9 != 0) {
                        if (c0Var != null) {
                            ObservableBoolean observableBoolean7 = c0Var.m2;
                            String strE7 = c0Var.e4();
                            z21 = c0Var.w;
                            observableBoolean2 = observableBoolean7;
                            str19 = strE7;
                        } else {
                            z21 = false;
                            observableBoolean2 = null;
                            str19 = null;
                        }
                        R(8, observableBoolean2);
                        if (j9 != 0) {
                            if (z21) {
                                j17 = 16777216;
                            } else {
                                j17 = 8388608;
                            }
                            j2 |= j17;
                        }
                        if (observableBoolean2 != null) {
                            z27 = observableBoolean2.b;
                        } else {
                            z27 = false;
                        }
                        if (str19 != null) {
                            zIsEmpty3 = str19.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z22 = !zIsEmpty3;
                        if ((j2 & 1573120) != 0) {
                            if (zIsEmpty3) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j2 |= j16;
                        }
                        long j117 = j2;
                        z23 = z27;
                        j10 = j117;
                    } else {
                        z21 = false;
                        z22 = false;
                        j10 = j2;
                        z23 = false;
                    }
                    j11 = j10 & 1574912;
                    if (j11 != 0) {
                        if (c0Var != null) {
                            zV4 = c0Var.v4();
                        } else {
                            zV4 = false;
                        }
                        z24 = !zV4;
                        if (j11 != 0) {
                            if (zV4) {
                                j10 |= 4194304;
                            } else {
                                j10 |= 2097152;
                            }
                        }
                    } else {
                        z24 = false;
                    }
                    j12 = j10;
                    if ((j10 & 1582624) != 0) {
                        if (c0Var != null) {
                            cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 != null) {
                            ObservableField observableField110 = cVar5.f81045f;
                            gVar5 = cVar5.b;
                            ObservableField observableField111 = cVar5.f81042c;
                            ObservableField observableField112 = cVar5.f81043d;
                            ObservableField observableField113 = cVar5.f81044e;
                            hVar5 = cVar5.f81041a;
                            observableField3 = observableField110;
                            observableField2 = observableField111;
                            observableField4 = observableField112;
                            observableField5 = observableField113;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                            observableField5 = null;
                            hVar5 = null;
                            gVar5 = null;
                        }
                        R(5, observableField3);
                        R(9, observableField2);
                        R(10, observableField4);
                        R(13, observableField5);
                        if (observableField3 != null) {
                            lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                        } else {
                            lVar5 = null;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        if (observableField4 != null) {
                            f6 = (Float) observableField4.e();
                        } else {
                            f6 = null;
                        }
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        float fD5 = androidx.databinding.z.D(f5);
                        fD = androidx.databinding.z.D(f6);
                        str15 = str18;
                        f4 = fD5;
                        cVar4 = cVar5;
                    } else {
                        zBooleanValue = zBooleanValue;
                        str10 = str10;
                        cVar4 = null;
                        lVar5 = null;
                        str15 = null;
                        hVar5 = null;
                        gVar5 = null;
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1589248) != 0) {
                        cVar2 = cVar4;
                        if (c0Var != null) {
                            observableInt3 = c0Var.x;
                        } else {
                            observableInt3 = null;
                        }
                        lVar6 = lVar5;
                        R(14, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j118 = j12;
                            z25 = z26;
                            j14 = j118;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i119 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar116 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar116;
                                    p pVar117 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar117;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z2111 = z23;
                                    i8 = i119;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z3114 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z2111;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z3114;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar117 = nVarG4;
                            str3 = str13;
                            nVar = nVar117;
                            p pVar118 = pVar2;
                            cVar = cVar3;
                            pVar = pVar118;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3115 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z3115;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1110 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar118 = nVarG4;
                                str3 = str13;
                                nVar = nVar118;
                                p pVar119 = pVar2;
                                cVar = cVar3;
                                pVar = pVar119;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2112 = z23;
                                i8 = i1110;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3116 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2112;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3116;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar119 = nVarG4;
                        str3 = str13;
                        nVar = nVar119;
                        p pVar1110 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1110;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3117 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3117;
                    } else {
                        cVar2 = cVar4;
                        lVar6 = lVar5;
                    }
                    i13 = 0;
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j119 = j12;
                        z25 = z26;
                        j14 = j119;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1111 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar1110 = nVarG4;
                                str3 = str13;
                                nVar = nVar1110;
                                p pVar1111 = pVar2;
                                cVar = cVar3;
                                pVar = pVar1111;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2113 = z23;
                                i8 = i1111;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3118 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2113;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3118;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar1111 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111;
                        p pVar1112 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1112;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3119 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3119;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i1112 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar1112 = nVarG4;
                            str3 = str13;
                            nVar = nVar1112;
                            p pVar1113 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1113;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z2114 = z23;
                            i8 = i1112;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31110 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z2114;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z31110;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar1113 = nVarG4;
                    str3 = str13;
                    nVar = nVar1113;
                    p pVar1114 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1114;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z31111 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z31111;
                } else {
                    i7 = i10;
                }
                gVar3 = null;
                if ((j2 & 1572880) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.w2;
                    } else {
                        observableBoolean3 = null;
                    }
                    gVar4 = gVar3;
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z19 = observableBoolean3.b;
                    }
                    if ((j2 & 1572928) != 0) {
                        if (c0Var != null) {
                            observableField6 = c0Var.V1;
                        } else {
                            observableField6 = null;
                        }
                        z3 = z19;
                        R(6, observableField6);
                        if (observableField6 != null) {
                            lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                        } else {
                            lVar3 = null;
                        }
                        if (lVar3 != null) {
                            z20 = lVar3.b;
                        } else {
                            z20 = false;
                        }
                    } else {
                        z3 = z19;
                        z20 = false;
                        lVar3 = null;
                    }
                    if ((j2 & 1572992) != 0) {
                        lVar4 = lVar3;
                        if (c0Var != null) {
                            observableInt4 = c0Var.h2;
                        } else {
                            observableInt4 = null;
                        }
                        z5 = z20;
                        R(7, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        }
                        j9 = j2 & 1573120;
                        i12 = i11;
                        if (j9 != 0) {
                            if (c0Var != null) {
                                ObservableBoolean observableBoolean8 = c0Var.m2;
                                String strE8 = c0Var.e4();
                                z21 = c0Var.w;
                                observableBoolean2 = observableBoolean8;
                                str19 = strE8;
                            } else {
                                z21 = false;
                                observableBoolean2 = null;
                                str19 = null;
                            }
                            R(8, observableBoolean2);
                            if (j9 != 0) {
                                if (z21) {
                                    j17 = 16777216;
                                } else {
                                    j17 = 8388608;
                                }
                                j2 |= j17;
                            }
                            if (observableBoolean2 != null) {
                                z27 = observableBoolean2.b;
                            } else {
                                z27 = false;
                            }
                            if (str19 != null) {
                                zIsEmpty3 = str19.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            z22 = !zIsEmpty3;
                            if ((j2 & 1573120) != 0) {
                                if (zIsEmpty3) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j2 |= j16;
                            }
                            long j1110 = j2;
                            z23 = z27;
                            j10 = j1110;
                        } else {
                            z21 = false;
                            z22 = false;
                            j10 = j2;
                            z23 = false;
                        }
                        j11 = j10 & 1574912;
                        if (j11 != 0) {
                            if (c0Var != null) {
                                zV4 = c0Var.v4();
                            } else {
                                zV4 = false;
                            }
                            z24 = !zV4;
                            if (j11 != 0) {
                                if (zV4) {
                                    j10 |= 4194304;
                                } else {
                                    j10 |= 2097152;
                                }
                            }
                        } else {
                            z24 = false;
                        }
                        j12 = j10;
                        if ((j10 & 1582624) != 0) {
                            if (c0Var != null) {
                                cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                            } else {
                                cVar5 = null;
                            }
                            if (cVar5 != null) {
                                ObservableField observableField114 = cVar5.f81045f;
                                gVar5 = cVar5.b;
                                ObservableField observableField115 = cVar5.f81042c;
                                ObservableField observableField116 = cVar5.f81043d;
                                ObservableField observableField117 = cVar5.f81044e;
                                hVar5 = cVar5.f81041a;
                                observableField3 = observableField114;
                                observableField2 = observableField115;
                                observableField4 = observableField116;
                                observableField5 = observableField117;
                            } else {
                                observableField2 = null;
                                observableField3 = null;
                                observableField4 = null;
                                observableField5 = null;
                                hVar5 = null;
                                gVar5 = null;
                            }
                            R(5, observableField3);
                            R(9, observableField2);
                            R(10, observableField4);
                            R(13, observableField5);
                            if (observableField3 != null) {
                                lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                            } else {
                                lVar5 = null;
                            }
                            if (observableField2 != null) {
                                f5 = (Float) observableField2.e();
                            } else {
                                f5 = null;
                            }
                            if (observableField4 != null) {
                                f6 = (Float) observableField4.e();
                            } else {
                                f6 = null;
                            }
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            float fD6 = androidx.databinding.z.D(f5);
                            fD = androidx.databinding.z.D(f6);
                            str15 = str18;
                            f4 = fD6;
                            cVar4 = cVar5;
                        } else {
                            zBooleanValue = zBooleanValue;
                            str10 = str10;
                            cVar4 = null;
                            lVar5 = null;
                            str15 = null;
                            hVar5 = null;
                            gVar5 = null;
                            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 1589248) != 0) {
                            cVar2 = cVar4;
                            if (c0Var != null) {
                                observableInt3 = c0Var.x;
                            } else {
                                observableInt3 = null;
                            }
                            lVar6 = lVar5;
                            R(14, observableInt3);
                            if (observableInt3 != null) {
                                i13 = observableInt3.b;
                            }
                            j13 = j12 & j7;
                            i14 = i13;
                            if (j13 != 0) {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.e2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(15, observableBoolean);
                                if (observableBoolean != null) {
                                    z26 = observableBoolean.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j12 |= j6;
                                    } else {
                                        j12 |= 134217728;
                                    }
                                }
                                long j1111 = j12;
                                z25 = z26;
                                j14 = j1111;
                            } else {
                                j14 = j12;
                                z25 = false;
                            }
                            j15 = j14;
                            if ((j14 & j5) == 0) {
                                str16 = null;
                            } else {
                                if (c0Var != null) {
                                    observableField = c0Var.o2;
                                } else {
                                    observableField = null;
                                }
                                R(16, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                } else {
                                    str16 = null;
                                }
                            }
                            if ((j15 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt2 = c0Var.f3;
                                } else {
                                    observableInt2 = null;
                                }
                                str17 = str16;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i15 = observableInt2.b;
                                }
                                if ((j15 & 1835008) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.g2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i16 = i15;
                                    R(18, observableInt);
                                    if (observableInt != null) {
                                        int i1113 = observableInt.b;
                                        in.swiggy.android.dish.dishviewmodels.n nVar1114 = nVarG4;
                                        str3 = str13;
                                        nVar = nVar1114;
                                        p pVar1115 = pVar2;
                                        cVar = cVar3;
                                        pVar = pVar1115;
                                        i2 = iIntValue3;
                                        bVar = bVarI4;
                                        boolean z2115 = z23;
                                        i8 = i1113;
                                        str = str12;
                                        function0 = function0K4;
                                        str4 = str14;
                                        i6 = iIntValue2;
                                        z6 = z18;
                                        i5 = i14;
                                        z8 = z22;
                                        zIsEmpty = zIsEmpty2;
                                        gVar = gVar4;
                                        str6 = str10;
                                        str7 = str15;
                                        fVar = fVar2;
                                        z2 = zD4;
                                        i4 = i16;
                                        boolean z31112 = z21;
                                        f3 = fD;
                                        i3 = i12;
                                        f2 = f4;
                                        hVar = hVar4;
                                        qVar = qVarH4;
                                        j8 = j15;
                                        z9 = z24;
                                        z10 = z25;
                                        hVar2 = hVar5;
                                        gVar2 = gVar5;
                                        lVar2 = lVar4;
                                        str2 = str11;
                                        z4 = zO4;
                                        z = z2115;
                                        str5 = str17;
                                        lVar = lVar6;
                                        z7 = z31112;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                in.swiggy.android.dish.dishviewmodels.n nVar1115 = nVarG4;
                                str3 = str13;
                                nVar = nVar1115;
                                p pVar1116 = pVar2;
                                cVar = cVar3;
                                pVar = pVar1116;
                                str = str12;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z31113 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z23;
                                str5 = str17;
                                lVar = lVar6;
                                i8 = 0;
                                z7 = z31113;
                            } else {
                                str17 = str16;
                            }
                            i15 = 0;
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i1114 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar1116 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar1116;
                                    p pVar1117 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar1117;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z2116 = z23;
                                    i8 = i1114;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z31114 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z2116;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z31114;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar1117 = nVarG4;
                            str3 = str13;
                            nVar = nVar1117;
                            p pVar1118 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1118;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31115 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z31115;
                        } else {
                            cVar2 = cVar4;
                            lVar6 = lVar5;
                        }
                        i13 = 0;
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j1112 = j12;
                            z25 = z26;
                            j14 = j1112;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i1115 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar1118 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar1118;
                                    p pVar1119 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar1119;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z2117 = z23;
                                    i8 = i1115;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z31116 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z2117;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z31116;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar1119 = nVarG4;
                            str3 = str13;
                            nVar = nVar1119;
                            p pVar11110 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11110;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31117 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z31117;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1116 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11110 = nVarG4;
                                str3 = str13;
                                nVar = nVar11110;
                                p pVar11111 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2118 = z23;
                                i8 = i1116;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z31118 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2118;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z31118;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111;
                        p pVar11112 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11112;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z31119 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z31119;
                    } else {
                        lVar4 = lVar3;
                        z5 = z20;
                    }
                    i11 = 0;
                    j9 = j2 & 1573120;
                    i12 = i11;
                    if (j9 != 0) {
                        if (c0Var != null) {
                            ObservableBoolean observableBoolean9 = c0Var.m2;
                            String strE9 = c0Var.e4();
                            z21 = c0Var.w;
                            observableBoolean2 = observableBoolean9;
                            str19 = strE9;
                        } else {
                            z21 = false;
                            observableBoolean2 = null;
                            str19 = null;
                        }
                        R(8, observableBoolean2);
                        if (j9 != 0) {
                            if (z21) {
                                j17 = 16777216;
                            } else {
                                j17 = 8388608;
                            }
                            j2 |= j17;
                        }
                        if (observableBoolean2 != null) {
                            z27 = observableBoolean2.b;
                        } else {
                            z27 = false;
                        }
                        if (str19 != null) {
                            zIsEmpty3 = str19.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z22 = !zIsEmpty3;
                        if ((j2 & 1573120) != 0) {
                            if (zIsEmpty3) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j2 |= j16;
                        }
                        long j1113 = j2;
                        z23 = z27;
                        j10 = j1113;
                    } else {
                        z21 = false;
                        z22 = false;
                        j10 = j2;
                        z23 = false;
                    }
                    j11 = j10 & 1574912;
                    if (j11 != 0) {
                        if (c0Var != null) {
                            zV4 = c0Var.v4();
                        } else {
                            zV4 = false;
                        }
                        z24 = !zV4;
                        if (j11 != 0) {
                            if (zV4) {
                                j10 |= 4194304;
                            } else {
                                j10 |= 2097152;
                            }
                        }
                    } else {
                        z24 = false;
                    }
                    j12 = j10;
                    if ((j10 & 1582624) != 0) {
                        if (c0Var != null) {
                            cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 != null) {
                            ObservableField observableField118 = cVar5.f81045f;
                            gVar5 = cVar5.b;
                            ObservableField observableField119 = cVar5.f81042c;
                            ObservableField observableField1110 = cVar5.f81043d;
                            ObservableField observableField1111 = cVar5.f81044e;
                            hVar5 = cVar5.f81041a;
                            observableField3 = observableField118;
                            observableField2 = observableField119;
                            observableField4 = observableField1110;
                            observableField5 = observableField1111;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                            observableField5 = null;
                            hVar5 = null;
                            gVar5 = null;
                        }
                        R(5, observableField3);
                        R(9, observableField2);
                        R(10, observableField4);
                        R(13, observableField5);
                        if (observableField3 != null) {
                            lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                        } else {
                            lVar5 = null;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        if (observableField4 != null) {
                            f6 = (Float) observableField4.e();
                        } else {
                            f6 = null;
                        }
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        float fD7 = androidx.databinding.z.D(f5);
                        fD = androidx.databinding.z.D(f6);
                        str15 = str18;
                        f4 = fD7;
                        cVar4 = cVar5;
                    } else {
                        zBooleanValue = zBooleanValue;
                        str10 = str10;
                        cVar4 = null;
                        lVar5 = null;
                        str15 = null;
                        hVar5 = null;
                        gVar5 = null;
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1589248) != 0) {
                        cVar2 = cVar4;
                        if (c0Var != null) {
                            observableInt3 = c0Var.x;
                        } else {
                            observableInt3 = null;
                        }
                        lVar6 = lVar5;
                        R(14, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j1114 = j12;
                            z25 = z26;
                            j14 = j1114;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i1117 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar11112 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar11112;
                                    p pVar11113 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar11113;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z2119 = z23;
                                    i8 = i1117;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z311110 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z2119;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z311110;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar11113 = nVarG4;
                            str3 = str13;
                            nVar = nVar11113;
                            p pVar11114 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11114;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311111 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z311111;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1118 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11114 = nVarG4;
                                str3 = str13;
                                nVar = nVar11114;
                                p pVar11115 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11115;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21110 = z23;
                                i8 = i1118;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311112 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21110;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311112;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11115 = nVarG4;
                        str3 = str13;
                        nVar = nVar11115;
                        p pVar11116 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11116;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311113 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311113;
                    } else {
                        cVar2 = cVar4;
                        lVar6 = lVar5;
                    }
                    i13 = 0;
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j1115 = j12;
                        z25 = z26;
                        j14 = j1115;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1119 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11116 = nVarG4;
                                str3 = str13;
                                nVar = nVar11116;
                                p pVar11117 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11117;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21111 = z23;
                                i8 = i1119;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311114 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21111;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311114;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11117 = nVarG4;
                        str3 = str13;
                        nVar = nVar11117;
                        p pVar11118 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11118;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311115 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311115;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11110 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar11118 = nVarG4;
                            str3 = str13;
                            nVar = nVar11118;
                            p pVar11119 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11119;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21112 = z23;
                            i8 = i11110;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311116 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21112;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z311116;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar11119 = nVarG4;
                    str3 = str13;
                    nVar = nVar11119;
                    p pVar111110 = pVar2;
                    cVar = cVar3;
                    pVar = pVar111110;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z311117 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z311117;
                } else {
                    gVar4 = gVar3;
                }
                z19 = false;
                if ((j2 & 1572928) != 0) {
                    if (c0Var != null) {
                        observableField6 = c0Var.V1;
                    } else {
                        observableField6 = null;
                    }
                    z3 = z19;
                    R(6, observableField6);
                    if (observableField6 != null) {
                        lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                    } else {
                        lVar3 = null;
                    }
                    if (lVar3 != null) {
                        z20 = lVar3.b;
                    } else {
                        z20 = false;
                    }
                } else {
                    z3 = z19;
                    z20 = false;
                    lVar3 = null;
                }
                if ((j2 & 1572992) != 0) {
                    lVar4 = lVar3;
                    if (c0Var != null) {
                        observableInt4 = c0Var.h2;
                    } else {
                        observableInt4 = null;
                    }
                    z5 = z20;
                    R(7, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    }
                    j9 = j2 & 1573120;
                    i12 = i11;
                    if (j9 != 0) {
                        if (c0Var != null) {
                            ObservableBoolean observableBoolean10 = c0Var.m2;
                            String strE10 = c0Var.e4();
                            z21 = c0Var.w;
                            observableBoolean2 = observableBoolean10;
                            str19 = strE10;
                        } else {
                            z21 = false;
                            observableBoolean2 = null;
                            str19 = null;
                        }
                        R(8, observableBoolean2);
                        if (j9 != 0) {
                            if (z21) {
                                j17 = 16777216;
                            } else {
                                j17 = 8388608;
                            }
                            j2 |= j17;
                        }
                        if (observableBoolean2 != null) {
                            z27 = observableBoolean2.b;
                        } else {
                            z27 = false;
                        }
                        if (str19 != null) {
                            zIsEmpty3 = str19.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z22 = !zIsEmpty3;
                        if ((j2 & 1573120) != 0) {
                            if (zIsEmpty3) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j2 |= j16;
                        }
                        long j1116 = j2;
                        z23 = z27;
                        j10 = j1116;
                    } else {
                        z21 = false;
                        z22 = false;
                        j10 = j2;
                        z23 = false;
                    }
                    j11 = j10 & 1574912;
                    if (j11 != 0) {
                        if (c0Var != null) {
                            zV4 = c0Var.v4();
                        } else {
                            zV4 = false;
                        }
                        z24 = !zV4;
                        if (j11 != 0) {
                            if (zV4) {
                                j10 |= 4194304;
                            } else {
                                j10 |= 2097152;
                            }
                        }
                    } else {
                        z24 = false;
                    }
                    j12 = j10;
                    if ((j10 & 1582624) != 0) {
                        if (c0Var != null) {
                            cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 != null) {
                            ObservableField observableField1112 = cVar5.f81045f;
                            gVar5 = cVar5.b;
                            ObservableField observableField1113 = cVar5.f81042c;
                            ObservableField observableField1114 = cVar5.f81043d;
                            ObservableField observableField1115 = cVar5.f81044e;
                            hVar5 = cVar5.f81041a;
                            observableField3 = observableField1112;
                            observableField2 = observableField1113;
                            observableField4 = observableField1114;
                            observableField5 = observableField1115;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                            observableField5 = null;
                            hVar5 = null;
                            gVar5 = null;
                        }
                        R(5, observableField3);
                        R(9, observableField2);
                        R(10, observableField4);
                        R(13, observableField5);
                        if (observableField3 != null) {
                            lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                        } else {
                            lVar5 = null;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        if (observableField4 != null) {
                            f6 = (Float) observableField4.e();
                        } else {
                            f6 = null;
                        }
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        float fD8 = androidx.databinding.z.D(f5);
                        fD = androidx.databinding.z.D(f6);
                        str15 = str18;
                        f4 = fD8;
                        cVar4 = cVar5;
                    } else {
                        zBooleanValue = zBooleanValue;
                        str10 = str10;
                        cVar4 = null;
                        lVar5 = null;
                        str15 = null;
                        hVar5 = null;
                        gVar5 = null;
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1589248) != 0) {
                        cVar2 = cVar4;
                        if (c0Var != null) {
                            observableInt3 = c0Var.x;
                        } else {
                            observableInt3 = null;
                        }
                        lVar6 = lVar5;
                        R(14, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j1117 = j12;
                            z25 = z26;
                            j14 = j1117;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i11111 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar111110 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar111110;
                                    p pVar111111 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar111111;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z21113 = z23;
                                    i8 = i11111;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z311118 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z21113;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z311118;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar111111 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111;
                            p pVar111112 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111112;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311119 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z311119;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i11112 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar111112 = nVarG4;
                                str3 = str13;
                                nVar = nVar111112;
                                p pVar111113 = pVar2;
                                cVar = cVar3;
                                pVar = pVar111113;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21114 = z23;
                                i8 = i11112;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111110 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21114;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111110;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar111113 = nVarG4;
                        str3 = str13;
                        nVar = nVar111113;
                        p pVar111114 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111114;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111111;
                    } else {
                        cVar2 = cVar4;
                        lVar6 = lVar5;
                    }
                    i13 = 0;
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j1118 = j12;
                        z25 = z26;
                        j14 = j1118;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i11113 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar111114 = nVarG4;
                                str3 = str13;
                                nVar = nVar111114;
                                p pVar111115 = pVar2;
                                cVar = cVar3;
                                pVar = pVar111115;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21115 = z23;
                                i8 = i11113;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111112 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21115;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111112;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar111115 = nVarG4;
                        str3 = str13;
                        nVar = nVar111115;
                        p pVar111116 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111116;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111113 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111113;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11114 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar111116 = nVarG4;
                            str3 = str13;
                            nVar = nVar111116;
                            p pVar111117 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111117;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21116 = z23;
                            i8 = i11114;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111114 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21116;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z3111114;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar111117 = nVarG4;
                    str3 = str13;
                    nVar = nVar111117;
                    p pVar111118 = pVar2;
                    cVar = cVar3;
                    pVar = pVar111118;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z3111115 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z3111115;
                } else {
                    lVar4 = lVar3;
                    z5 = z20;
                }
                i11 = 0;
                j9 = j2 & 1573120;
                i12 = i11;
                if (j9 != 0) {
                    if (c0Var != null) {
                        ObservableBoolean observableBoolean11 = c0Var.m2;
                        String strE11 = c0Var.e4();
                        z21 = c0Var.w;
                        observableBoolean2 = observableBoolean11;
                        str19 = strE11;
                    } else {
                        z21 = false;
                        observableBoolean2 = null;
                        str19 = null;
                    }
                    R(8, observableBoolean2);
                    if (j9 != 0) {
                        if (z21) {
                            j17 = 16777216;
                        } else {
                            j17 = 8388608;
                        }
                        j2 |= j17;
                    }
                    if (observableBoolean2 != null) {
                        z27 = observableBoolean2.b;
                    } else {
                        z27 = false;
                    }
                    if (str19 != null) {
                        zIsEmpty3 = str19.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z22 = !zIsEmpty3;
                    if ((j2 & 1573120) != 0) {
                        if (zIsEmpty3) {
                            j16 = 67108864;
                        } else {
                            j16 = 33554432;
                        }
                        j2 |= j16;
                    }
                    long j1119 = j2;
                    z23 = z27;
                    j10 = j1119;
                } else {
                    z21 = false;
                    z22 = false;
                    j10 = j2;
                    z23 = false;
                }
                j11 = j10 & 1574912;
                if (j11 != 0) {
                    if (c0Var != null) {
                        zV4 = c0Var.v4();
                    } else {
                        zV4 = false;
                    }
                    z24 = !zV4;
                    if (j11 != 0) {
                        if (zV4) {
                            j10 |= 4194304;
                        } else {
                            j10 |= 2097152;
                        }
                    }
                } else {
                    z24 = false;
                }
                j12 = j10;
                if ((j10 & 1582624) != 0) {
                    if (c0Var != null) {
                        cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                    } else {
                        cVar5 = null;
                    }
                    if (cVar5 != null) {
                        ObservableField observableField1116 = cVar5.f81045f;
                        gVar5 = cVar5.b;
                        ObservableField observableField1117 = cVar5.f81042c;
                        ObservableField observableField1118 = cVar5.f81043d;
                        ObservableField observableField1119 = cVar5.f81044e;
                        hVar5 = cVar5.f81041a;
                        observableField3 = observableField1116;
                        observableField2 = observableField1117;
                        observableField4 = observableField1118;
                        observableField5 = observableField1119;
                    } else {
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                        observableField5 = null;
                        hVar5 = null;
                        gVar5 = null;
                    }
                    R(5, observableField3);
                    R(9, observableField2);
                    R(10, observableField4);
                    R(13, observableField5);
                    if (observableField3 != null) {
                        lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                    } else {
                        lVar5 = null;
                    }
                    if (observableField2 != null) {
                        f5 = (Float) observableField2.e();
                    } else {
                        f5 = null;
                    }
                    if (observableField4 != null) {
                        f6 = (Float) observableField4.e();
                    } else {
                        f6 = null;
                    }
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    float fD9 = androidx.databinding.z.D(f5);
                    fD = androidx.databinding.z.D(f6);
                    str15 = str18;
                    f4 = fD9;
                    cVar4 = cVar5;
                } else {
                    zBooleanValue = zBooleanValue;
                    str10 = str10;
                    cVar4 = null;
                    lVar5 = null;
                    str15 = null;
                    hVar5 = null;
                    gVar5 = null;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 1589248) != 0) {
                    cVar2 = cVar4;
                    if (c0Var != null) {
                        observableInt3 = c0Var.x;
                    } else {
                        observableInt3 = null;
                    }
                    lVar6 = lVar5;
                    R(14, observableInt3);
                    if (observableInt3 != null) {
                        i13 = observableInt3.b;
                    }
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j11110 = j12;
                        z25 = z26;
                        j14 = j11110;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i11115 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar111118 = nVarG4;
                                str3 = str13;
                                nVar = nVar111118;
                                p pVar111119 = pVar2;
                                cVar = cVar3;
                                pVar = pVar111119;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21117 = z23;
                                i8 = i11115;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111116 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21117;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111116;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar111119 = nVarG4;
                        str3 = str13;
                        nVar = nVar111119;
                        p pVar1111110 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111110;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111117 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111117;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11116 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar1111110 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111110;
                            p pVar1111111 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1111111;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21118 = z23;
                            i8 = i11116;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111118 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21118;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z3111118;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar1111111 = nVarG4;
                    str3 = str13;
                    nVar = nVar1111111;
                    p pVar1111112 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111112;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z3111119 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z3111119;
                } else {
                    cVar2 = cVar4;
                    lVar6 = lVar5;
                }
                i13 = 0;
                j13 = j12 & j7;
                i14 = i13;
                if (j13 != 0) {
                    if (c0Var != null) {
                        observableBoolean = c0Var.e2;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z26 = observableBoolean.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j12 |= j6;
                        } else {
                            j12 |= 134217728;
                        }
                    }
                    long j11111 = j12;
                    z25 = z26;
                    j14 = j11111;
                } else {
                    j14 = j12;
                    z25 = false;
                }
                j15 = j14;
                if ((j14 & j5) == 0) {
                    str16 = null;
                } else {
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    R(16, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j15 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str17 = str16;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i15 = observableInt2.b;
                    }
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11117 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar1111112 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111112;
                            p pVar1111113 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1111113;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21119 = z23;
                            i8 = i11117;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111110 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21119;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z31111110;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar1111113 = nVarG4;
                    str3 = str13;
                    nVar = nVar1111113;
                    p pVar1111114 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111114;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z31111111 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z31111111;
                } else {
                    str17 = str16;
                }
                i15 = 0;
                if ((j15 & 1835008) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.g2;
                    } else {
                        observableInt = null;
                    }
                    i16 = i15;
                    R(18, observableInt);
                    if (observableInt != null) {
                        int i11118 = observableInt.b;
                        in.swiggy.android.dish.dishviewmodels.n nVar1111114 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111114;
                        p pVar1111115 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111115;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        boolean z211110 = z23;
                        i8 = i11118;
                        str = str12;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z31111112 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z211110;
                        str5 = str17;
                        lVar = lVar6;
                        z7 = z31111112;
                    }
                } else {
                    i16 = i15;
                }
                in.swiggy.android.dish.dishviewmodels.n nVar1111115 = nVarG4;
                str3 = str13;
                nVar = nVar1111115;
                p pVar1111116 = pVar2;
                cVar = cVar3;
                pVar = pVar1111116;
                str = str12;
                i2 = iIntValue3;
                bVar = bVarI4;
                function0 = function0K4;
                str4 = str14;
                i6 = iIntValue2;
                z6 = z18;
                i5 = i14;
                z8 = z22;
                zIsEmpty = zIsEmpty2;
                gVar = gVar4;
                str6 = str10;
                str7 = str15;
                fVar = fVar2;
                z2 = zD4;
                i4 = i16;
                boolean z31111113 = z21;
                f3 = fD;
                i3 = i12;
                f2 = f4;
                hVar = hVar4;
                qVar = qVarH4;
                j8 = j15;
                z9 = z24;
                z10 = z25;
                hVar2 = hVar5;
                gVar2 = gVar5;
                lVar2 = lVar4;
                str2 = str11;
                z4 = zO4;
                z = z23;
                str5 = str17;
                lVar = lVar6;
                i8 = 0;
                z7 = z31111113;
            } else {
                str14 = str9;
                hVar4 = hVar3;
            }
            i10 = 0;
            if ((j2 & 1572868) != 0) {
                if (c0Var != null) {
                    observableField7 = c0Var.W1;
                } else {
                    observableField7 = null;
                }
                i7 = i10;
                R(2, observableField7);
                if (observableField7 != null) {
                    gVar3 = (in.swiggy.android.dish.dishviewmodels.g) observableField7.e();
                }
                if ((j2 & 1572880) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.w2;
                    } else {
                        observableBoolean3 = null;
                    }
                    gVar4 = gVar3;
                    R(4, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z19 = observableBoolean3.b;
                    }
                    if ((j2 & 1572928) != 0) {
                        if (c0Var != null) {
                            observableField6 = c0Var.V1;
                        } else {
                            observableField6 = null;
                        }
                        z3 = z19;
                        R(6, observableField6);
                        if (observableField6 != null) {
                            lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                        } else {
                            lVar3 = null;
                        }
                        if (lVar3 != null) {
                            z20 = lVar3.b;
                        } else {
                            z20 = false;
                        }
                    } else {
                        z3 = z19;
                        z20 = false;
                        lVar3 = null;
                    }
                    if ((j2 & 1572992) != 0) {
                        lVar4 = lVar3;
                        if (c0Var != null) {
                            observableInt4 = c0Var.h2;
                        } else {
                            observableInt4 = null;
                        }
                        z5 = z20;
                        R(7, observableInt4);
                        if (observableInt4 != null) {
                            i11 = observableInt4.b;
                        }
                        j9 = j2 & 1573120;
                        i12 = i11;
                        if (j9 != 0) {
                            if (c0Var != null) {
                                ObservableBoolean observableBoolean12 = c0Var.m2;
                                String strE12 = c0Var.e4();
                                z21 = c0Var.w;
                                observableBoolean2 = observableBoolean12;
                                str19 = strE12;
                            } else {
                                z21 = false;
                                observableBoolean2 = null;
                                str19 = null;
                            }
                            R(8, observableBoolean2);
                            if (j9 != 0) {
                                if (z21) {
                                    j17 = 16777216;
                                } else {
                                    j17 = 8388608;
                                }
                                j2 |= j17;
                            }
                            if (observableBoolean2 != null) {
                                z27 = observableBoolean2.b;
                            } else {
                                z27 = false;
                            }
                            if (str19 != null) {
                                zIsEmpty3 = str19.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            z22 = !zIsEmpty3;
                            if ((j2 & 1573120) != 0) {
                                if (zIsEmpty3) {
                                    j16 = 67108864;
                                } else {
                                    j16 = 33554432;
                                }
                                j2 |= j16;
                            }
                            long j11112 = j2;
                            z23 = z27;
                            j10 = j11112;
                        } else {
                            z21 = false;
                            z22 = false;
                            j10 = j2;
                            z23 = false;
                        }
                        j11 = j10 & 1574912;
                        if (j11 != 0) {
                            if (c0Var != null) {
                                zV4 = c0Var.v4();
                            } else {
                                zV4 = false;
                            }
                            z24 = !zV4;
                            if (j11 != 0) {
                                if (zV4) {
                                    j10 |= 4194304;
                                } else {
                                    j10 |= 2097152;
                                }
                            }
                        } else {
                            z24 = false;
                        }
                        j12 = j10;
                        if ((j10 & 1582624) != 0) {
                            if (c0Var != null) {
                                cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                            } else {
                                cVar5 = null;
                            }
                            if (cVar5 != null) {
                                ObservableField observableField11110 = cVar5.f81045f;
                                gVar5 = cVar5.b;
                                ObservableField observableField11111 = cVar5.f81042c;
                                ObservableField observableField11112 = cVar5.f81043d;
                                ObservableField observableField11113 = cVar5.f81044e;
                                hVar5 = cVar5.f81041a;
                                observableField3 = observableField11110;
                                observableField2 = observableField11111;
                                observableField4 = observableField11112;
                                observableField5 = observableField11113;
                            } else {
                                observableField2 = null;
                                observableField3 = null;
                                observableField4 = null;
                                observableField5 = null;
                                hVar5 = null;
                                gVar5 = null;
                            }
                            R(5, observableField3);
                            R(9, observableField2);
                            R(10, observableField4);
                            R(13, observableField5);
                            if (observableField3 != null) {
                                lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                            } else {
                                lVar5 = null;
                            }
                            if (observableField2 != null) {
                                f5 = (Float) observableField2.e();
                            } else {
                                f5 = null;
                            }
                            if (observableField4 != null) {
                                f6 = (Float) observableField4.e();
                            } else {
                                f6 = null;
                            }
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            float fD10 = androidx.databinding.z.D(f5);
                            fD = androidx.databinding.z.D(f6);
                            str15 = str18;
                            f4 = fD10;
                            cVar4 = cVar5;
                        } else {
                            zBooleanValue = zBooleanValue;
                            str10 = str10;
                            cVar4 = null;
                            lVar5 = null;
                            str15 = null;
                            hVar5 = null;
                            gVar5 = null;
                            fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j12 & 1589248) != 0) {
                            cVar2 = cVar4;
                            if (c0Var != null) {
                                observableInt3 = c0Var.x;
                            } else {
                                observableInt3 = null;
                            }
                            lVar6 = lVar5;
                            R(14, observableInt3);
                            if (observableInt3 != null) {
                                i13 = observableInt3.b;
                            }
                            j13 = j12 & j7;
                            i14 = i13;
                            if (j13 != 0) {
                                if (c0Var != null) {
                                    observableBoolean = c0Var.e2;
                                } else {
                                    observableBoolean = null;
                                }
                                R(15, observableBoolean);
                                if (observableBoolean != null) {
                                    z26 = observableBoolean.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j12 |= j6;
                                    } else {
                                        j12 |= 134217728;
                                    }
                                }
                                long j11113 = j12;
                                z25 = z26;
                                j14 = j11113;
                            } else {
                                j14 = j12;
                                z25 = false;
                            }
                            j15 = j14;
                            if ((j14 & j5) == 0) {
                                str16 = null;
                            } else {
                                if (c0Var != null) {
                                    observableField = c0Var.o2;
                                } else {
                                    observableField = null;
                                }
                                R(16, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                } else {
                                    str16 = null;
                                }
                            }
                            if ((j15 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt2 = c0Var.f3;
                                } else {
                                    observableInt2 = null;
                                }
                                str17 = str16;
                                R(17, observableInt2);
                                if (observableInt2 != null) {
                                    i15 = observableInt2.b;
                                }
                                if ((j15 & 1835008) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.g2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i16 = i15;
                                    R(18, observableInt);
                                    if (observableInt != null) {
                                        int i11119 = observableInt.b;
                                        in.swiggy.android.dish.dishviewmodels.n nVar1111116 = nVarG4;
                                        str3 = str13;
                                        nVar = nVar1111116;
                                        p pVar1111117 = pVar2;
                                        cVar = cVar3;
                                        pVar = pVar1111117;
                                        i2 = iIntValue3;
                                        bVar = bVarI4;
                                        boolean z211111 = z23;
                                        i8 = i11119;
                                        str = str12;
                                        function0 = function0K4;
                                        str4 = str14;
                                        i6 = iIntValue2;
                                        z6 = z18;
                                        i5 = i14;
                                        z8 = z22;
                                        zIsEmpty = zIsEmpty2;
                                        gVar = gVar4;
                                        str6 = str10;
                                        str7 = str15;
                                        fVar = fVar2;
                                        z2 = zD4;
                                        i4 = i16;
                                        boolean z31111114 = z21;
                                        f3 = fD;
                                        i3 = i12;
                                        f2 = f4;
                                        hVar = hVar4;
                                        qVar = qVarH4;
                                        j8 = j15;
                                        z9 = z24;
                                        z10 = z25;
                                        hVar2 = hVar5;
                                        gVar2 = gVar5;
                                        lVar2 = lVar4;
                                        str2 = str11;
                                        z4 = zO4;
                                        z = z211111;
                                        str5 = str17;
                                        lVar = lVar6;
                                        z7 = z31111114;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                in.swiggy.android.dish.dishviewmodels.n nVar1111117 = nVarG4;
                                str3 = str13;
                                nVar = nVar1111117;
                                p pVar1111118 = pVar2;
                                cVar = cVar3;
                                pVar = pVar1111118;
                                str = str12;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z31111115 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z23;
                                str5 = str17;
                                lVar = lVar6;
                                i8 = 0;
                                z7 = z31111115;
                            } else {
                                str17 = str16;
                            }
                            i15 = 0;
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i111110 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar1111118 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar1111118;
                                    p pVar1111119 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar1111119;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z211112 = z23;
                                    i8 = i111110;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z31111116 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z211112;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z31111116;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar1111119 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111119;
                            p pVar11111110 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11111110;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111117 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z31111117;
                        } else {
                            cVar2 = cVar4;
                            lVar6 = lVar5;
                        }
                        i13 = 0;
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j11114 = j12;
                            z25 = z26;
                            j14 = j11114;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i111111 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar11111110 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar11111110;
                                    p pVar11111111 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar11111111;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z211113 = z23;
                                    i8 = i111111;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z31111118 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z211113;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z31111118;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar11111111 = nVarG4;
                            str3 = str13;
                            nVar = nVar11111111;
                            p pVar11111112 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11111112;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111119 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z31111119;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i111112 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11111112 = nVarG4;
                                str3 = str13;
                                nVar = nVar11111112;
                                p pVar11111113 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111113;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z211114 = z23;
                                i8 = i111112;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311111110 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z211114;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311111110;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111113 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111113;
                        p pVar11111114 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11111114;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311111111 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311111111;
                    } else {
                        lVar4 = lVar3;
                        z5 = z20;
                    }
                    i11 = 0;
                    j9 = j2 & 1573120;
                    i12 = i11;
                    if (j9 != 0) {
                        if (c0Var != null) {
                            ObservableBoolean observableBoolean13 = c0Var.m2;
                            String strE13 = c0Var.e4();
                            z21 = c0Var.w;
                            observableBoolean2 = observableBoolean13;
                            str19 = strE13;
                        } else {
                            z21 = false;
                            observableBoolean2 = null;
                            str19 = null;
                        }
                        R(8, observableBoolean2);
                        if (j9 != 0) {
                            if (z21) {
                                j17 = 16777216;
                            } else {
                                j17 = 8388608;
                            }
                            j2 |= j17;
                        }
                        if (observableBoolean2 != null) {
                            z27 = observableBoolean2.b;
                        } else {
                            z27 = false;
                        }
                        if (str19 != null) {
                            zIsEmpty3 = str19.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z22 = !zIsEmpty3;
                        if ((j2 & 1573120) != 0) {
                            if (zIsEmpty3) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j2 |= j16;
                        }
                        long j11115 = j2;
                        z23 = z27;
                        j10 = j11115;
                    } else {
                        z21 = false;
                        z22 = false;
                        j10 = j2;
                        z23 = false;
                    }
                    j11 = j10 & 1574912;
                    if (j11 != 0) {
                        if (c0Var != null) {
                            zV4 = c0Var.v4();
                        } else {
                            zV4 = false;
                        }
                        z24 = !zV4;
                        if (j11 != 0) {
                            if (zV4) {
                                j10 |= 4194304;
                            } else {
                                j10 |= 2097152;
                            }
                        }
                    } else {
                        z24 = false;
                    }
                    j12 = j10;
                    if ((j10 & 1582624) != 0) {
                        if (c0Var != null) {
                            cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 != null) {
                            ObservableField observableField11114 = cVar5.f81045f;
                            gVar5 = cVar5.b;
                            ObservableField observableField11115 = cVar5.f81042c;
                            ObservableField observableField11116 = cVar5.f81043d;
                            ObservableField observableField11117 = cVar5.f81044e;
                            hVar5 = cVar5.f81041a;
                            observableField3 = observableField11114;
                            observableField2 = observableField11115;
                            observableField4 = observableField11116;
                            observableField5 = observableField11117;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                            observableField5 = null;
                            hVar5 = null;
                            gVar5 = null;
                        }
                        R(5, observableField3);
                        R(9, observableField2);
                        R(10, observableField4);
                        R(13, observableField5);
                        if (observableField3 != null) {
                            lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                        } else {
                            lVar5 = null;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        if (observableField4 != null) {
                            f6 = (Float) observableField4.e();
                        } else {
                            f6 = null;
                        }
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        float fD11 = androidx.databinding.z.D(f5);
                        fD = androidx.databinding.z.D(f6);
                        str15 = str18;
                        f4 = fD11;
                        cVar4 = cVar5;
                    } else {
                        zBooleanValue = zBooleanValue;
                        str10 = str10;
                        cVar4 = null;
                        lVar5 = null;
                        str15 = null;
                        hVar5 = null;
                        gVar5 = null;
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1589248) != 0) {
                        cVar2 = cVar4;
                        if (c0Var != null) {
                            observableInt3 = c0Var.x;
                        } else {
                            observableInt3 = null;
                        }
                        lVar6 = lVar5;
                        R(14, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j11116 = j12;
                            z25 = z26;
                            j14 = j11116;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i111113 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar11111114 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar11111114;
                                    p pVar11111115 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar11111115;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z211115 = z23;
                                    i8 = i111113;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z311111112 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z211115;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z311111112;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar11111115 = nVarG4;
                            str3 = str13;
                            nVar = nVar11111115;
                            p pVar11111116 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11111116;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311111113 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z311111113;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i111114 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11111116 = nVarG4;
                                str3 = str13;
                                nVar = nVar11111116;
                                p pVar11111117 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111117;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z211116 = z23;
                                i8 = i111114;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311111114 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z211116;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311111114;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111117 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111117;
                        p pVar11111118 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11111118;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311111115 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311111115;
                    } else {
                        cVar2 = cVar4;
                        lVar6 = lVar5;
                    }
                    i13 = 0;
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j11117 = j12;
                        z25 = z26;
                        j14 = j11117;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i111115 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11111118 = nVarG4;
                                str3 = str13;
                                nVar = nVar11111118;
                                p pVar11111119 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111119;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z211117 = z23;
                                i8 = i111115;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311111116 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z211117;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311111116;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111119 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111119;
                        p pVar111111110 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111111110;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311111117 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311111117;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i111116 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar111111110 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111110;
                            p pVar111111111 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111111111;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z211118 = z23;
                            i8 = i111116;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311111118 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z211118;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z311111118;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar111111111 = nVarG4;
                    str3 = str13;
                    nVar = nVar111111111;
                    p pVar111111112 = pVar2;
                    cVar = cVar3;
                    pVar = pVar111111112;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z311111119 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z311111119;
                } else {
                    gVar4 = gVar3;
                }
                z19 = false;
                if ((j2 & 1572928) != 0) {
                    if (c0Var != null) {
                        observableField6 = c0Var.V1;
                    } else {
                        observableField6 = null;
                    }
                    z3 = z19;
                    R(6, observableField6);
                    if (observableField6 != null) {
                        lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                    } else {
                        lVar3 = null;
                    }
                    if (lVar3 != null) {
                        z20 = lVar3.b;
                    } else {
                        z20 = false;
                    }
                } else {
                    z3 = z19;
                    z20 = false;
                    lVar3 = null;
                }
                if ((j2 & 1572992) != 0) {
                    lVar4 = lVar3;
                    if (c0Var != null) {
                        observableInt4 = c0Var.h2;
                    } else {
                        observableInt4 = null;
                    }
                    z5 = z20;
                    R(7, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    }
                    j9 = j2 & 1573120;
                    i12 = i11;
                    if (j9 != 0) {
                        if (c0Var != null) {
                            ObservableBoolean observableBoolean14 = c0Var.m2;
                            String strE14 = c0Var.e4();
                            z21 = c0Var.w;
                            observableBoolean2 = observableBoolean14;
                            str19 = strE14;
                        } else {
                            z21 = false;
                            observableBoolean2 = null;
                            str19 = null;
                        }
                        R(8, observableBoolean2);
                        if (j9 != 0) {
                            if (z21) {
                                j17 = 16777216;
                            } else {
                                j17 = 8388608;
                            }
                            j2 |= j17;
                        }
                        if (observableBoolean2 != null) {
                            z27 = observableBoolean2.b;
                        } else {
                            z27 = false;
                        }
                        if (str19 != null) {
                            zIsEmpty3 = str19.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z22 = !zIsEmpty3;
                        if ((j2 & 1573120) != 0) {
                            if (zIsEmpty3) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j2 |= j16;
                        }
                        long j11118 = j2;
                        z23 = z27;
                        j10 = j11118;
                    } else {
                        z21 = false;
                        z22 = false;
                        j10 = j2;
                        z23 = false;
                    }
                    j11 = j10 & 1574912;
                    if (j11 != 0) {
                        if (c0Var != null) {
                            zV4 = c0Var.v4();
                        } else {
                            zV4 = false;
                        }
                        z24 = !zV4;
                        if (j11 != 0) {
                            if (zV4) {
                                j10 |= 4194304;
                            } else {
                                j10 |= 2097152;
                            }
                        }
                    } else {
                        z24 = false;
                    }
                    j12 = j10;
                    if ((j10 & 1582624) != 0) {
                        if (c0Var != null) {
                            cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 != null) {
                            ObservableField observableField11118 = cVar5.f81045f;
                            gVar5 = cVar5.b;
                            ObservableField observableField11119 = cVar5.f81042c;
                            ObservableField observableField111110 = cVar5.f81043d;
                            ObservableField observableField111111 = cVar5.f81044e;
                            hVar5 = cVar5.f81041a;
                            observableField3 = observableField11118;
                            observableField2 = observableField11119;
                            observableField4 = observableField111110;
                            observableField5 = observableField111111;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                            observableField5 = null;
                            hVar5 = null;
                            gVar5 = null;
                        }
                        R(5, observableField3);
                        R(9, observableField2);
                        R(10, observableField4);
                        R(13, observableField5);
                        if (observableField3 != null) {
                            lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                        } else {
                            lVar5 = null;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        if (observableField4 != null) {
                            f6 = (Float) observableField4.e();
                        } else {
                            f6 = null;
                        }
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        float fD12 = androidx.databinding.z.D(f5);
                        fD = androidx.databinding.z.D(f6);
                        str15 = str18;
                        f4 = fD12;
                        cVar4 = cVar5;
                    } else {
                        zBooleanValue = zBooleanValue;
                        str10 = str10;
                        cVar4 = null;
                        lVar5 = null;
                        str15 = null;
                        hVar5 = null;
                        gVar5 = null;
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1589248) != 0) {
                        cVar2 = cVar4;
                        if (c0Var != null) {
                            observableInt3 = c0Var.x;
                        } else {
                            observableInt3 = null;
                        }
                        lVar6 = lVar5;
                        R(14, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j11119 = j12;
                            z25 = z26;
                            j14 = j11119;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i111117 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar111111112 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar111111112;
                                    p pVar111111113 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar111111113;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z211119 = z23;
                                    i8 = i111117;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z3111111110 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z211119;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z3111111110;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar111111113 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111113;
                            p pVar111111114 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111111114;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111111111 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z3111111111;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i111118 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar111111114 = nVarG4;
                                str3 = str13;
                                nVar = nVar111111114;
                                p pVar111111115 = pVar2;
                                cVar = cVar3;
                                pVar = pVar111111115;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2111110 = z23;
                                i8 = i111118;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111111112 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2111110;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111111112;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar111111115 = nVarG4;
                        str3 = str13;
                        nVar = nVar111111115;
                        p pVar111111116 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111111116;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111113 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111111113;
                    } else {
                        cVar2 = cVar4;
                        lVar6 = lVar5;
                    }
                    i13 = 0;
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j111110 = j12;
                        z25 = z26;
                        j14 = j111110;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i111119 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar111111116 = nVarG4;
                                str3 = str13;
                                nVar = nVar111111116;
                                p pVar111111117 = pVar2;
                                cVar = cVar3;
                                pVar = pVar111111117;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2111111 = z23;
                                i8 = i111119;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111111114 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2111111;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111111114;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar111111117 = nVarG4;
                        str3 = str13;
                        nVar = nVar111111117;
                        p pVar111111118 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111111118;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111115 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111111115;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i1111110 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar111111118 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111118;
                            p pVar111111119 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111111119;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z2111112 = z23;
                            i8 = i1111110;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111111116 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z2111112;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z3111111116;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar111111119 = nVarG4;
                    str3 = str13;
                    nVar = nVar111111119;
                    p pVar1111111110 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111111110;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z3111111117 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z3111111117;
                } else {
                    lVar4 = lVar3;
                    z5 = z20;
                }
                i11 = 0;
                j9 = j2 & 1573120;
                i12 = i11;
                if (j9 != 0) {
                    if (c0Var != null) {
                        ObservableBoolean observableBoolean15 = c0Var.m2;
                        String strE15 = c0Var.e4();
                        z21 = c0Var.w;
                        observableBoolean2 = observableBoolean15;
                        str19 = strE15;
                    } else {
                        z21 = false;
                        observableBoolean2 = null;
                        str19 = null;
                    }
                    R(8, observableBoolean2);
                    if (j9 != 0) {
                        if (z21) {
                            j17 = 16777216;
                        } else {
                            j17 = 8388608;
                        }
                        j2 |= j17;
                    }
                    if (observableBoolean2 != null) {
                        z27 = observableBoolean2.b;
                    } else {
                        z27 = false;
                    }
                    if (str19 != null) {
                        zIsEmpty3 = str19.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z22 = !zIsEmpty3;
                    if ((j2 & 1573120) != 0) {
                        if (zIsEmpty3) {
                            j16 = 67108864;
                        } else {
                            j16 = 33554432;
                        }
                        j2 |= j16;
                    }
                    long j111111 = j2;
                    z23 = z27;
                    j10 = j111111;
                } else {
                    z21 = false;
                    z22 = false;
                    j10 = j2;
                    z23 = false;
                }
                j11 = j10 & 1574912;
                if (j11 != 0) {
                    if (c0Var != null) {
                        zV4 = c0Var.v4();
                    } else {
                        zV4 = false;
                    }
                    z24 = !zV4;
                    if (j11 != 0) {
                        if (zV4) {
                            j10 |= 4194304;
                        } else {
                            j10 |= 2097152;
                        }
                    }
                } else {
                    z24 = false;
                }
                j12 = j10;
                if ((j10 & 1582624) != 0) {
                    if (c0Var != null) {
                        cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                    } else {
                        cVar5 = null;
                    }
                    if (cVar5 != null) {
                        ObservableField observableField111112 = cVar5.f81045f;
                        gVar5 = cVar5.b;
                        ObservableField observableField111113 = cVar5.f81042c;
                        ObservableField observableField111114 = cVar5.f81043d;
                        ObservableField observableField111115 = cVar5.f81044e;
                        hVar5 = cVar5.f81041a;
                        observableField3 = observableField111112;
                        observableField2 = observableField111113;
                        observableField4 = observableField111114;
                        observableField5 = observableField111115;
                    } else {
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                        observableField5 = null;
                        hVar5 = null;
                        gVar5 = null;
                    }
                    R(5, observableField3);
                    R(9, observableField2);
                    R(10, observableField4);
                    R(13, observableField5);
                    if (observableField3 != null) {
                        lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                    } else {
                        lVar5 = null;
                    }
                    if (observableField2 != null) {
                        f5 = (Float) observableField2.e();
                    } else {
                        f5 = null;
                    }
                    if (observableField4 != null) {
                        f6 = (Float) observableField4.e();
                    } else {
                        f6 = null;
                    }
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    float fD13 = androidx.databinding.z.D(f5);
                    fD = androidx.databinding.z.D(f6);
                    str15 = str18;
                    f4 = fD13;
                    cVar4 = cVar5;
                } else {
                    zBooleanValue = zBooleanValue;
                    str10 = str10;
                    cVar4 = null;
                    lVar5 = null;
                    str15 = null;
                    hVar5 = null;
                    gVar5 = null;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 1589248) != 0) {
                    cVar2 = cVar4;
                    if (c0Var != null) {
                        observableInt3 = c0Var.x;
                    } else {
                        observableInt3 = null;
                    }
                    lVar6 = lVar5;
                    R(14, observableInt3);
                    if (observableInt3 != null) {
                        i13 = observableInt3.b;
                    }
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j111112 = j12;
                        z25 = z26;
                        j14 = j111112;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1111111 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar1111111110 = nVarG4;
                                str3 = str13;
                                nVar = nVar1111111110;
                                p pVar1111111111 = pVar2;
                                cVar = cVar3;
                                pVar = pVar1111111111;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2111113 = z23;
                                i8 = i1111111;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111111118 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2111113;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111111118;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar1111111111 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111111111;
                        p pVar1111111112 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111111112;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111119 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111111119;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i1111112 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar1111111112 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111111112;
                            p pVar1111111113 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1111111113;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z2111114 = z23;
                            i8 = i1111112;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111111110 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z2111114;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z31111111110;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar1111111113 = nVarG4;
                    str3 = str13;
                    nVar = nVar1111111113;
                    p pVar1111111114 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111111114;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z31111111111 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z31111111111;
                } else {
                    cVar2 = cVar4;
                    lVar6 = lVar5;
                }
                i13 = 0;
                j13 = j12 & j7;
                i14 = i13;
                if (j13 != 0) {
                    if (c0Var != null) {
                        observableBoolean = c0Var.e2;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z26 = observableBoolean.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j12 |= j6;
                        } else {
                            j12 |= 134217728;
                        }
                    }
                    long j111113 = j12;
                    z25 = z26;
                    j14 = j111113;
                } else {
                    j14 = j12;
                    z25 = false;
                }
                j15 = j14;
                if ((j14 & j5) == 0) {
                    str16 = null;
                } else {
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    R(16, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j15 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str17 = str16;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i15 = observableInt2.b;
                    }
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i1111113 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar1111111114 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111111114;
                            p pVar1111111115 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1111111115;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z2111115 = z23;
                            i8 = i1111113;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111111112 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z2111115;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z31111111112;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar1111111115 = nVarG4;
                    str3 = str13;
                    nVar = nVar1111111115;
                    p pVar1111111116 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111111116;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z31111111113 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z31111111113;
                } else {
                    str17 = str16;
                }
                i15 = 0;
                if ((j15 & 1835008) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.g2;
                    } else {
                        observableInt = null;
                    }
                    i16 = i15;
                    R(18, observableInt);
                    if (observableInt != null) {
                        int i1111114 = observableInt.b;
                        in.swiggy.android.dish.dishviewmodels.n nVar1111111116 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111111116;
                        p pVar1111111117 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111111117;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        boolean z2111116 = z23;
                        i8 = i1111114;
                        str = str12;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z31111111114 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z2111116;
                        str5 = str17;
                        lVar = lVar6;
                        z7 = z31111111114;
                    }
                } else {
                    i16 = i15;
                }
                in.swiggy.android.dish.dishviewmodels.n nVar1111111117 = nVarG4;
                str3 = str13;
                nVar = nVar1111111117;
                p pVar1111111118 = pVar2;
                cVar = cVar3;
                pVar = pVar1111111118;
                str = str12;
                i2 = iIntValue3;
                bVar = bVarI4;
                function0 = function0K4;
                str4 = str14;
                i6 = iIntValue2;
                z6 = z18;
                i5 = i14;
                z8 = z22;
                zIsEmpty = zIsEmpty2;
                gVar = gVar4;
                str6 = str10;
                str7 = str15;
                fVar = fVar2;
                z2 = zD4;
                i4 = i16;
                boolean z31111111115 = z21;
                f3 = fD;
                i3 = i12;
                f2 = f4;
                hVar = hVar4;
                qVar = qVarH4;
                j8 = j15;
                z9 = z24;
                z10 = z25;
                hVar2 = hVar5;
                gVar2 = gVar5;
                lVar2 = lVar4;
                str2 = str11;
                z4 = zO4;
                z = z23;
                str5 = str17;
                lVar = lVar6;
                i8 = 0;
                z7 = z31111111115;
            } else {
                i7 = i10;
            }
            gVar3 = null;
            if ((j2 & 1572880) != 0) {
                if (c0Var != null) {
                    observableBoolean3 = c0Var.w2;
                } else {
                    observableBoolean3 = null;
                }
                gVar4 = gVar3;
                R(4, observableBoolean3);
                if (observableBoolean3 != null) {
                    z19 = observableBoolean3.b;
                }
                if ((j2 & 1572928) != 0) {
                    if (c0Var != null) {
                        observableField6 = c0Var.V1;
                    } else {
                        observableField6 = null;
                    }
                    z3 = z19;
                    R(6, observableField6);
                    if (observableField6 != null) {
                        lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                    } else {
                        lVar3 = null;
                    }
                    if (lVar3 != null) {
                        z20 = lVar3.b;
                    } else {
                        z20 = false;
                    }
                } else {
                    z3 = z19;
                    z20 = false;
                    lVar3 = null;
                }
                if ((j2 & 1572992) != 0) {
                    lVar4 = lVar3;
                    if (c0Var != null) {
                        observableInt4 = c0Var.h2;
                    } else {
                        observableInt4 = null;
                    }
                    z5 = z20;
                    R(7, observableInt4);
                    if (observableInt4 != null) {
                        i11 = observableInt4.b;
                    }
                    j9 = j2 & 1573120;
                    i12 = i11;
                    if (j9 != 0) {
                        if (c0Var != null) {
                            ObservableBoolean observableBoolean16 = c0Var.m2;
                            String strE16 = c0Var.e4();
                            z21 = c0Var.w;
                            observableBoolean2 = observableBoolean16;
                            str19 = strE16;
                        } else {
                            z21 = false;
                            observableBoolean2 = null;
                            str19 = null;
                        }
                        R(8, observableBoolean2);
                        if (j9 != 0) {
                            if (z21) {
                                j17 = 16777216;
                            } else {
                                j17 = 8388608;
                            }
                            j2 |= j17;
                        }
                        if (observableBoolean2 != null) {
                            z27 = observableBoolean2.b;
                        } else {
                            z27 = false;
                        }
                        if (str19 != null) {
                            zIsEmpty3 = str19.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z22 = !zIsEmpty3;
                        if ((j2 & 1573120) != 0) {
                            if (zIsEmpty3) {
                                j16 = 67108864;
                            } else {
                                j16 = 33554432;
                            }
                            j2 |= j16;
                        }
                        long j111114 = j2;
                        z23 = z27;
                        j10 = j111114;
                    } else {
                        z21 = false;
                        z22 = false;
                        j10 = j2;
                        z23 = false;
                    }
                    j11 = j10 & 1574912;
                    if (j11 != 0) {
                        if (c0Var != null) {
                            zV4 = c0Var.v4();
                        } else {
                            zV4 = false;
                        }
                        z24 = !zV4;
                        if (j11 != 0) {
                            if (zV4) {
                                j10 |= 4194304;
                            } else {
                                j10 |= 2097152;
                            }
                        }
                    } else {
                        z24 = false;
                    }
                    j12 = j10;
                    if ((j10 & 1582624) != 0) {
                        if (c0Var != null) {
                            cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                        } else {
                            cVar5 = null;
                        }
                        if (cVar5 != null) {
                            ObservableField observableField111116 = cVar5.f81045f;
                            gVar5 = cVar5.b;
                            ObservableField observableField111117 = cVar5.f81042c;
                            ObservableField observableField111118 = cVar5.f81043d;
                            ObservableField observableField111119 = cVar5.f81044e;
                            hVar5 = cVar5.f81041a;
                            observableField3 = observableField111116;
                            observableField2 = observableField111117;
                            observableField4 = observableField111118;
                            observableField5 = observableField111119;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                            observableField4 = null;
                            observableField5 = null;
                            hVar5 = null;
                            gVar5 = null;
                        }
                        R(5, observableField3);
                        R(9, observableField2);
                        R(10, observableField4);
                        R(13, observableField5);
                        if (observableField3 != null) {
                            lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                        } else {
                            lVar5 = null;
                        }
                        if (observableField2 != null) {
                            f5 = (Float) observableField2.e();
                        } else {
                            f5 = null;
                        }
                        if (observableField4 != null) {
                            f6 = (Float) observableField4.e();
                        } else {
                            f6 = null;
                        }
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        float fD14 = androidx.databinding.z.D(f5);
                        fD = androidx.databinding.z.D(f6);
                        str15 = str18;
                        f4 = fD14;
                        cVar4 = cVar5;
                    } else {
                        zBooleanValue = zBooleanValue;
                        str10 = str10;
                        cVar4 = null;
                        lVar5 = null;
                        str15 = null;
                        hVar5 = null;
                        gVar5 = null;
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1589248) != 0) {
                        cVar2 = cVar4;
                        if (c0Var != null) {
                            observableInt3 = c0Var.x;
                        } else {
                            observableInt3 = null;
                        }
                        lVar6 = lVar5;
                        R(14, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        }
                        j13 = j12 & j7;
                        i14 = i13;
                        if (j13 != 0) {
                            if (c0Var != null) {
                                observableBoolean = c0Var.e2;
                            } else {
                                observableBoolean = null;
                            }
                            R(15, observableBoolean);
                            if (observableBoolean != null) {
                                z26 = observableBoolean.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j12 |= j6;
                                } else {
                                    j12 |= 134217728;
                                }
                            }
                            long j111115 = j12;
                            z25 = z26;
                            j14 = j111115;
                        } else {
                            j14 = j12;
                            z25 = false;
                        }
                        j15 = j14;
                        if ((j14 & j5) == 0) {
                            str16 = null;
                        } else {
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            R(16, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j15 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str17 = str16;
                            R(17, observableInt2);
                            if (observableInt2 != null) {
                                i15 = observableInt2.b;
                            }
                            if ((j15 & 1835008) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.g2;
                                } else {
                                    observableInt = null;
                                }
                                i16 = i15;
                                R(18, observableInt);
                                if (observableInt != null) {
                                    int i1111115 = observableInt.b;
                                    in.swiggy.android.dish.dishviewmodels.n nVar1111111118 = nVarG4;
                                    str3 = str13;
                                    nVar = nVar1111111118;
                                    p pVar1111111119 = pVar2;
                                    cVar = cVar3;
                                    pVar = pVar1111111119;
                                    i2 = iIntValue3;
                                    bVar = bVarI4;
                                    boolean z2111117 = z23;
                                    i8 = i1111115;
                                    str = str12;
                                    function0 = function0K4;
                                    str4 = str14;
                                    i6 = iIntValue2;
                                    z6 = z18;
                                    i5 = i14;
                                    z8 = z22;
                                    zIsEmpty = zIsEmpty2;
                                    gVar = gVar4;
                                    str6 = str10;
                                    str7 = str15;
                                    fVar = fVar2;
                                    z2 = zD4;
                                    i4 = i16;
                                    boolean z31111111116 = z21;
                                    f3 = fD;
                                    i3 = i12;
                                    f2 = f4;
                                    hVar = hVar4;
                                    qVar = qVarH4;
                                    j8 = j15;
                                    z9 = z24;
                                    z10 = z25;
                                    hVar2 = hVar5;
                                    gVar2 = gVar5;
                                    lVar2 = lVar4;
                                    str2 = str11;
                                    z4 = zO4;
                                    z = z2111117;
                                    str5 = str17;
                                    lVar = lVar6;
                                    z7 = z31111111116;
                                }
                            } else {
                                i16 = i15;
                            }
                            in.swiggy.android.dish.dishviewmodels.n nVar1111111119 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111111119;
                            p pVar11111111110 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11111111110;
                            str = str12;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111111117 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z23;
                            str5 = str17;
                            lVar = lVar6;
                            i8 = 0;
                            z7 = z31111111117;
                        } else {
                            str17 = str16;
                        }
                        i15 = 0;
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1111116 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11111111110 = nVarG4;
                                str3 = str13;
                                nVar = nVar11111111110;
                                p pVar11111111111 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111111111;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2111118 = z23;
                                i8 = i1111116;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z31111111118 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2111118;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z31111111118;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111111111 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111111111;
                        p pVar11111111112 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11111111112;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z31111111119 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z31111111119;
                    } else {
                        cVar2 = cVar4;
                        lVar6 = lVar5;
                    }
                    i13 = 0;
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j111116 = j12;
                        z25 = z26;
                        j14 = j111116;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1111117 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11111111112 = nVarG4;
                                str3 = str13;
                                nVar = nVar11111111112;
                                p pVar11111111113 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111111113;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z2111119 = z23;
                                i8 = i1111117;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311111111110 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z2111119;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311111111110;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111111113 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111111113;
                        p pVar11111111114 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11111111114;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311111111111 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311111111111;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i1111118 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar11111111114 = nVarG4;
                            str3 = str13;
                            nVar = nVar11111111114;
                            p pVar11111111115 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11111111115;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21111110 = z23;
                            i8 = i1111118;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311111111112 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21111110;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z311111111112;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar11111111115 = nVarG4;
                    str3 = str13;
                    nVar = nVar11111111115;
                    p pVar11111111116 = pVar2;
                    cVar = cVar3;
                    pVar = pVar11111111116;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z311111111113 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z311111111113;
                } else {
                    lVar4 = lVar3;
                    z5 = z20;
                }
                i11 = 0;
                j9 = j2 & 1573120;
                i12 = i11;
                if (j9 != 0) {
                    if (c0Var != null) {
                        ObservableBoolean observableBoolean17 = c0Var.m2;
                        String strE17 = c0Var.e4();
                        z21 = c0Var.w;
                        observableBoolean2 = observableBoolean17;
                        str19 = strE17;
                    } else {
                        z21 = false;
                        observableBoolean2 = null;
                        str19 = null;
                    }
                    R(8, observableBoolean2);
                    if (j9 != 0) {
                        if (z21) {
                            j17 = 16777216;
                        } else {
                            j17 = 8388608;
                        }
                        j2 |= j17;
                    }
                    if (observableBoolean2 != null) {
                        z27 = observableBoolean2.b;
                    } else {
                        z27 = false;
                    }
                    if (str19 != null) {
                        zIsEmpty3 = str19.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z22 = !zIsEmpty3;
                    if ((j2 & 1573120) != 0) {
                        if (zIsEmpty3) {
                            j16 = 67108864;
                        } else {
                            j16 = 33554432;
                        }
                        j2 |= j16;
                    }
                    long j111117 = j2;
                    z23 = z27;
                    j10 = j111117;
                } else {
                    z21 = false;
                    z22 = false;
                    j10 = j2;
                    z23 = false;
                }
                j11 = j10 & 1574912;
                if (j11 != 0) {
                    if (c0Var != null) {
                        zV4 = c0Var.v4();
                    } else {
                        zV4 = false;
                    }
                    z24 = !zV4;
                    if (j11 != 0) {
                        if (zV4) {
                            j10 |= 4194304;
                        } else {
                            j10 |= 2097152;
                        }
                    }
                } else {
                    z24 = false;
                }
                j12 = j10;
                if ((j10 & 1582624) != 0) {
                    if (c0Var != null) {
                        cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                    } else {
                        cVar5 = null;
                    }
                    if (cVar5 != null) {
                        ObservableField observableField1111110 = cVar5.f81045f;
                        gVar5 = cVar5.b;
                        ObservableField observableField1111111 = cVar5.f81042c;
                        ObservableField observableField1111112 = cVar5.f81043d;
                        ObservableField observableField1111113 = cVar5.f81044e;
                        hVar5 = cVar5.f81041a;
                        observableField3 = observableField1111110;
                        observableField2 = observableField1111111;
                        observableField4 = observableField1111112;
                        observableField5 = observableField1111113;
                    } else {
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                        observableField5 = null;
                        hVar5 = null;
                        gVar5 = null;
                    }
                    R(5, observableField3);
                    R(9, observableField2);
                    R(10, observableField4);
                    R(13, observableField5);
                    if (observableField3 != null) {
                        lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                    } else {
                        lVar5 = null;
                    }
                    if (observableField2 != null) {
                        f5 = (Float) observableField2.e();
                    } else {
                        f5 = null;
                    }
                    if (observableField4 != null) {
                        f6 = (Float) observableField4.e();
                    } else {
                        f6 = null;
                    }
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    float fD15 = androidx.databinding.z.D(f5);
                    fD = androidx.databinding.z.D(f6);
                    str15 = str18;
                    f4 = fD15;
                    cVar4 = cVar5;
                } else {
                    zBooleanValue = zBooleanValue;
                    str10 = str10;
                    cVar4 = null;
                    lVar5 = null;
                    str15 = null;
                    hVar5 = null;
                    gVar5 = null;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 1589248) != 0) {
                    cVar2 = cVar4;
                    if (c0Var != null) {
                        observableInt3 = c0Var.x;
                    } else {
                        observableInt3 = null;
                    }
                    lVar6 = lVar5;
                    R(14, observableInt3);
                    if (observableInt3 != null) {
                        i13 = observableInt3.b;
                    }
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j111118 = j12;
                        z25 = z26;
                        j14 = j111118;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i1111119 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar11111111116 = nVarG4;
                                str3 = str13;
                                nVar = nVar11111111116;
                                p pVar11111111117 = pVar2;
                                cVar = cVar3;
                                pVar = pVar11111111117;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21111111 = z23;
                                i8 = i1111119;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z311111111114 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21111111;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z311111111114;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar11111111117 = nVarG4;
                        str3 = str13;
                        nVar = nVar11111111117;
                        p pVar11111111118 = pVar2;
                        cVar = cVar3;
                        pVar = pVar11111111118;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z311111111115 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z311111111115;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11111110 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar11111111118 = nVarG4;
                            str3 = str13;
                            nVar = nVar11111111118;
                            p pVar11111111119 = pVar2;
                            cVar = cVar3;
                            pVar = pVar11111111119;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21111112 = z23;
                            i8 = i11111110;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311111111116 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21111112;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z311111111116;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar11111111119 = nVarG4;
                    str3 = str13;
                    nVar = nVar11111111119;
                    p pVar111111111110 = pVar2;
                    cVar = cVar3;
                    pVar = pVar111111111110;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z311111111117 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z311111111117;
                } else {
                    cVar2 = cVar4;
                    lVar6 = lVar5;
                }
                i13 = 0;
                j13 = j12 & j7;
                i14 = i13;
                if (j13 != 0) {
                    if (c0Var != null) {
                        observableBoolean = c0Var.e2;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z26 = observableBoolean.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j12 |= j6;
                        } else {
                            j12 |= 134217728;
                        }
                    }
                    long j111119 = j12;
                    z25 = z26;
                    j14 = j111119;
                } else {
                    j14 = j12;
                    z25 = false;
                }
                j15 = j14;
                if ((j14 & j5) == 0) {
                    str16 = null;
                } else {
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    R(16, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j15 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str17 = str16;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i15 = observableInt2.b;
                    }
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11111111 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar111111111110 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111111110;
                            p pVar111111111111 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111111111111;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21111113 = z23;
                            i8 = i11111111;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z311111111118 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21111113;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z311111111118;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar111111111111 = nVarG4;
                    str3 = str13;
                    nVar = nVar111111111111;
                    p pVar111111111112 = pVar2;
                    cVar = cVar3;
                    pVar = pVar111111111112;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z311111111119 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z311111111119;
                } else {
                    str17 = str16;
                }
                i15 = 0;
                if ((j15 & 1835008) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.g2;
                    } else {
                        observableInt = null;
                    }
                    i16 = i15;
                    R(18, observableInt);
                    if (observableInt != null) {
                        int i11111112 = observableInt.b;
                        in.swiggy.android.dish.dishviewmodels.n nVar111111111112 = nVarG4;
                        str3 = str13;
                        nVar = nVar111111111112;
                        p pVar111111111113 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111111111113;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        boolean z21111114 = z23;
                        i8 = i11111112;
                        str = str12;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111111110 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z21111114;
                        str5 = str17;
                        lVar = lVar6;
                        z7 = z3111111111110;
                    }
                } else {
                    i16 = i15;
                }
                in.swiggy.android.dish.dishviewmodels.n nVar111111111113 = nVarG4;
                str3 = str13;
                nVar = nVar111111111113;
                p pVar111111111114 = pVar2;
                cVar = cVar3;
                pVar = pVar111111111114;
                str = str12;
                i2 = iIntValue3;
                bVar = bVarI4;
                function0 = function0K4;
                str4 = str14;
                i6 = iIntValue2;
                z6 = z18;
                i5 = i14;
                z8 = z22;
                zIsEmpty = zIsEmpty2;
                gVar = gVar4;
                str6 = str10;
                str7 = str15;
                fVar = fVar2;
                z2 = zD4;
                i4 = i16;
                boolean z3111111111111 = z21;
                f3 = fD;
                i3 = i12;
                f2 = f4;
                hVar = hVar4;
                qVar = qVarH4;
                j8 = j15;
                z9 = z24;
                z10 = z25;
                hVar2 = hVar5;
                gVar2 = gVar5;
                lVar2 = lVar4;
                str2 = str11;
                z4 = zO4;
                z = z23;
                str5 = str17;
                lVar = lVar6;
                i8 = 0;
                z7 = z3111111111111;
            } else {
                gVar4 = gVar3;
            }
            z19 = false;
            if ((j2 & 1572928) != 0) {
                if (c0Var != null) {
                    observableField6 = c0Var.V1;
                } else {
                    observableField6 = null;
                }
                z3 = z19;
                R(6, observableField6);
                if (observableField6 != null) {
                    lVar3 = (in.swiggy.android.dish.dishviewmodels.l) observableField6.e();
                } else {
                    lVar3 = null;
                }
                if (lVar3 != null) {
                    z20 = lVar3.b;
                } else {
                    z20 = false;
                }
            } else {
                z3 = z19;
                z20 = false;
                lVar3 = null;
            }
            if ((j2 & 1572992) != 0) {
                lVar4 = lVar3;
                if (c0Var != null) {
                    observableInt4 = c0Var.h2;
                } else {
                    observableInt4 = null;
                }
                z5 = z20;
                R(7, observableInt4);
                if (observableInt4 != null) {
                    i11 = observableInt4.b;
                }
                j9 = j2 & 1573120;
                i12 = i11;
                if (j9 != 0) {
                    if (c0Var != null) {
                        ObservableBoolean observableBoolean18 = c0Var.m2;
                        String strE18 = c0Var.e4();
                        z21 = c0Var.w;
                        observableBoolean2 = observableBoolean18;
                        str19 = strE18;
                    } else {
                        z21 = false;
                        observableBoolean2 = null;
                        str19 = null;
                    }
                    R(8, observableBoolean2);
                    if (j9 != 0) {
                        if (z21) {
                            j17 = 16777216;
                        } else {
                            j17 = 8388608;
                        }
                        j2 |= j17;
                    }
                    if (observableBoolean2 != null) {
                        z27 = observableBoolean2.b;
                    } else {
                        z27 = false;
                    }
                    if (str19 != null) {
                        zIsEmpty3 = str19.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z22 = !zIsEmpty3;
                    if ((j2 & 1573120) != 0) {
                        if (zIsEmpty3) {
                            j16 = 67108864;
                        } else {
                            j16 = 33554432;
                        }
                        j2 |= j16;
                    }
                    long j1111110 = j2;
                    z23 = z27;
                    j10 = j1111110;
                } else {
                    z21 = false;
                    z22 = false;
                    j10 = j2;
                    z23 = false;
                }
                j11 = j10 & 1574912;
                if (j11 != 0) {
                    if (c0Var != null) {
                        zV4 = c0Var.v4();
                    } else {
                        zV4 = false;
                    }
                    z24 = !zV4;
                    if (j11 != 0) {
                        if (zV4) {
                            j10 |= 4194304;
                        } else {
                            j10 |= 2097152;
                        }
                    }
                } else {
                    z24 = false;
                }
                j12 = j10;
                if ((j10 & 1582624) != 0) {
                    if (c0Var != null) {
                        cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                    } else {
                        cVar5 = null;
                    }
                    if (cVar5 != null) {
                        ObservableField observableField1111114 = cVar5.f81045f;
                        gVar5 = cVar5.b;
                        ObservableField observableField1111115 = cVar5.f81042c;
                        ObservableField observableField1111116 = cVar5.f81043d;
                        ObservableField observableField1111117 = cVar5.f81044e;
                        hVar5 = cVar5.f81041a;
                        observableField3 = observableField1111114;
                        observableField2 = observableField1111115;
                        observableField4 = observableField1111116;
                        observableField5 = observableField1111117;
                    } else {
                        observableField2 = null;
                        observableField3 = null;
                        observableField4 = null;
                        observableField5 = null;
                        hVar5 = null;
                        gVar5 = null;
                    }
                    R(5, observableField3);
                    R(9, observableField2);
                    R(10, observableField4);
                    R(13, observableField5);
                    if (observableField3 != null) {
                        lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                    } else {
                        lVar5 = null;
                    }
                    if (observableField2 != null) {
                        f5 = (Float) observableField2.e();
                    } else {
                        f5 = null;
                    }
                    if (observableField4 != null) {
                        f6 = (Float) observableField4.e();
                    } else {
                        f6 = null;
                    }
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    float fD16 = androidx.databinding.z.D(f5);
                    fD = androidx.databinding.z.D(f6);
                    str15 = str18;
                    f4 = fD16;
                    cVar4 = cVar5;
                } else {
                    zBooleanValue = zBooleanValue;
                    str10 = str10;
                    cVar4 = null;
                    lVar5 = null;
                    str15 = null;
                    hVar5 = null;
                    gVar5 = null;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j12 & 1589248) != 0) {
                    cVar2 = cVar4;
                    if (c0Var != null) {
                        observableInt3 = c0Var.x;
                    } else {
                        observableInt3 = null;
                    }
                    lVar6 = lVar5;
                    R(14, observableInt3);
                    if (observableInt3 != null) {
                        i13 = observableInt3.b;
                    }
                    j13 = j12 & j7;
                    i14 = i13;
                    if (j13 != 0) {
                        if (c0Var != null) {
                            observableBoolean = c0Var.e2;
                        } else {
                            observableBoolean = null;
                        }
                        R(15, observableBoolean);
                        if (observableBoolean != null) {
                            z26 = observableBoolean.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j12 |= j6;
                            } else {
                                j12 |= 134217728;
                            }
                        }
                        long j1111111 = j12;
                        z25 = z26;
                        j14 = j1111111;
                    } else {
                        j14 = j12;
                        z25 = false;
                    }
                    j15 = j14;
                    if ((j14 & j5) == 0) {
                        str16 = null;
                    } else {
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        R(16, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j15 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str17 = str16;
                        R(17, observableInt2);
                        if (observableInt2 != null) {
                            i15 = observableInt2.b;
                        }
                        if ((j15 & 1835008) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.g2;
                            } else {
                                observableInt = null;
                            }
                            i16 = i15;
                            R(18, observableInt);
                            if (observableInt != null) {
                                int i11111113 = observableInt.b;
                                in.swiggy.android.dish.dishviewmodels.n nVar111111111114 = nVarG4;
                                str3 = str13;
                                nVar = nVar111111111114;
                                p pVar111111111115 = pVar2;
                                cVar = cVar3;
                                pVar = pVar111111111115;
                                i2 = iIntValue3;
                                bVar = bVarI4;
                                boolean z21111115 = z23;
                                i8 = i11111113;
                                str = str12;
                                function0 = function0K4;
                                str4 = str14;
                                i6 = iIntValue2;
                                z6 = z18;
                                i5 = i14;
                                z8 = z22;
                                zIsEmpty = zIsEmpty2;
                                gVar = gVar4;
                                str6 = str10;
                                str7 = str15;
                                fVar = fVar2;
                                z2 = zD4;
                                i4 = i16;
                                boolean z3111111111112 = z21;
                                f3 = fD;
                                i3 = i12;
                                f2 = f4;
                                hVar = hVar4;
                                qVar = qVarH4;
                                j8 = j15;
                                z9 = z24;
                                z10 = z25;
                                hVar2 = hVar5;
                                gVar2 = gVar5;
                                lVar2 = lVar4;
                                str2 = str11;
                                z4 = zO4;
                                z = z21111115;
                                str5 = str17;
                                lVar = lVar6;
                                z7 = z3111111111112;
                            }
                        } else {
                            i16 = i15;
                        }
                        in.swiggy.android.dish.dishviewmodels.n nVar111111111115 = nVarG4;
                        str3 = str13;
                        nVar = nVar111111111115;
                        p pVar111111111116 = pVar2;
                        cVar = cVar3;
                        pVar = pVar111111111116;
                        str = str12;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111111113 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z23;
                        str5 = str17;
                        lVar = lVar6;
                        i8 = 0;
                        z7 = z3111111111113;
                    } else {
                        str17 = str16;
                    }
                    i15 = 0;
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11111114 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar111111111116 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111111116;
                            p pVar111111111117 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111111111117;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21111116 = z23;
                            i8 = i11111114;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111111111114 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21111116;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z3111111111114;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar111111111117 = nVarG4;
                    str3 = str13;
                    nVar = nVar111111111117;
                    p pVar111111111118 = pVar2;
                    cVar = cVar3;
                    pVar = pVar111111111118;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z3111111111115 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z3111111111115;
                } else {
                    cVar2 = cVar4;
                    lVar6 = lVar5;
                }
                i13 = 0;
                j13 = j12 & j7;
                i14 = i13;
                if (j13 != 0) {
                    if (c0Var != null) {
                        observableBoolean = c0Var.e2;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z26 = observableBoolean.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j12 |= j6;
                        } else {
                            j12 |= 134217728;
                        }
                    }
                    long j1111112 = j12;
                    z25 = z26;
                    j14 = j1111112;
                } else {
                    j14 = j12;
                    z25 = false;
                }
                j15 = j14;
                if ((j14 & j5) == 0) {
                    str16 = null;
                } else {
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    R(16, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j15 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str17 = str16;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i15 = observableInt2.b;
                    }
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11111115 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar111111111118 = nVarG4;
                            str3 = str13;
                            nVar = nVar111111111118;
                            p pVar111111111119 = pVar2;
                            cVar = cVar3;
                            pVar = pVar111111111119;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21111117 = z23;
                            i8 = i11111115;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z3111111111116 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21111117;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z3111111111116;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar111111111119 = nVarG4;
                    str3 = str13;
                    nVar = nVar111111111119;
                    p pVar1111111111110 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111111111110;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z3111111111117 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z3111111111117;
                } else {
                    str17 = str16;
                }
                i15 = 0;
                if ((j15 & 1835008) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.g2;
                    } else {
                        observableInt = null;
                    }
                    i16 = i15;
                    R(18, observableInt);
                    if (observableInt != null) {
                        int i11111116 = observableInt.b;
                        in.swiggy.android.dish.dishviewmodels.n nVar1111111111110 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111111111110;
                        p pVar1111111111111 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111111111111;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        boolean z21111118 = z23;
                        i8 = i11111116;
                        str = str12;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z3111111111118 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z21111118;
                        str5 = str17;
                        lVar = lVar6;
                        z7 = z3111111111118;
                    }
                } else {
                    i16 = i15;
                }
                in.swiggy.android.dish.dishviewmodels.n nVar1111111111111 = nVarG4;
                str3 = str13;
                nVar = nVar1111111111111;
                p pVar1111111111112 = pVar2;
                cVar = cVar3;
                pVar = pVar1111111111112;
                str = str12;
                i2 = iIntValue3;
                bVar = bVarI4;
                function0 = function0K4;
                str4 = str14;
                i6 = iIntValue2;
                z6 = z18;
                i5 = i14;
                z8 = z22;
                zIsEmpty = zIsEmpty2;
                gVar = gVar4;
                str6 = str10;
                str7 = str15;
                fVar = fVar2;
                z2 = zD4;
                i4 = i16;
                boolean z3111111111119 = z21;
                f3 = fD;
                i3 = i12;
                f2 = f4;
                hVar = hVar4;
                qVar = qVarH4;
                j8 = j15;
                z9 = z24;
                z10 = z25;
                hVar2 = hVar5;
                gVar2 = gVar5;
                lVar2 = lVar4;
                str2 = str11;
                z4 = zO4;
                z = z23;
                str5 = str17;
                lVar = lVar6;
                i8 = 0;
                z7 = z3111111111119;
            } else {
                lVar4 = lVar3;
                z5 = z20;
            }
            i11 = 0;
            j9 = j2 & 1573120;
            i12 = i11;
            if (j9 != 0) {
                if (c0Var != null) {
                    ObservableBoolean observableBoolean19 = c0Var.m2;
                    String strE19 = c0Var.e4();
                    z21 = c0Var.w;
                    observableBoolean2 = observableBoolean19;
                    str19 = strE19;
                } else {
                    z21 = false;
                    observableBoolean2 = null;
                    str19 = null;
                }
                R(8, observableBoolean2);
                if (j9 != 0) {
                    if (z21) {
                        j17 = 16777216;
                    } else {
                        j17 = 8388608;
                    }
                    j2 |= j17;
                }
                if (observableBoolean2 != null) {
                    z27 = observableBoolean2.b;
                } else {
                    z27 = false;
                }
                if (str19 != null) {
                    zIsEmpty3 = str19.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                z22 = !zIsEmpty3;
                if ((j2 & 1573120) != 0) {
                    if (zIsEmpty3) {
                        j16 = 67108864;
                    } else {
                        j16 = 33554432;
                    }
                    j2 |= j16;
                }
                long j1111113 = j2;
                z23 = z27;
                j10 = j1111113;
            } else {
                z21 = false;
                z22 = false;
                j10 = j2;
                z23 = false;
            }
            j11 = j10 & 1574912;
            if (j11 != 0) {
                if (c0Var != null) {
                    zV4 = c0Var.v4();
                } else {
                    zV4 = false;
                }
                z24 = !zV4;
                if (j11 != 0) {
                    if (zV4) {
                        j10 |= 4194304;
                    } else {
                        j10 |= 2097152;
                    }
                }
            } else {
                z24 = false;
            }
            j12 = j10;
            if ((j10 & 1582624) != 0) {
                if (c0Var != null) {
                    cVar5 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
                } else {
                    cVar5 = null;
                }
                if (cVar5 != null) {
                    ObservableField observableField1111118 = cVar5.f81045f;
                    gVar5 = cVar5.b;
                    ObservableField observableField1111119 = cVar5.f81042c;
                    ObservableField observableField11111110 = cVar5.f81043d;
                    ObservableField observableField11111111 = cVar5.f81044e;
                    hVar5 = cVar5.f81041a;
                    observableField3 = observableField1111118;
                    observableField2 = observableField1111119;
                    observableField4 = observableField11111110;
                    observableField5 = observableField11111111;
                } else {
                    observableField2 = null;
                    observableField3 = null;
                    observableField4 = null;
                    observableField5 = null;
                    hVar5 = null;
                    gVar5 = null;
                }
                R(5, observableField3);
                R(9, observableField2);
                R(10, observableField4);
                R(13, observableField5);
                if (observableField3 != null) {
                    lVar5 = (in.swiggy.dls.common_component_kit.model.l) observableField3.e();
                } else {
                    lVar5 = null;
                }
                if (observableField2 != null) {
                    f5 = (Float) observableField2.e();
                } else {
                    f5 = null;
                }
                if (observableField4 != null) {
                    f6 = (Float) observableField4.e();
                } else {
                    f6 = null;
                }
                if (observableField5 != null) {
                    str18 = (String) observableField5.e();
                } else {
                    str18 = null;
                }
                float fD17 = androidx.databinding.z.D(f5);
                fD = androidx.databinding.z.D(f6);
                str15 = str18;
                f4 = fD17;
                cVar4 = cVar5;
            } else {
                zBooleanValue = zBooleanValue;
                str10 = str10;
                cVar4 = null;
                lVar5 = null;
                str15 = null;
                hVar5 = null;
                gVar5 = null;
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j12 & 1589248) != 0) {
                cVar2 = cVar4;
                if (c0Var != null) {
                    observableInt3 = c0Var.x;
                } else {
                    observableInt3 = null;
                }
                lVar6 = lVar5;
                R(14, observableInt3);
                if (observableInt3 != null) {
                    i13 = observableInt3.b;
                }
                j13 = j12 & j7;
                i14 = i13;
                if (j13 != 0) {
                    if (c0Var != null) {
                        observableBoolean = c0Var.e2;
                    } else {
                        observableBoolean = null;
                    }
                    R(15, observableBoolean);
                    if (observableBoolean != null) {
                        z26 = observableBoolean.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j12 |= j6;
                        } else {
                            j12 |= 134217728;
                        }
                    }
                    long j1111114 = j12;
                    z25 = z26;
                    j14 = j1111114;
                } else {
                    j14 = j12;
                    z25 = false;
                }
                j15 = j14;
                if ((j14 & j5) == 0) {
                    str16 = null;
                } else {
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    R(16, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j15 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str17 = str16;
                    R(17, observableInt2);
                    if (observableInt2 != null) {
                        i15 = observableInt2.b;
                    }
                    if ((j15 & 1835008) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.g2;
                        } else {
                            observableInt = null;
                        }
                        i16 = i15;
                        R(18, observableInt);
                        if (observableInt != null) {
                            int i11111117 = observableInt.b;
                            in.swiggy.android.dish.dishviewmodels.n nVar1111111111112 = nVarG4;
                            str3 = str13;
                            nVar = nVar1111111111112;
                            p pVar1111111111113 = pVar2;
                            cVar = cVar3;
                            pVar = pVar1111111111113;
                            i2 = iIntValue3;
                            bVar = bVarI4;
                            boolean z21111119 = z23;
                            i8 = i11111117;
                            str = str12;
                            function0 = function0K4;
                            str4 = str14;
                            i6 = iIntValue2;
                            z6 = z18;
                            i5 = i14;
                            z8 = z22;
                            zIsEmpty = zIsEmpty2;
                            gVar = gVar4;
                            str6 = str10;
                            str7 = str15;
                            fVar = fVar2;
                            z2 = zD4;
                            i4 = i16;
                            boolean z31111111111110 = z21;
                            f3 = fD;
                            i3 = i12;
                            f2 = f4;
                            hVar = hVar4;
                            qVar = qVarH4;
                            j8 = j15;
                            z9 = z24;
                            z10 = z25;
                            hVar2 = hVar5;
                            gVar2 = gVar5;
                            lVar2 = lVar4;
                            str2 = str11;
                            z4 = zO4;
                            z = z21111119;
                            str5 = str17;
                            lVar = lVar6;
                            z7 = z31111111111110;
                        }
                    } else {
                        i16 = i15;
                    }
                    in.swiggy.android.dish.dishviewmodels.n nVar1111111111113 = nVarG4;
                    str3 = str13;
                    nVar = nVar1111111111113;
                    p pVar1111111111114 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111111111114;
                    str = str12;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z31111111111111 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z23;
                    str5 = str17;
                    lVar = lVar6;
                    i8 = 0;
                    z7 = z31111111111111;
                } else {
                    str17 = str16;
                }
                i15 = 0;
                if ((j15 & 1835008) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.g2;
                    } else {
                        observableInt = null;
                    }
                    i16 = i15;
                    R(18, observableInt);
                    if (observableInt != null) {
                        int i11111118 = observableInt.b;
                        in.swiggy.android.dish.dishviewmodels.n nVar1111111111114 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111111111114;
                        p pVar1111111111115 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111111111115;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        boolean z211111110 = z23;
                        i8 = i11111118;
                        str = str12;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z31111111111112 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z211111110;
                        str5 = str17;
                        lVar = lVar6;
                        z7 = z31111111111112;
                    }
                } else {
                    i16 = i15;
                }
                in.swiggy.android.dish.dishviewmodels.n nVar1111111111115 = nVarG4;
                str3 = str13;
                nVar = nVar1111111111115;
                p pVar1111111111116 = pVar2;
                cVar = cVar3;
                pVar = pVar1111111111116;
                str = str12;
                i2 = iIntValue3;
                bVar = bVarI4;
                function0 = function0K4;
                str4 = str14;
                i6 = iIntValue2;
                z6 = z18;
                i5 = i14;
                z8 = z22;
                zIsEmpty = zIsEmpty2;
                gVar = gVar4;
                str6 = str10;
                str7 = str15;
                fVar = fVar2;
                z2 = zD4;
                i4 = i16;
                boolean z31111111111113 = z21;
                f3 = fD;
                i3 = i12;
                f2 = f4;
                hVar = hVar4;
                qVar = qVarH4;
                j8 = j15;
                z9 = z24;
                z10 = z25;
                hVar2 = hVar5;
                gVar2 = gVar5;
                lVar2 = lVar4;
                str2 = str11;
                z4 = zO4;
                z = z23;
                str5 = str17;
                lVar = lVar6;
                i8 = 0;
                z7 = z31111111111113;
            } else {
                cVar2 = cVar4;
                lVar6 = lVar5;
            }
            i13 = 0;
            j13 = j12 & j7;
            i14 = i13;
            if (j13 != 0) {
                if (c0Var != null) {
                    observableBoolean = c0Var.e2;
                } else {
                    observableBoolean = null;
                }
                R(15, observableBoolean);
                if (observableBoolean != null) {
                    z26 = observableBoolean.b;
                } else {
                    z26 = false;
                }
                if (j13 != 0) {
                    if (z26) {
                        j12 |= j6;
                    } else {
                        j12 |= 134217728;
                    }
                }
                long j1111115 = j12;
                z25 = z26;
                j14 = j1111115;
            } else {
                j14 = j12;
                z25 = false;
            }
            j15 = j14;
            if ((j14 & j5) == 0) {
                str16 = null;
            } else {
                if (c0Var != null) {
                    observableField = c0Var.o2;
                } else {
                    observableField = null;
                }
                R(16, observableField);
                if (observableField != null) {
                    str16 = (String) observableField.e();
                } else {
                    str16 = null;
                }
            }
            if ((j15 & j4) != 0) {
                if (c0Var != null) {
                    observableInt2 = c0Var.f3;
                } else {
                    observableInt2 = null;
                }
                str17 = str16;
                R(17, observableInt2);
                if (observableInt2 != null) {
                    i15 = observableInt2.b;
                }
                if ((j15 & 1835008) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.g2;
                    } else {
                        observableInt = null;
                    }
                    i16 = i15;
                    R(18, observableInt);
                    if (observableInt != null) {
                        int i11111119 = observableInt.b;
                        in.swiggy.android.dish.dishviewmodels.n nVar1111111111116 = nVarG4;
                        str3 = str13;
                        nVar = nVar1111111111116;
                        p pVar1111111111117 = pVar2;
                        cVar = cVar3;
                        pVar = pVar1111111111117;
                        i2 = iIntValue3;
                        bVar = bVarI4;
                        boolean z211111111 = z23;
                        i8 = i11111119;
                        str = str12;
                        function0 = function0K4;
                        str4 = str14;
                        i6 = iIntValue2;
                        z6 = z18;
                        i5 = i14;
                        z8 = z22;
                        zIsEmpty = zIsEmpty2;
                        gVar = gVar4;
                        str6 = str10;
                        str7 = str15;
                        fVar = fVar2;
                        z2 = zD4;
                        i4 = i16;
                        boolean z31111111111114 = z21;
                        f3 = fD;
                        i3 = i12;
                        f2 = f4;
                        hVar = hVar4;
                        qVar = qVarH4;
                        j8 = j15;
                        z9 = z24;
                        z10 = z25;
                        hVar2 = hVar5;
                        gVar2 = gVar5;
                        lVar2 = lVar4;
                        str2 = str11;
                        z4 = zO4;
                        z = z211111111;
                        str5 = str17;
                        lVar = lVar6;
                        z7 = z31111111111114;
                    }
                } else {
                    i16 = i15;
                }
                in.swiggy.android.dish.dishviewmodels.n nVar1111111111117 = nVarG4;
                str3 = str13;
                nVar = nVar1111111111117;
                p pVar1111111111118 = pVar2;
                cVar = cVar3;
                pVar = pVar1111111111118;
                str = str12;
                i2 = iIntValue3;
                bVar = bVarI4;
                function0 = function0K4;
                str4 = str14;
                i6 = iIntValue2;
                z6 = z18;
                i5 = i14;
                z8 = z22;
                zIsEmpty = zIsEmpty2;
                gVar = gVar4;
                str6 = str10;
                str7 = str15;
                fVar = fVar2;
                z2 = zD4;
                i4 = i16;
                boolean z31111111111115 = z21;
                f3 = fD;
                i3 = i12;
                f2 = f4;
                hVar = hVar4;
                qVar = qVarH4;
                j8 = j15;
                z9 = z24;
                z10 = z25;
                hVar2 = hVar5;
                gVar2 = gVar5;
                lVar2 = lVar4;
                str2 = str11;
                z4 = zO4;
                z = z23;
                str5 = str17;
                lVar = lVar6;
                i8 = 0;
                z7 = z31111111111115;
            } else {
                str17 = str16;
            }
            i15 = 0;
            if ((j15 & 1835008) != 0) {
                if (c0Var != null) {
                    observableInt = c0Var.g2;
                } else {
                    observableInt = null;
                }
                i16 = i15;
                R(18, observableInt);
                if (observableInt != null) {
                    int i111111110 = observableInt.b;
                    in.swiggy.android.dish.dishviewmodels.n nVar1111111111118 = nVarG4;
                    str3 = str13;
                    nVar = nVar1111111111118;
                    p pVar1111111111119 = pVar2;
                    cVar = cVar3;
                    pVar = pVar1111111111119;
                    i2 = iIntValue3;
                    bVar = bVarI4;
                    boolean z211111112 = z23;
                    i8 = i111111110;
                    str = str12;
                    function0 = function0K4;
                    str4 = str14;
                    i6 = iIntValue2;
                    z6 = z18;
                    i5 = i14;
                    z8 = z22;
                    zIsEmpty = zIsEmpty2;
                    gVar = gVar4;
                    str6 = str10;
                    str7 = str15;
                    fVar = fVar2;
                    z2 = zD4;
                    i4 = i16;
                    boolean z31111111111116 = z21;
                    f3 = fD;
                    i3 = i12;
                    f2 = f4;
                    hVar = hVar4;
                    qVar = qVarH4;
                    j8 = j15;
                    z9 = z24;
                    z10 = z25;
                    hVar2 = hVar5;
                    gVar2 = gVar5;
                    lVar2 = lVar4;
                    str2 = str11;
                    z4 = zO4;
                    z = z211111112;
                    str5 = str17;
                    lVar = lVar6;
                    z7 = z31111111111116;
                }
            } else {
                i16 = i15;
            }
            in.swiggy.android.dish.dishviewmodels.n nVar1111111111119 = nVarG4;
            str3 = str13;
            nVar = nVar1111111111119;
            p pVar11111111111110 = pVar2;
            cVar = cVar3;
            pVar = pVar11111111111110;
            str = str12;
            i2 = iIntValue3;
            bVar = bVarI4;
            function0 = function0K4;
            str4 = str14;
            i6 = iIntValue2;
            z6 = z18;
            i5 = i14;
            z8 = z22;
            zIsEmpty = zIsEmpty2;
            gVar = gVar4;
            str6 = str10;
            str7 = str15;
            fVar = fVar2;
            z2 = zD4;
            i4 = i16;
            boolean z31111111111117 = z21;
            f3 = fD;
            i3 = i12;
            f2 = f4;
            hVar = hVar4;
            qVar = qVarH4;
            j8 = j15;
            z9 = z24;
            z10 = z25;
            hVar2 = hVar5;
            gVar2 = gVar5;
            lVar2 = lVar4;
            str2 = str11;
            z4 = zO4;
            z = z23;
            str5 = str17;
            lVar = lVar6;
            i8 = 0;
            z7 = z31111111111117;
        } else {
            j3 = 1835008;
            j4 = 1703936;
            j5 = 1638400;
            j6 = 268435456;
            j7 = 1605632;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            iIntValue = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            z3 = false;
            z4 = false;
            z5 = false;
            zIsEmpty = false;
            zBooleanValue = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            str = null;
            hVar = null;
            fVar = null;
            function0 = null;
            nVar = null;
            bVar = null;
            pVar = null;
            cVar = null;
            cVar2 = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            gVar = null;
            qVar = null;
            str6 = null;
            gVar2 = null;
            hVar2 = null;
            lVar = null;
            str7 = null;
            j8 = j2;
            fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i8 = 0;
            lVar2 = null;
        }
        if ((j8 & 4194304) != 0) {
            if (c0Var != null) {
                cVar2 = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) c0Var.B2.getF87262a();
            }
            in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar6 = cVar2;
            ObservableField observableField20 = cVar6 != null ? cVar6.f81046g : null;
            R(11, observableField20);
            zG = androidx.databinding.z.G(observableField20 != null ? (Boolean) observableField20.e() : null);
        } else {
            zG = false;
        }
        if ((j8 & j6) != 0) {
            z11 = !(c0Var != null ? c0Var.l4() : false);
        } else {
            z11 = false;
        }
        boolean z40 = (j8 & 83886080) != 0 ? !z : false;
        long j20 = j8 & 1574912;
        if (j20 != 0) {
            if (!z9) {
                zG = false;
            }
            if (j20 != 0) {
                j8 = zG ? j8 | FileUtils.ONE_GB : j8 | 536870912;
            }
        } else {
            zG = false;
        }
        long j21 = j8 & 1573120;
        if (j21 != 0) {
            boolean z41 = z7 ? z40 : false;
            if (!z8) {
                z40 = false;
            }
            z12 = z40;
            z13 = z41;
        } else {
            z12 = false;
            z13 = false;
        }
        long j22 = j8 & j7;
        if (j22 == 0 || !z10) {
            z11 = false;
        }
        if ((j8 & FileUtils.ONE_GB) != 0) {
            str8 = c0Var != null ? (String) c0Var.X2.getF87262a() : str3;
            if (str8 != null) {
                zIsEmpty = str8.isEmpty();
            }
            z6 = !zIsEmpty;
        } else {
            str8 = str3;
        }
        boolean z42 = zG;
        boolean z43 = z6;
        long j23 = j8 & 1574912;
        if (j23 != 0 && z42) {
            z28 = z43;
        }
        boolean z44 = z28;
        if ((j8 & 1572992) != 0) {
            kotlin.jvm.internal.m.j0(this.w, i3);
        }
        if ((j8 & 1572864) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            this.w.setDataModel(fVar);
            androidx.compose.foundation.text.contextmenu.internal.z.O(this.y, fFloatValue, fFloatValue, fFloatValue, fFloatValue);
            in.swiggy.android.feature.home.bookinghud.f.G(this.z, hVar, OneColDishBadgeSlotProvider$BadgePosition.ABOVE_DESCRIPTION);
            in.swiggy.android.feature.home.bookinghud.f.G(this.A, hVar, OneColDishBadgeSlotProvider$BadgePosition.BELOW_DISH_RATING);
            in.swiggy.android.feature.home.bookinghud.f.G(this.B, hVar, OneColDishBadgeSlotProvider$BadgePosition.IMAGE_TOP_LEFT);
            in.swiggy.android.feature.home.bookinghud.f.G(this.C, hVar, OneColDishBadgeSlotProvider$BadgePosition.IMAGE_TOP_RIGHT);
            this.D.setMoreStatusListener(cVar);
            in.swiggy.android.feature.home.bookinghud.f.V(this.D, str);
            com.facebook.appevents.c.o0(this.E, pVar);
            this.F.Z(bVar);
            this.H.c0(nVar);
            this.H.Z(hVar);
            com.facebook.appevents.c.z0(this.J, z43);
            com.facebook.appevents.c.k0(this.J, iIntValue);
            com.facebook.appevents.c.l0(this.J, i2);
            ShapeableImageView shapeableImageView = this.J;
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            Boolean bool = Boolean.FALSE;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
            com.google.android.play.core.splitinstall.l.O(shapeableImageView, str8, boolValueOf, bucketKey$BucketKeyValue);
            androidx.transition.h.S(this.J, Haptic.None, function0);
            com.facebook.appevents.c.z0(this.P, z4);
            this.P.setLabel(str6);
            this.M.Z(qVar);
            int i20 = i6;
            kotlin.jvm.internal.m.d0(this.N, i20);
            kotlin.jvm.internal.m.l0(this.N, i20);
            z14 = z;
            z15 = z11;
            i9 = i7;
            z16 = z3;
            z17 = z5;
            com.google.android.play.core.splitinstall.l.P(this.N, str2, str4, bool, Boolean.TRUE, bucketKey$BucketKeyValue);
            androidx.transition.h.S(this.N, Haptic.Weak, function0);
            if (androidx.databinding.z.p >= 4) {
                this.D.setContentDescription(str);
            }
        } else {
            z14 = z;
            z15 = z11;
            i9 = i7;
            z16 = z3;
            z17 = z5;
        }
        if ((j8 & 1589248) != 0) {
            this.w.o(i5);
        }
        if (j21 != 0) {
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z12);
            }
            com.facebook.appevents.c.z0(this.D, z13);
            com.facebook.appevents.c.z0(this.E, z14);
        }
        if ((j8 & 1572868) != 0 && this.x.m()) {
            ((androidx.databinding.z) this.x.b).N(225, gVar);
        }
        if (j23 != 0) {
            com.facebook.appevents.c.z0(this.y, z44);
            com.facebook.appevents.c.z0(this.I, z44);
        }
        if ((j8 & FileUtils.ONE_MB) != 0) {
            com.facebook.appevents.c.Q(this.D, true);
            this.D.setIsNewUI(true);
        }
        if ((j8 & 1572928) != 0) {
            if (!this.G.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.G.f6552a, z17);
            }
            if (this.G.m()) {
                ((androidx.databinding.z) this.G.b).N(225, lVar2);
            }
        }
        if ((j8 & j3) != 0) {
            kotlin.jvm.internal.m.j0(this.H.f10142e, i8);
        }
        if ((j8 & 1582624) != 0) {
            in.swiggy.android.swiggylynx.utils.f.z(f2, f3, this.J, this.I, gVar2, hVar2, lVar, str7);
        }
        if ((j8 & j5) != 0) {
            com.bumptech.glide.d.y0(this.K, str5);
        }
        if (j22 != 0) {
            com.facebook.appevents.c.z0(this.L, z15);
        }
        if ((j8 & j4) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.L, i4);
        }
        if ((j8 & 1572866) != 0) {
            kotlin.jvm.internal.m.j0(this.P, i9);
        }
        if ((j8 & 1572880) != 0) {
            com.facebook.appevents.c.z0(this.N, z16);
        }
        this.H.h();
        this.M.h();
        this.F.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.G.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.R != 0) {
                    return true;
                }
                return this.H.p() || this.M.p() || this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.R = FileUtils.ONE_MB;
        }
        this.H.t();
        this.M.t();
        this.F.t();
        C();
    }
}
