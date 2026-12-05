package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.view.RoundedFrameLayout;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.menuitem.PriceComparisonStripView;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import in.swiggy.dls.toing.componentkit.unavailableButton.UnavailableItemButtonToingVariant;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z W1;
    public static final SparseIntArray X1;
    public final BadgeSlotView A;
    public final ConstraintLayout A0;
    public final androidx.compose.runtime.internal.b A1;
    public final BadgeSlotView B;
    public final BadgeSlotView C;
    public final androidx.compose.runtime.internal.b C0;
    public final FrameLayout C1;
    public final BadgeSlotView D;
    public final AppCompatImageView E;
    public final CardView F;
    public final FrameLayout G;
    public final DlsTextView H;
    public final w I;
    public final View J;
    public final androidx.compose.runtime.internal.b K;
    public final a0 L;
    public final in.swiggy.dls.componentkit.databinding.a M;
    public final ImageView N;
    public final AppCompatImageView O;
    public final AppCompatImageView P;
    public final androidx.compose.runtime.internal.b Q;
    public final DlsTextView R;
    public final ConstraintLayout S;
    public final DlsTextView T;
    public in.swiggy.android.dish.pdp.viewmodels.h T1;
    public final DlsTextView U;
    public h1 U1;
    public final View V;
    public long V1;
    public final AppCompatImageView W;
    public final DlsStrikethroughTextView X;
    public final DlsTextView Y;
    public final DlsStrikethroughTextView Z;
    public final ShapeableImageView c0;
    public final b0 c1;
    public final androidx.compose.runtime.internal.b e1;
    public final androidx.compose.runtime.internal.b g1;
    public final PriceComparisonStripView p0;
    public final LinearLayout p1;
    public final DlsTextView w;
    public final AddItemButtonV2 x;
    public final UnavailableItemButton x1;
    public final AddItemButtonV2ToingVariant y;
    public final UnavailableItemButtonToingVariant y1;
    public final RoundedFrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(48);
        W1 = zVar;
        zVar.Q(1, new String[]{"layout_dish_v4_header_layout", "layout_dish_rating_layout", "layout_dish_v4_info_restaurant_view_rig"}, new int[]{37, 39, 40}, new int[]{in.swiggy.android.dish.h.layout_dish_v4_header_layout, in.swiggy.android.dish.h.layout_dish_rating_layout, in.swiggy.android.dish.h.layout_dish_v4_info_restaurant_view_rig});
        zVar.Q(14, new String[]{"dls_ck_actual_price_text_toing_db"}, new int[]{38}, new int[]{in.swiggy.dls.componentkit.i.dls_ck_actual_price_text_toing_db});
        SparseIntArray sparseIntArray = new SparseIntArray();
        X1 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.value_offer_layout, 18);
        sparseIntArray.put(in.swiggy.android.dish.g.guilt_free_tag, 28);
        sparseIntArray.put(in.swiggy.android.dish.g.item_allergen_info, 31);
        sparseIntArray.put(in.swiggy.android.dish.g.restaurant_details_toing, 34);
        sparseIntArray.put(in.swiggy.android.dish.g.restaurant_row, 35);
        sparseIntArray.put(in.swiggy.android.dish.g.price_footer, 36);
        sparseIntArray.put(in.swiggy.android.dish.g.container, 41);
        sparseIntArray.put(in.swiggy.android.dish.g.image_barrier, 42);
        sparseIntArray.put(in.swiggy.android.dish.g.barrier_price_block_bottom, 43);
        sparseIntArray.put(in.swiggy.android.dish.g.offer_icon_barrier, 44);
        sparseIntArray.put(in.swiggy.android.dish.g.item_description_info, 45);
        sparseIntArray.put(in.swiggy.android.dish.g.line_view, 46);
        sparseIntArray.put(in.swiggy.android.dish.g.card_left_guild, 47);
    }

    public m0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 48, W1, X1);
        DlsTextView dlsTextView = (DlsTextView) objArrX[16];
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[22];
        AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) objArrX[23];
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) objArrX[5];
        BadgeSlotView badgeSlotView = (BadgeSlotView) objArrX[29];
        BadgeSlotView badgeSlotView2 = (BadgeSlotView) objArrX[26];
        BadgeSlotView badgeSlotView3 = (BadgeSlotView) objArrX[8];
        BadgeSlotView badgeSlotView4 = (BadgeSlotView) objArrX[9];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[10];
        CardView cardView = (CardView) objArrX[41];
        FrameLayout frameLayout = (FrameLayout) objArrX[32];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[33];
        w wVar = (w) objArrX[39];
        View view2 = (View) objArrX[4];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[28]);
        a0 a0Var = (a0) objArrX[37];
        in.swiggy.dls.componentkit.databinding.a aVar = (in.swiggy.dls.componentkit.databinding.a) objArrX[38];
        ImageView imageView = (ImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[7];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[31]);
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[30];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[11];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[12];
        View view3 = (View) objArrX[46];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[20];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[13];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[21];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[15];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[3];
        PriceComparisonStripView priceComparisonStripView = (PriceComparisonStripView) objArrX[19];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[14];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[36]);
        b0 b0Var = (b0) objArrX[40];
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[34]);
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[35]);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        LinearLayout linearLayout = (LinearLayout) objArrX[27];
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) objArrX[24];
        UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = (UnavailableItemButtonToingVariant) objArrX[25];
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[18]);
        FrameLayout frameLayout3 = (FrameLayout) objArrX[17];
        super(30, view, gVar);
        this.w = dlsTextView;
        this.x = addItemButtonV2;
        this.y = addItemButtonV2ToingVariant;
        this.z = roundedFrameLayout;
        this.A = badgeSlotView;
        this.B = badgeSlotView2;
        this.C = badgeSlotView3;
        this.D = badgeSlotView4;
        this.E = appCompatImageView;
        this.F = cardView;
        this.G = frameLayout;
        this.H = dlsTextView2;
        this.I = wVar;
        this.J = view2;
        this.K = bVar;
        this.L = a0Var;
        this.M = aVar;
        this.N = imageView;
        this.O = appCompatImageView2;
        this.P = appCompatImageView3;
        this.Q = bVar2;
        this.R = dlsTextView3;
        this.S = constraintLayout;
        this.T = dlsTextView4;
        this.U = dlsTextView5;
        this.V = view3;
        this.W = appCompatImageView4;
        this.X = dlsStrikethroughTextView;
        this.Y = dlsTextView6;
        this.Z = dlsStrikethroughTextView2;
        this.c0 = shapeableImageView;
        this.p0 = priceComparisonStripView;
        this.A0 = constraintLayout2;
        this.C0 = bVar3;
        this.c1 = b0Var;
        this.e1 = bVar4;
        this.g1 = bVar5;
        this.p1 = linearLayout;
        this.x1 = unavailableItemButton;
        this.y1 = unavailableItemButtonToingVariant;
        this.A1 = bVar6;
        this.C1 = frameLayout3;
        this.V1 = -1L;
        dlsTextView.setTag(null);
        addItemButtonV2.setTag(null);
        addItemButtonV2ToingVariant.setTag(null);
        roundedFrameLayout.setTag(null);
        badgeSlotView.setTag(null);
        badgeSlotView2.setTag(null);
        badgeSlotView3.setTag(null);
        badgeSlotView4.setTag(null);
        appCompatImageView.setTag(null);
        frameLayout.setTag(null);
        dlsTextView2.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        view2.setTag(null);
        bVar.f6555e = this;
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        if (aVar != null) {
            aVar.f10148k = this;
        }
        imageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        bVar2.f6555e = this;
        dlsTextView3.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        appCompatImageView4.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        dlsTextView6.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        shapeableImageView.setTag(null);
        priceComparisonStripView.setTag(null);
        constraintLayout2.setTag(null);
        bVar3.f6555e = this;
        if (b0Var != null) {
            b0Var.f10148k = this;
        }
        bVar4.f6555e = this;
        bVar5.f6555e = this;
        frameLayout2.setTag(null);
        linearLayout.setTag(null);
        unavailableItemButton.setTag(null);
        unavailableItemButtonToingVariant.setTag(null);
        bVar6.f6555e = this;
        frameLayout3.setTag(null);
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
                    this.V1 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.V1 |= 536870912;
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
        this.L.J(lifecycleOwner);
        this.M.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.c1.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.T1 = (in.swiggy.android.dish.pdp.viewmodels.h) obj;
        synchronized (this) {
            this.V1 |= FileUtils.ONE_GB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:106:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0306  */
    /* JADX WARN: Code duplicated, block: B:108:0x0309  */
    /* JADX WARN: Code duplicated, block: B:109:0x0311  */
    /* JADX WARN: Code duplicated, block: B:110:0x0314  */
    /* JADX WARN: Code duplicated, block: B:113:0x031e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0322  */
    /* JADX WARN: Code duplicated, block: B:117:0x0326  */
    /* JADX WARN: Code duplicated, block: B:120:0x032e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0331  */
    /* JADX WARN: Code duplicated, block: B:125:0x033a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x033c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0341  */
    /* JADX WARN: Code duplicated, block: B:131:0x034a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0351  */
    /* JADX WARN: Code duplicated, block: B:136:0x035b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x035d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0362  */
    /* JADX WARN: Code duplicated, block: B:142:0x036b  */
    /* JADX WARN: Code duplicated, block: B:143:0x036e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0377 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0379  */
    /* JADX WARN: Code duplicated, block: B:150:0x0395  */
    /* JADX WARN: Code duplicated, block: B:153:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:154:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:156:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:159:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:162:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:163:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:173:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:174:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:178:0x0407 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0409  */
    /* JADX WARN: Code duplicated, block: B:181:0x040e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0418  */
    /* JADX WARN: Code duplicated, block: B:185:0x041f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0423  */
    /* JADX WARN: Code duplicated, block: B:189:0x0428  */
    /* JADX WARN: Code duplicated, block: B:192:0x0433  */
    /* JADX WARN: Code duplicated, block: B:194:0x0437  */
    /* JADX WARN: Code duplicated, block: B:196:0x043c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0446  */
    /* JADX WARN: Code duplicated, block: B:200:0x0449  */
    /* JADX WARN: Code duplicated, block: B:204:0x0454 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0456  */
    /* JADX WARN: Code duplicated, block: B:207:0x045b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0465  */
    /* JADX WARN: Code duplicated, block: B:211:0x046c  */
    /* JADX WARN: Code duplicated, block: B:215:0x0476 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0478  */
    /* JADX WARN: Code duplicated, block: B:218:0x047d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0487  */
    /* JADX WARN: Code duplicated, block: B:222:0x048e  */
    /* JADX WARN: Code duplicated, block: B:226:0x0498 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x049a  */
    /* JADX WARN: Code duplicated, block: B:228:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:233:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:236:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:237:0x0505  */
    /* JADX WARN: Code duplicated, block: B:239:0x0509  */
    /* JADX WARN: Code duplicated, block: B:240:0x0510  */
    /* JADX WARN: Code duplicated, block: B:242:0x0514  */
    /* JADX WARN: Code duplicated, block: B:243:0x051b  */
    /* JADX WARN: Code duplicated, block: B:245:0x051f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0526  */
    /* JADX WARN: Code duplicated, block: B:248:0x0536  */
    /* JADX WARN: Code duplicated, block: B:251:0x054f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0551  */
    /* JADX WARN: Code duplicated, block: B:254:0x0556  */
    /* JADX WARN: Code duplicated, block: B:257:0x0560  */
    /* JADX WARN: Code duplicated, block: B:258:0x0563  */
    /* JADX WARN: Code duplicated, block: B:262:0x056c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x056e  */
    /* JADX WARN: Code duplicated, block: B:265:0x0573  */
    /* JADX WARN: Code duplicated, block: B:268:0x057d  */
    /* JADX WARN: Code duplicated, block: B:269:0x0584  */
    /* JADX WARN: Code duplicated, block: B:271:0x0588  */
    /* JADX WARN: Code duplicated, block: B:272:0x058d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0590  */
    /* JADX WARN: Code duplicated, block: B:276:0x059d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:277:0x059f  */
    /* JADX WARN: Code duplicated, block: B:279:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:282:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:283:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:285:0x05b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:289:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:290:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:293:0x05d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x05da  */
    /* JADX WARN: Code duplicated, block: B:295:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:298:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:299:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:301:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:304:0x05ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x0601  */
    /* JADX WARN: Code duplicated, block: B:307:0x0606  */
    /* JADX WARN: Code duplicated, block: B:310:0x0610  */
    /* JADX WARN: Code duplicated, block: B:311:0x0613  */
    /* JADX WARN: Code duplicated, block: B:313:0x0616 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x0618  */
    /* JADX WARN: Code duplicated, block: B:318:0x0679  */
    /* JADX WARN: Code duplicated, block: B:319:0x067f  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:82:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:90:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [androidx.databinding.z] */
    /* JADX WARN: Type inference failed for: r0v70, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r0v79, types: [androidx.databinding.z] */
    /* JADX WARN: Type inference failed for: r0v89, types: [in.swiggy.dls.componentkit.databinding.a] */
    /* JADX WARN: Type inference failed for: r100v10 */
    /* JADX WARN: Type inference failed for: r100v11 */
    /* JADX WARN: Type inference failed for: r100v12 */
    /* JADX WARN: Type inference failed for: r100v4 */
    /* JADX WARN: Type inference failed for: r100v5 */
    /* JADX WARN: Type inference failed for: r100v6 */
    /* JADX WARN: Type inference failed for: r100v8 */
    /* JADX WARN: Type inference failed for: r100v9 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r113v0 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5, types: [in.swiggy.android.dls.imageloading.g] */
    /* JADX WARN: Type inference failed for: r122v0 */
    /* JADX WARN: Type inference failed for: r122v1 */
    /* JADX WARN: Type inference failed for: r124v0 */
    /* JADX WARN: Type inference failed for: r124v1 */
    /* JADX WARN: Type inference failed for: r12v4, types: [in.swiggy.android.dls.imageloading.h] */
    /* JADX WARN: Type inference failed for: r136v0, types: [androidx.databinding.z, in.swiggy.android.dish.databinding.m0] */
    /* JADX WARN: Type inference failed for: r13v2, types: [in.swiggy.dls.common_component_kit.model.l] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v125 */
    /* JADX WARN: Type inference failed for: r2v126, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v132 */
    /* JADX WARN: Type inference failed for: r2v133, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v135, types: [androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v139 */
    /* JADX WARN: Type inference failed for: r2v140, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v147 */
    /* JADX WARN: Type inference failed for: r2v148, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r2v154, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v165 */
    /* JADX WARN: Type inference failed for: r2v172 */
    /* JADX WARN: Type inference failed for: r2v173, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v177 */
    /* JADX WARN: Type inference failed for: r2v178, types: [in.swiggy.android.dish.dishviewmodels.l] */
    /* JADX WARN: Type inference failed for: r2v184, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v191 */
    /* JADX WARN: Type inference failed for: r2v197 */
    /* JADX WARN: Type inference failed for: r2v198, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v215 */
    /* JADX WARN: Type inference failed for: r2v216, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v258 */
    /* JADX WARN: Type inference failed for: r2v259 */
    /* JADX WARN: Type inference failed for: r2v260 */
    /* JADX WARN: Type inference failed for: r2v261 */
    /* JADX WARN: Type inference failed for: r2v262 */
    /* JADX WARN: Type inference failed for: r2v263 */
    /* JADX WARN: Type inference failed for: r2v264 */
    /* JADX WARN: Type inference failed for: r2v265 */
    /* JADX WARN: Type inference failed for: r2v266 */
    /* JADX WARN: Type inference failed for: r2v267 */
    /* JADX WARN: Type inference failed for: r2v268 */
    /* JADX WARN: Type inference failed for: r2v269 */
    /* JADX WARN: Type inference failed for: r2v270 */
    /* JADX WARN: Type inference failed for: r2v271 */
    /* JADX WARN: Type inference failed for: r2v272 */
    /* JADX WARN: Type inference failed for: r2v273 */
    /* JADX WARN: Type inference failed for: r2v274 */
    /* JADX WARN: Type inference failed for: r2v275 */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v43, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35, types: [in.swiggy.dls.componentkit.menuitem.dishtagitem.c] */
    /* JADX WARN: Type inference failed for: r3v37, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v55, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r3v96 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v21, types: [in.swiggy.dls.componentkit.menuitem.dishtagitem.c] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v41, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v50, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r53v3 */
    /* JADX WARN: Type inference failed for: r53v5 */
    /* JADX WARN: Type inference failed for: r5v25, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r68v0 */
    /* JADX WARN: Type inference failed for: r68v1 */
    /* JADX WARN: Type inference failed for: r68v12 */
    /* JADX WARN: Type inference failed for: r68v16 */
    /* JADX WARN: Type inference failed for: r68v17 */
    /* JADX WARN: Type inference failed for: r68v7 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r87v0 */
    /* JADX WARN: Type inference failed for: r87v1 */
    /* JADX WARN: Type inference failed for: r87v3 */
    /* JADX WARN: Type inference failed for: r8v2, types: [in.swiggy.dls.componentkit.menuitem.v] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:204:0x0454
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 3192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dish.databinding.m0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.V1 != 0) {
                    return true;
                }
                return this.L.p() || this.M.p() || this.I.p() || this.c1.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.V1 = 2147483648L;
        }
        this.L.t();
        this.M.t();
        this.I.t();
        this.c1.t();
        C();
    }
}
