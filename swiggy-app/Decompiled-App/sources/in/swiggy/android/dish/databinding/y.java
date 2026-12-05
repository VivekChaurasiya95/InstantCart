package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.customisationsheets.sheets.ui.DlsCustomEllipsisTextView;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends androidx.databinding.z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final DlsTextView A;
    public final androidx.compose.runtime.internal.b B;
    public final DlsCustomEllipsisTextView C;
    public final androidx.compose.runtime.internal.b D;
    public final androidx.compose.runtime.internal.b E;
    public final DlsCustomEllipsisTextView F;
    public final a0 G;
    public final ShapeableImageView H;
    public final DlsTextView I;
    public final c0 J;
    public final UnavailableItemButton K;
    public in.swiggy.android.dish.dishviewmodels.c0 L;
    public final ConstraintLayout M;
    public p N;
    public long O;
    public final Guideline w;
    public final AddItemButton x;
    public final LinearLayout y;
    public final w z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(22);
        P = zVar;
        zVar.Q(1, new String[]{"layout_dish_v4_header_layout", "layout_dish_v4_name_layout", "layout_dish_rating_layout"}, new int[]{14, 15, 16}, new int[]{in.swiggy.android.dish.h.layout_dish_v4_header_layout, in.swiggy.android.dish.h.layout_dish_v4_name_layout, in.swiggy.android.dish.h.layout_dish_rating_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.guilt_free_tag, 2);
        sparseIntArray.put(in.swiggy.android.dish.g.half_width_allergen_info, 8);
        sparseIntArray.put(in.swiggy.android.dish.g.full_width_allergen_info, 9);
        sparseIntArray.put(in.swiggy.android.dish.g.item_chevron_icon, 17);
        sparseIntArray.put(in.swiggy.android.dish.g.bottom_barrier, 18);
        sparseIntArray.put(in.swiggy.android.dish.g.item_detail_bottom_barrier, 19);
        sparseIntArray.put(in.swiggy.android.dish.g.card_left_guild, 20);
        sparseIntArray.put(in.swiggy.android.dish.g.card_right_guild, 21);
    }

    public y(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 22, P, Q);
        Guideline guideline = (Guideline) objArrX[13];
        AddItemButton addItemButton = (AddItemButton) objArrX[11];
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        w wVar = (w) objArrX[16];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]);
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView = (DlsCustomEllipsisTextView) objArrX[7];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView2 = (DlsCustomEllipsisTextView) objArrX[6];
        a0 a0Var = (a0) objArrX[14];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[10];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        c0 c0Var = (c0) objArrX[15];
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) objArrX[12];
        super(14, view, gVar);
        this.w = guideline;
        this.x = addItemButton;
        this.y = linearLayout;
        this.z = wVar;
        this.A = dlsTextView;
        this.B = bVar;
        this.C = dlsCustomEllipsisTextView;
        this.D = bVar2;
        this.E = bVar3;
        this.F = dlsCustomEllipsisTextView2;
        this.G = a0Var;
        this.H = shapeableImageView;
        this.I = dlsTextView2;
        this.J = c0Var;
        this.K = unavailableItemButton;
        this.O = -1L;
        guideline.setTag(null);
        addItemButton.setTag(null);
        linearLayout.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        bVar.f6555e = this;
        dlsCustomEllipsisTextView.setTag(null);
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        dlsCustomEllipsisTextView2.setTag(null);
        if (a0Var != null) {
            a0Var.f10148k = this;
        }
        shapeableImageView.setTag(null);
        linearLayout2.setTag(null);
        dlsTextView2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        if (c0Var != null) {
            c0Var.f10148k = this;
        }
        unavailableItemButton.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.L = (in.swiggy.android.dish.dishviewmodels.c0) obj;
        synchronized (this) {
            this.O |= 16384;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0210  */
    /* JADX WARN: Code duplicated, block: B:104:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x021d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0220  */
    /* JADX WARN: Code duplicated, block: B:109:0x0228 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x022a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0230  */
    /* JADX WARN: Code duplicated, block: B:115:0x023a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x023c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0244  */
    /* JADX WARN: Code duplicated, block: B:121:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0250  */
    /* JADX WARN: Code duplicated, block: B:123:0x0253  */
    /* JADX WARN: Code duplicated, block: B:124:0x0256  */
    /* JADX WARN: Code duplicated, block: B:125:0x0259  */
    /* JADX WARN: Code duplicated, block: B:128:0x0263 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0265  */
    /* JADX WARN: Code duplicated, block: B:131:0x026a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0272  */
    /* JADX WARN: Code duplicated, block: B:135:0x0275  */
    /* JADX WARN: Code duplicated, block: B:139:0x027f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x0281  */
    /* JADX WARN: Code duplicated, block: B:142:0x0288  */
    /* JADX WARN: Code duplicated, block: B:145:0x028f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0296  */
    /* JADX WARN: Code duplicated, block: B:148:0x0299  */
    /* JADX WARN: Code duplicated, block: B:149:0x029c  */
    /* JADX WARN: Code duplicated, block: B:150:0x029f  */
    /* JADX WARN: Code duplicated, block: B:153:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:160:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:171:0x02de  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:176:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:179:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:182:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:183:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:187:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x030a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0311  */
    /* JADX WARN: Code duplicated, block: B:193:0x0318  */
    /* JADX WARN: Code duplicated, block: B:194:0x0362  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:252:0x04c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:254:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:257:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:259:0x04d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:262:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:265:0x04e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:268:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:269:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:272:0x0501 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:273:0x0503  */
    /* JADX WARN: Code duplicated, block: B:275:0x0508  */
    /* JADX WARN: Code duplicated, block: B:278:0x0510  */
    /* JADX WARN: Code duplicated, block: B:279:0x0513  */
    /* JADX WARN: Code duplicated, block: B:281:0x0518  */
    /* JADX WARN: Code duplicated, block: B:284:0x0522 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x0524  */
    /* JADX WARN: Code duplicated, block: B:286:0x0527  */
    /* JADX WARN: Code duplicated, block: B:288:0x052b  */
    /* JADX WARN: Code duplicated, block: B:289:0x052d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0536  */
    /* JADX WARN: Code duplicated, block: B:294:0x0541 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x0543  */
    /* JADX WARN: Code duplicated, block: B:296:0x0546  */
    /* JADX WARN: Code duplicated, block: B:298:0x054a  */
    /* JADX WARN: Code duplicated, block: B:300:0x0551  */
    /* JADX WARN: Code duplicated, block: B:303:0x055b  */
    /* JADX WARN: Code duplicated, block: B:304:0x0564  */
    /* JADX WARN: Code duplicated, block: B:307:0x056c  */
    /* JADX WARN: Code duplicated, block: B:309:0x0601  */
    /* JADX WARN: Code duplicated, block: B:312:0x0611  */
    /* JADX WARN: Code duplicated, block: B:315:0x061e  */
    /* JADX WARN: Code duplicated, block: B:317:0x0625  */
    /* JADX WARN: Code duplicated, block: B:319:0x062d  */
    /* JADX WARN: Code duplicated, block: B:322:0x063e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0651  */
    /* JADX WARN: Code duplicated, block: B:327:0x0659  */
    /* JADX WARN: Code duplicated, block: B:328:0x0665  */
    /* JADX WARN: Code duplicated, block: B:331:0x066f  */
    /* JADX WARN: Code duplicated, block: B:334:0x0681  */
    /* JADX WARN: Code duplicated, block: B:336:0x0698  */
    /* JADX WARN: Code duplicated, block: B:339:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:342:0x06be  */
    /* JADX WARN: Code duplicated, block: B:344:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:347:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:350:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:353:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:356:0x0704  */
    /* JADX WARN: Code duplicated, block: B:359:0x0723  */
    /* JADX WARN: Code duplicated, block: B:362:0x072e  */
    /* JADX WARN: Code duplicated, block: B:365:0x0739  */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0182  */
    /* JADX WARN: Code duplicated, block: B:57:0x0188  */
    /* JADX WARN: Code duplicated, block: B:60:0x018f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0192  */
    /* JADX WARN: Code duplicated, block: B:63:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0198  */
    /* JADX WARN: Code duplicated, block: B:66:0x019e  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01be  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:96:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0209  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i4;
        boolean z11;
        int i5;
        boolean z12;
        boolean z13;
        long j7;
        TextStyle textStyle;
        String str;
        in.swiggy.android.dish.dishviewmodels.n nVar;
        in.swiggy.android.dish.dishviewmodels.q qVar;
        com.google.android.gms.dynamic.d dVar;
        p pVar;
        Function0 function0;
        com.google.android.exoplayer2.text.pgs.c cVar;
        in.swiggy.android.dls.addbutton.f fVar;
        in.swiggy.android.menucommons.viewmodel.b bVar;
        ObservableBoolean observableBoolean;
        String str2;
        String str3;
        String str4;
        in.swiggy.android.dish.dishviewmodels.l lVar;
        in.swiggy.android.dish.dishviewmodels.g gVar;
        String str5;
        int i6;
        float dimension;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        long j8;
        boolean z18;
        boolean z19;
        boolean z20;
        long j9;
        boolean z21;
        boolean z22;
        long j10;
        boolean z23;
        boolean z24;
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        in.swiggy.android.dish.dishviewmodels.g gVar2;
        boolean z25;
        boolean z26;
        ObservableBoolean observableBoolean2;
        long j11;
        long j12;
        Resources resources;
        int i7;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean zM4;
        in.swiggy.android.menucommons.viewmodel.b bVar2;
        String str6;
        p pVar2;
        com.google.android.gms.dynamic.d dVar2;
        long j13;
        boolean z31;
        long j14;
        boolean z32;
        boolean z33;
        long j15;
        boolean z34;
        long j16;
        int i8;
        int i9;
        boolean z35;
        int i10;
        int i11;
        boolean z36;
        in.swiggy.android.dish.dishviewmodels.l lVar2;
        in.swiggy.android.dish.dishviewmodels.l lVar3;
        boolean z37;
        String str7;
        int i12;
        int i13;
        ObservableBoolean observableBoolean3;
        int i14;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableInt observableInt3;
        long j17;
        long j18;
        ObservableField observableField3;
        ObservableInt observableInt4;
        ObservableBoolean observableBoolean4;
        boolean z38;
        long j19;
        long j20;
        long j21;
        boolean zO4;
        boolean zBooleanValue;
        boolean z39;
        boolean zD4;
        boolean zL4;
        in.swiggy.android.menucommons.viewmodel.b bVar3;
        String str8;
        String str9;
        in.swiggy.android.dls.addbutton.f fVar2;
        Function0 function0K4;
        String str10;
        com.google.android.exoplayer2.text.pgs.c cVar2;
        String str11;
        p pVar3;
        in.swiggy.android.dish.dishviewmodels.q qVarH4;
        in.swiggy.android.dish.dishviewmodels.n nVarG4;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.L;
        if ((65468 & j2) != 0) {
            long j22 = j2 & 49152;
            if (j22 != 0) {
                if (c0Var != null) {
                    j3 = 53248;
                    fVar2 = (in.swiggy.android.dls.addbutton.f) c0Var.l3.getF87262a();
                    function0K4 = c0Var.k4();
                    j4 = 51200;
                    str10 = (String) c0Var.a3.getF87262a();
                    z39 = c0Var.C;
                    zL4 = c0Var.l4();
                    j5 = 50176;
                    cVar2 = c0Var.j3;
                    str11 = (String) c0Var.Z2.getF87262a();
                    qVarH4 = c0Var.h4();
                    j6 = 49664;
                    pVar3 = this.N;
                    if (pVar3 == null) {
                        pVar3 = new p(3);
                        this.N = pVar3;
                    }
                    pVar3.b = c0Var;
                    zD4 = c0Var.d4();
                    in.swiggy.android.menucommons.viewmodel.b bVarI4 = c0Var.i4();
                    nVarG4 = c0Var.g4();
                    zBooleanValue = ((Boolean) c0Var.L2.getF87262a()).booleanValue();
                    str8 = c0Var.v;
                    str9 = c0Var.s;
                    com.google.android.gms.dynamic.d dVar3 = c0Var.i3;
                    zO4 = c0Var.o4();
                    zM4 = c0Var.m4();
                    dVar2 = dVar3;
                    bVar3 = bVarI4;
                } else {
                    j3 = 53248;
                    j4 = 51200;
                    j5 = 50176;
                    j6 = 49664;
                    zO4 = false;
                    zBooleanValue = false;
                    z39 = false;
                    zD4 = false;
                    zL4 = false;
                    zM4 = false;
                    bVar3 = null;
                    str8 = null;
                    str9 = null;
                    fVar2 = null;
                    function0K4 = null;
                    str10 = null;
                    cVar2 = null;
                    str11 = null;
                    pVar3 = null;
                    qVarH4 = null;
                    dVar2 = null;
                    nVarG4 = null;
                }
                if (j22 != 0) {
                    j2 |= z39 ? 33554432L : 16777216L;
                }
                if ((j2 & 49152) != 0) {
                    j2 |= zL4 ? 2199023255552L : FileUtils.ONE_TB;
                }
                if ((j2 & 49152) != 0) {
                    j2 |= zM4 ? 524288L : 262144L;
                }
                boolean z40 = bVar3 != null ? bVar3.f56161d : false;
                textStyle = zM4 ? TextStyle.BODY2_REGULAR : TextStyle.BODY1_REGULAR;
                String str12 = str8;
                bVar2 = bVar3;
                String str13 = str9;
                z12 = zO4;
                j2 = j2;
                qVar = qVarH4;
                nVar = nVarG4;
                z2 = zD4;
                z30 = zL4;
                str6 = str11;
                pVar2 = pVar3;
                z29 = z39;
                cVar = cVar2;
                function0 = function0K4;
                str3 = str10;
                z28 = zBooleanValue;
                fVar = fVar2;
                str5 = str13;
                z27 = z40;
                str = str12;
            } else {
                j3 = 53248;
                j4 = 51200;
                j5 = 50176;
                j6 = 49664;
                z12 = false;
                z27 = false;
                z28 = false;
                z29 = false;
                z2 = false;
                z30 = false;
                zM4 = false;
                bVar2 = null;
                str = null;
                str5 = null;
                fVar = null;
                function0 = null;
                str3 = null;
                cVar = null;
                str6 = null;
                pVar2 = null;
                dVar2 = null;
                qVar = null;
                nVar = null;
                textStyle = null;
            }
            if ((j2 & 49156) != 0) {
                j13 = j2;
                ObservableBoolean observableBoolean5 = c0Var != null ? c0Var.f43693k : null;
                R(2, observableBoolean5);
                if (observableBoolean5 != null) {
                    z31 = observableBoolean5.b;
                }
                j14 = j13 & 61448;
                z32 = z31;
                if (j14 != 0) {
                    if (c0Var != null) {
                        observableBoolean4 = c0Var.d2;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(3, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z38 = observableBoolean4.b;
                    } else {
                        z38 = false;
                    }
                    if (j14 != 0) {
                        if (z38) {
                            j21 = 134217728;
                        } else {
                            j21 = 67108864;
                        }
                        j13 |= j21;
                    }
                    boolean z41 = !z38;
                    if ((j13 & 61448) != 0) {
                        if (z38) {
                            j20 = 4194304;
                        } else {
                            j20 = 8388608;
                        }
                        j13 |= j20;
                    }
                    if ((j13 & 53256) != 0) {
                        if (z38) {
                            j19 = 68719476736L;
                        } else {
                            j19 = 137438953472L;
                        }
                        j13 |= j19;
                    }
                    z33 = z38;
                    long j23 = j13;
                    z34 = z41;
                    j15 = j23;
                } else {
                    z33 = false;
                    j15 = j13;
                    z34 = false;
                }
                j16 = j15;
                if ((j15 & 49168) == 0) {
                    i8 = 0;
                } else {
                    if (c0Var != null) {
                        observableInt4 = c0Var.x;
                    } else {
                        observableInt4 = null;
                    }
                    R(4, observableInt4);
                    if (observableInt4 != null) {
                        i8 = observableInt4.b;
                    } else {
                        i8 = 0;
                    }
                }
                if ((j16 & 49184) != 0) {
                    if (c0Var != null) {
                        observableField3 = c0Var.W1;
                    } else {
                        observableField3 = null;
                    }
                    i9 = i8;
                    R(5, observableField3);
                    in.swiggy.android.dish.dishviewmodels.g gVar3 = observableField3 != null ? (in.swiggy.android.dish.dishviewmodels.g) observableField3.e() : null;
                    gVar = gVar3;
                    if ((j16 & 53256) != 0) {
                        if (c0Var != null) {
                            z35 = c0Var.w;
                        } else {
                            z35 = false;
                        }
                        if ((j16 & 49152) != 0) {
                            if (z35) {
                                j18 = 2097152;
                            } else {
                                j18 = FileUtils.ONE_MB;
                            }
                            j16 |= j18;
                        }
                        if ((j16 & 53256) != 0) {
                            if (z35) {
                                j17 = 2147483648L;
                            } else {
                                j17 = FileUtils.ONE_GB;
                            }
                            j16 |= j17;
                        }
                        if ((j16 & 49152) != 0) {
                            i10 = 0;
                        } else if (z35) {
                            i10 = 4;
                        } else {
                            i10 = 8;
                        }
                    } else {
                        z35 = false;
                        i10 = 0;
                    }
                    if ((j16 & 49280) != 0) {
                        if (c0Var != null) {
                            observableInt3 = c0Var.j2;
                        } else {
                            observableInt3 = null;
                        }
                        z11 = z35;
                        R(7, observableInt3);
                        if (observableInt3 != null) {
                            i11 = observableInt3.b;
                        }
                        if ((j16 & 49408) != 0) {
                            if (c0Var != null) {
                                observableField2 = c0Var.V1;
                            } else {
                                observableField2 = null;
                            }
                            i3 = i11;
                            R(8, observableField2);
                            if (observableField2 != null) {
                                lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                            } else {
                                lVar2 = null;
                            }
                            if (lVar2 != null) {
                                z36 = lVar2.b;
                            } else {
                                z36 = false;
                            }
                        } else {
                            i3 = i11;
                            z36 = false;
                            lVar2 = null;
                        }
                        if ((j16 & j6) != 0) {
                            lVar3 = lVar2;
                            if (c0Var != null) {
                                observableField = c0Var.o2;
                            } else {
                                observableField = null;
                            }
                            z37 = z36;
                            R(9, observableField);
                            str7 = observableField != null ? (String) observableField.e() : null;
                            if ((j16 & j5) != 0) {
                                if (c0Var != null) {
                                    observableInt2 = c0Var.f3;
                                } else {
                                    observableInt2 = null;
                                }
                                str2 = str7;
                                R(10, observableInt2);
                                if (observableInt2 != null) {
                                    i12 = observableInt2.b;
                                }
                                if ((j16 & j4) != 0) {
                                    if (c0Var != null) {
                                        observableInt = c0Var.f2;
                                    } else {
                                        observableInt = null;
                                    }
                                    i6 = i12;
                                    R(11, observableInt);
                                    if (observableInt != null) {
                                        i13 = observableInt.b;
                                    }
                                    if ((j16 & j3) != 0) {
                                        if (c0Var != null) {
                                            observableBoolean3 = c0Var.m2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        i14 = i13;
                                        R(12, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                            in.swiggy.android.dish.dishviewmodels.l lVar4 = lVar3;
                                            gVar = gVar;
                                            lVar = lVar4;
                                            p pVar4 = pVar2;
                                            z3 = observableBoolean3.b;
                                            textStyle = textStyle;
                                            str3 = str3;
                                            fVar = fVar;
                                            function0 = function0;
                                            cVar = cVar;
                                            z2 = z2;
                                            observableBoolean = observableBoolean3;
                                            str = str;
                                            nVar = nVar;
                                            str2 = str2;
                                            z12 = z12;
                                            i3 = i3;
                                            i4 = i14;
                                            str5 = str5;
                                            qVar = qVar;
                                            i6 = i6;
                                            z13 = z34;
                                            str4 = str6;
                                            bVar = bVar2;
                                            i2 = i10;
                                            z10 = z37;
                                            i5 = i9;
                                            z6 = z30;
                                            boolean z42 = z29;
                                            z = z27;
                                            dVar = dVar2;
                                            j7 = j16;
                                            z8 = zM4;
                                            z9 = z32;
                                            z5 = z42;
                                            z7 = z33;
                                            z4 = z28;
                                            pVar = pVar4;
                                        } else {
                                            lVar = lVar3;
                                            observableBoolean = observableBoolean3;
                                            i4 = i14;
                                        }
                                    } else {
                                        lVar = lVar3;
                                        i4 = i13;
                                        observableBoolean = null;
                                    }
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z43 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z43;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar2;
                                    z3 = false;
                                } else {
                                    i6 = i12;
                                }
                                i13 = 0;
                                if ((j16 & j3) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean3 = c0Var.m2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i14 = i13;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        in.swiggy.android.dish.dishviewmodels.l lVar5 = lVar3;
                                        gVar = gVar;
                                        lVar = lVar5;
                                        p pVar5 = pVar2;
                                        z3 = observableBoolean3.b;
                                        textStyle = textStyle;
                                        str3 = str3;
                                        fVar = fVar;
                                        function0 = function0;
                                        cVar = cVar;
                                        z2 = z2;
                                        observableBoolean = observableBoolean3;
                                        str = str;
                                        nVar = nVar;
                                        str2 = str2;
                                        z12 = z12;
                                        i3 = i3;
                                        i4 = i14;
                                        str5 = str5;
                                        qVar = qVar;
                                        i6 = i6;
                                        z13 = z34;
                                        str4 = str6;
                                        bVar = bVar2;
                                        i2 = i10;
                                        z10 = z37;
                                        i5 = i9;
                                        z6 = z30;
                                        boolean z44 = z29;
                                        z = z27;
                                        dVar = dVar2;
                                        j7 = j16;
                                        z8 = zM4;
                                        z9 = z32;
                                        z5 = z44;
                                        z7 = z33;
                                        z4 = z28;
                                        pVar = pVar5;
                                    } else {
                                        lVar = lVar3;
                                        observableBoolean = observableBoolean3;
                                        i4 = i14;
                                    }
                                } else {
                                    lVar = lVar3;
                                    i4 = i13;
                                    observableBoolean = null;
                                }
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z45 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z45;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar2;
                                z3 = false;
                            } else {
                                str2 = str7;
                            }
                            i12 = 0;
                            if ((j16 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.f2;
                                } else {
                                    observableInt = null;
                                }
                                i6 = i12;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i13 = observableInt.b;
                                }
                                if ((j16 & j3) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean3 = c0Var.m2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i14 = i13;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        in.swiggy.android.dish.dishviewmodels.l lVar6 = lVar3;
                                        gVar = gVar;
                                        lVar = lVar6;
                                        p pVar6 = pVar2;
                                        z3 = observableBoolean3.b;
                                        textStyle = textStyle;
                                        str3 = str3;
                                        fVar = fVar;
                                        function0 = function0;
                                        cVar = cVar;
                                        z2 = z2;
                                        observableBoolean = observableBoolean3;
                                        str = str;
                                        nVar = nVar;
                                        str2 = str2;
                                        z12 = z12;
                                        i3 = i3;
                                        i4 = i14;
                                        str5 = str5;
                                        qVar = qVar;
                                        i6 = i6;
                                        z13 = z34;
                                        str4 = str6;
                                        bVar = bVar2;
                                        i2 = i10;
                                        z10 = z37;
                                        i5 = i9;
                                        z6 = z30;
                                        boolean z46 = z29;
                                        z = z27;
                                        dVar = dVar2;
                                        j7 = j16;
                                        z8 = zM4;
                                        z9 = z32;
                                        z5 = z46;
                                        z7 = z33;
                                        z4 = z28;
                                        pVar = pVar6;
                                    } else {
                                        lVar = lVar3;
                                        observableBoolean = observableBoolean3;
                                        i4 = i14;
                                    }
                                } else {
                                    lVar = lVar3;
                                    i4 = i13;
                                    observableBoolean = null;
                                }
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z47 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z47;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar2;
                                z3 = false;
                            } else {
                                i6 = i12;
                            }
                            i13 = 0;
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar7 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar7;
                                    p pVar7 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z48 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z48;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar7;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z49 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z49;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            lVar3 = lVar2;
                            z37 = z36;
                        }
                        if ((j16 & j5) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str2 = str7;
                            R(10, observableInt2);
                            if (observableInt2 != null) {
                                i12 = observableInt2.b;
                            }
                            if ((j16 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.f2;
                                } else {
                                    observableInt = null;
                                }
                                i6 = i12;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i13 = observableInt.b;
                                }
                                if ((j16 & j3) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean3 = c0Var.m2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i14 = i13;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        in.swiggy.android.dish.dishviewmodels.l lVar8 = lVar3;
                                        gVar = gVar;
                                        lVar = lVar8;
                                        p pVar8 = pVar2;
                                        z3 = observableBoolean3.b;
                                        textStyle = textStyle;
                                        str3 = str3;
                                        fVar = fVar;
                                        function0 = function0;
                                        cVar = cVar;
                                        z2 = z2;
                                        observableBoolean = observableBoolean3;
                                        str = str;
                                        nVar = nVar;
                                        str2 = str2;
                                        z12 = z12;
                                        i3 = i3;
                                        i4 = i14;
                                        str5 = str5;
                                        qVar = qVar;
                                        i6 = i6;
                                        z13 = z34;
                                        str4 = str6;
                                        bVar = bVar2;
                                        i2 = i10;
                                        z10 = z37;
                                        i5 = i9;
                                        z6 = z30;
                                        boolean z410 = z29;
                                        z = z27;
                                        dVar = dVar2;
                                        j7 = j16;
                                        z8 = zM4;
                                        z9 = z32;
                                        z5 = z410;
                                        z7 = z33;
                                        z4 = z28;
                                        pVar = pVar8;
                                    } else {
                                        lVar = lVar3;
                                        observableBoolean = observableBoolean3;
                                        i4 = i14;
                                    }
                                } else {
                                    lVar = lVar3;
                                    i4 = i13;
                                    observableBoolean = null;
                                }
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar2;
                                z3 = false;
                            } else {
                                i6 = i12;
                            }
                            i13 = 0;
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar9 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar9;
                                    p pVar9 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z412 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z412;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar9;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z413 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z413;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            str2 = str7;
                        }
                        i12 = 0;
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar10 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar10;
                                    p pVar10 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z414 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z414;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar10;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z415 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z415;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar11 = lVar3;
                                gVar = gVar;
                                lVar = lVar11;
                                p pVar11 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z416 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z416;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar11;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z417 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z417;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        z11 = z35;
                    }
                    i11 = 0;
                    if ((j16 & 49408) != 0) {
                        if (c0Var != null) {
                            observableField2 = c0Var.V1;
                        } else {
                            observableField2 = null;
                        }
                        i3 = i11;
                        R(8, observableField2);
                        if (observableField2 != null) {
                            lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z36 = lVar2.b;
                        } else {
                            z36 = false;
                        }
                    } else {
                        i3 = i11;
                        z36 = false;
                        lVar2 = null;
                    }
                    if ((j16 & j6) != 0) {
                        lVar3 = lVar2;
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        z37 = z36;
                        R(9, observableField);
                        if (observableField != null) {
                        }
                        if ((j16 & j5) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str2 = str7;
                            R(10, observableInt2);
                            if (observableInt2 != null) {
                                i12 = observableInt2.b;
                            }
                            if ((j16 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.f2;
                                } else {
                                    observableInt = null;
                                }
                                i6 = i12;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i13 = observableInt.b;
                                }
                                if ((j16 & j3) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean3 = c0Var.m2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i14 = i13;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        in.swiggy.android.dish.dishviewmodels.l lVar12 = lVar3;
                                        gVar = gVar;
                                        lVar = lVar12;
                                        p pVar12 = pVar2;
                                        z3 = observableBoolean3.b;
                                        textStyle = textStyle;
                                        str3 = str3;
                                        fVar = fVar;
                                        function0 = function0;
                                        cVar = cVar;
                                        z2 = z2;
                                        observableBoolean = observableBoolean3;
                                        str = str;
                                        nVar = nVar;
                                        str2 = str2;
                                        z12 = z12;
                                        i3 = i3;
                                        i4 = i14;
                                        str5 = str5;
                                        qVar = qVar;
                                        i6 = i6;
                                        z13 = z34;
                                        str4 = str6;
                                        bVar = bVar2;
                                        i2 = i10;
                                        z10 = z37;
                                        i5 = i9;
                                        z6 = z30;
                                        boolean z418 = z29;
                                        z = z27;
                                        dVar = dVar2;
                                        j7 = j16;
                                        z8 = zM4;
                                        z9 = z32;
                                        z5 = z418;
                                        z7 = z33;
                                        z4 = z28;
                                        pVar = pVar12;
                                    } else {
                                        lVar = lVar3;
                                        observableBoolean = observableBoolean3;
                                        i4 = i14;
                                    }
                                } else {
                                    lVar = lVar3;
                                    i4 = i13;
                                    observableBoolean = null;
                                }
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z419 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z419;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar2;
                                z3 = false;
                            } else {
                                i6 = i12;
                            }
                            i13 = 0;
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar13 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar13;
                                    p pVar13 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z4110 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z4110;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar13;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            str2 = str7;
                        }
                        i12 = 0;
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar14 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar14;
                                    p pVar14 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z4112 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z4112;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar14;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4113 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4113;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar15 = lVar3;
                                gVar = gVar;
                                lVar = lVar15;
                                p pVar15 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4114 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4114;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar15;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4115 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4115;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        lVar3 = lVar2;
                        z37 = z36;
                    }
                    if ((j16 & j5) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str2 = str7;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i12 = observableInt2.b;
                        }
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar16 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar16;
                                    p pVar16 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z4116 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z4116;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar16;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4117 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4117;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar17 = lVar3;
                                gVar = gVar;
                                lVar = lVar17;
                                p pVar17 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4118 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4118;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar17;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4119 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4119;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        str2 = str7;
                    }
                    i12 = 0;
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar18 = lVar3;
                                gVar = gVar;
                                lVar = lVar18;
                                p pVar18 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z41110 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z41110;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar18;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar19 = lVar3;
                            gVar = gVar;
                            lVar = lVar19;
                            p pVar19 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41112 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41112;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar19;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41113 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41113;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    i9 = i8;
                }
                gVar = gVar3;
                if ((j16 & 53256) != 0) {
                    if (c0Var != null) {
                        z35 = c0Var.w;
                    } else {
                        z35 = false;
                    }
                    if ((j16 & 49152) != 0) {
                        if (z35) {
                            j18 = 2097152;
                        } else {
                            j18 = FileUtils.ONE_MB;
                        }
                        j16 |= j18;
                    }
                    if ((j16 & 53256) != 0) {
                        if (z35) {
                            j17 = 2147483648L;
                        } else {
                            j17 = FileUtils.ONE_GB;
                        }
                        j16 |= j17;
                    }
                    if ((j16 & 49152) != 0) {
                        i10 = 0;
                    } else if (z35) {
                        i10 = 4;
                    } else {
                        i10 = 8;
                    }
                } else {
                    z35 = false;
                    i10 = 0;
                }
                if ((j16 & 49280) != 0) {
                    if (c0Var != null) {
                        observableInt3 = c0Var.j2;
                    } else {
                        observableInt3 = null;
                    }
                    z11 = z35;
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                        i11 = observableInt3.b;
                    }
                    if ((j16 & 49408) != 0) {
                        if (c0Var != null) {
                            observableField2 = c0Var.V1;
                        } else {
                            observableField2 = null;
                        }
                        i3 = i11;
                        R(8, observableField2);
                        if (observableField2 != null) {
                            lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z36 = lVar2.b;
                        } else {
                            z36 = false;
                        }
                    } else {
                        i3 = i11;
                        z36 = false;
                        lVar2 = null;
                    }
                    if ((j16 & j6) != 0) {
                        lVar3 = lVar2;
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        z37 = z36;
                        R(9, observableField);
                        if (observableField != null) {
                        }
                        if ((j16 & j5) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str2 = str7;
                            R(10, observableInt2);
                            if (observableInt2 != null) {
                                i12 = observableInt2.b;
                            }
                            if ((j16 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.f2;
                                } else {
                                    observableInt = null;
                                }
                                i6 = i12;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i13 = observableInt.b;
                                }
                                if ((j16 & j3) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean3 = c0Var.m2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i14 = i13;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        in.swiggy.android.dish.dishviewmodels.l lVar110 = lVar3;
                                        gVar = gVar;
                                        lVar = lVar110;
                                        p pVar110 = pVar2;
                                        z3 = observableBoolean3.b;
                                        textStyle = textStyle;
                                        str3 = str3;
                                        fVar = fVar;
                                        function0 = function0;
                                        cVar = cVar;
                                        z2 = z2;
                                        observableBoolean = observableBoolean3;
                                        str = str;
                                        nVar = nVar;
                                        str2 = str2;
                                        z12 = z12;
                                        i3 = i3;
                                        i4 = i14;
                                        str5 = str5;
                                        qVar = qVar;
                                        i6 = i6;
                                        z13 = z34;
                                        str4 = str6;
                                        bVar = bVar2;
                                        i2 = i10;
                                        z10 = z37;
                                        i5 = i9;
                                        z6 = z30;
                                        boolean z41114 = z29;
                                        z = z27;
                                        dVar = dVar2;
                                        j7 = j16;
                                        z8 = zM4;
                                        z9 = z32;
                                        z5 = z41114;
                                        z7 = z33;
                                        z4 = z28;
                                        pVar = pVar110;
                                    } else {
                                        lVar = lVar3;
                                        observableBoolean = observableBoolean3;
                                        i4 = i14;
                                    }
                                } else {
                                    lVar = lVar3;
                                    i4 = i13;
                                    observableBoolean = null;
                                }
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z41115 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z41115;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar2;
                                z3 = false;
                            } else {
                                i6 = i12;
                            }
                            i13 = 0;
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar111 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar111;
                                    p pVar111 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z41116 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z41116;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar111;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41117 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41117;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            str2 = str7;
                        }
                        i12 = 0;
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar112 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar112;
                                    p pVar112 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z41118 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z41118;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar112;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41119 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41119;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar113 = lVar3;
                                gVar = gVar;
                                lVar = lVar113;
                                p pVar113 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411110 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411110;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar113;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        lVar3 = lVar2;
                        z37 = z36;
                    }
                    if ((j16 & j5) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str2 = str7;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i12 = observableInt2.b;
                        }
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar114 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar114;
                                    p pVar114 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z411112 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z411112;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar114;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z411113 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z411113;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar115 = lVar3;
                                gVar = gVar;
                                lVar = lVar115;
                                p pVar115 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411114 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411114;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar115;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411115 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411115;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        str2 = str7;
                    }
                    i12 = 0;
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar116 = lVar3;
                                gVar = gVar;
                                lVar = lVar116;
                                p pVar116 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411116 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411116;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar116;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411117 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411117;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar117 = lVar3;
                            gVar = gVar;
                            lVar = lVar117;
                            p pVar117 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z411118 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z411118;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar117;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z411119 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z411119;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    z11 = z35;
                }
                i11 = 0;
                if ((j16 & 49408) != 0) {
                    if (c0Var != null) {
                        observableField2 = c0Var.V1;
                    } else {
                        observableField2 = null;
                    }
                    i3 = i11;
                    R(8, observableField2);
                    if (observableField2 != null) {
                        lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z36 = lVar2.b;
                    } else {
                        z36 = false;
                    }
                } else {
                    i3 = i11;
                    z36 = false;
                    lVar2 = null;
                }
                if ((j16 & j6) != 0) {
                    lVar3 = lVar2;
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    z37 = z36;
                    R(9, observableField);
                    if (observableField != null) {
                    }
                    if ((j16 & j5) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str2 = str7;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i12 = observableInt2.b;
                        }
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar118 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar118;
                                    p pVar118 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z4111110 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z4111110;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar118;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar119 = lVar3;
                                gVar = gVar;
                                lVar = lVar119;
                                p pVar119 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4111112 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4111112;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar119;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111113 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111113;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        str2 = str7;
                    }
                    i12 = 0;
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar1110 = lVar3;
                                gVar = gVar;
                                lVar = lVar1110;
                                p pVar1110 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4111114 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4111114;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar1110;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111115 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111115;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar1111 = lVar3;
                            gVar = gVar;
                            lVar = lVar1111;
                            p pVar1111 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111116 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111116;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar1111;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z4111117 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z4111117;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    lVar3 = lVar2;
                    z37 = z36;
                }
                if ((j16 & j5) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str2 = str7;
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i12 = observableInt2.b;
                    }
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar1112 = lVar3;
                                gVar = gVar;
                                lVar = lVar1112;
                                p pVar1112 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4111118 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4111118;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar1112;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111119 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111119;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar1113 = lVar3;
                            gVar = gVar;
                            lVar = lVar1113;
                            p pVar1113 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111110 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111110;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar1113;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41111111 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41111111;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    str2 = str7;
                }
                i12 = 0;
                if ((j16 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.f2;
                    } else {
                        observableInt = null;
                    }
                    i6 = i12;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    }
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar1114 = lVar3;
                            gVar = gVar;
                            lVar = lVar1114;
                            p pVar1114 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111112 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111112;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar1114;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41111113 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41111113;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    i6 = i12;
                }
                i13 = 0;
                if ((j16 & j3) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.m2;
                    } else {
                        observableBoolean3 = null;
                    }
                    i14 = i13;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        in.swiggy.android.dish.dishviewmodels.l lVar1115 = lVar3;
                        gVar = gVar;
                        lVar = lVar1115;
                        p pVar1115 = pVar2;
                        z3 = observableBoolean3.b;
                        textStyle = textStyle;
                        str3 = str3;
                        fVar = fVar;
                        function0 = function0;
                        cVar = cVar;
                        z2 = z2;
                        observableBoolean = observableBoolean3;
                        str = str;
                        nVar = nVar;
                        str2 = str2;
                        z12 = z12;
                        i3 = i3;
                        i4 = i14;
                        str5 = str5;
                        qVar = qVar;
                        i6 = i6;
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111114 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111114;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar1115;
                    } else {
                        lVar = lVar3;
                        observableBoolean = observableBoolean3;
                        i4 = i14;
                    }
                } else {
                    lVar = lVar3;
                    i4 = i13;
                    observableBoolean = null;
                }
                z13 = z34;
                str4 = str6;
                bVar = bVar2;
                i2 = i10;
                z10 = z37;
                i5 = i9;
                z6 = z30;
                boolean z41111115 = z29;
                z = z27;
                dVar = dVar2;
                j7 = j16;
                z8 = zM4;
                z9 = z32;
                z5 = z41111115;
                z7 = z33;
                z4 = z28;
                pVar = pVar2;
                z3 = false;
            } else {
                j13 = j2;
            }
            z31 = false;
            j14 = j13 & 61448;
            z32 = z31;
            if (j14 != 0) {
                if (c0Var != null) {
                    observableBoolean4 = c0Var.d2;
                } else {
                    observableBoolean4 = null;
                }
                R(3, observableBoolean4);
                if (observableBoolean4 != null) {
                    z38 = observableBoolean4.b;
                } else {
                    z38 = false;
                }
                if (j14 != 0) {
                    if (z38) {
                        j21 = 134217728;
                    } else {
                        j21 = 67108864;
                    }
                    j13 |= j21;
                }
                boolean z420 = !z38;
                if ((j13 & 61448) != 0) {
                    if (z38) {
                        j20 = 8388608;
                    } else {
                        j20 = 4194304;
                    }
                    j13 |= j20;
                }
                if ((j13 & 53256) != 0) {
                    if (z38) {
                        j19 = 137438953472L;
                    } else {
                        j19 = 68719476736L;
                    }
                    j13 |= j19;
                }
                z33 = z38;
                long j24 = j13;
                z34 = z420;
                j15 = j24;
            } else {
                z33 = false;
                j15 = j13;
                z34 = false;
            }
            j16 = j15;
            if ((j15 & 49168) == 0) {
                i8 = 0;
            } else {
                if (c0Var != null) {
                    observableInt4 = c0Var.x;
                } else {
                    observableInt4 = null;
                }
                R(4, observableInt4);
                if (observableInt4 != null) {
                    i8 = observableInt4.b;
                } else {
                    i8 = 0;
                }
            }
            if ((j16 & 49184) != 0) {
                if (c0Var != null) {
                    observableField3 = c0Var.W1;
                } else {
                    observableField3 = null;
                }
                i9 = i8;
                R(5, observableField3);
                if (observableField3 != null) {
                }
                gVar = gVar3;
                if ((j16 & 53256) != 0) {
                    if (c0Var != null) {
                        z35 = c0Var.w;
                    } else {
                        z35 = false;
                    }
                    if ((j16 & 49152) != 0) {
                        if (z35) {
                            j18 = 2097152;
                        } else {
                            j18 = FileUtils.ONE_MB;
                        }
                        j16 |= j18;
                    }
                    if ((j16 & 53256) != 0) {
                        if (z35) {
                            j17 = 2147483648L;
                        } else {
                            j17 = FileUtils.ONE_GB;
                        }
                        j16 |= j17;
                    }
                    if ((j16 & 49152) != 0) {
                        i10 = 0;
                    } else if (z35) {
                        i10 = 4;
                    } else {
                        i10 = 8;
                    }
                } else {
                    z35 = false;
                    i10 = 0;
                }
                if ((j16 & 49280) != 0) {
                    if (c0Var != null) {
                        observableInt3 = c0Var.j2;
                    } else {
                        observableInt3 = null;
                    }
                    z11 = z35;
                    R(7, observableInt3);
                    if (observableInt3 != null) {
                        i11 = observableInt3.b;
                    }
                    if ((j16 & 49408) != 0) {
                        if (c0Var != null) {
                            observableField2 = c0Var.V1;
                        } else {
                            observableField2 = null;
                        }
                        i3 = i11;
                        R(8, observableField2);
                        if (observableField2 != null) {
                            lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                        } else {
                            lVar2 = null;
                        }
                        if (lVar2 != null) {
                            z36 = lVar2.b;
                        } else {
                            z36 = false;
                        }
                    } else {
                        i3 = i11;
                        z36 = false;
                        lVar2 = null;
                    }
                    if ((j16 & j6) != 0) {
                        lVar3 = lVar2;
                        if (c0Var != null) {
                            observableField = c0Var.o2;
                        } else {
                            observableField = null;
                        }
                        z37 = z36;
                        R(9, observableField);
                        if (observableField != null) {
                        }
                        if ((j16 & j5) != 0) {
                            if (c0Var != null) {
                                observableInt2 = c0Var.f3;
                            } else {
                                observableInt2 = null;
                            }
                            str2 = str7;
                            R(10, observableInt2);
                            if (observableInt2 != null) {
                                i12 = observableInt2.b;
                            }
                            if ((j16 & j4) != 0) {
                                if (c0Var != null) {
                                    observableInt = c0Var.f2;
                                } else {
                                    observableInt = null;
                                }
                                i6 = i12;
                                R(11, observableInt);
                                if (observableInt != null) {
                                    i13 = observableInt.b;
                                }
                                if ((j16 & j3) != 0) {
                                    if (c0Var != null) {
                                        observableBoolean3 = c0Var.m2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    i14 = i13;
                                    R(12, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        in.swiggy.android.dish.dishviewmodels.l lVar1116 = lVar3;
                                        gVar = gVar;
                                        lVar = lVar1116;
                                        p pVar1116 = pVar2;
                                        z3 = observableBoolean3.b;
                                        textStyle = textStyle;
                                        str3 = str3;
                                        fVar = fVar;
                                        function0 = function0;
                                        cVar = cVar;
                                        z2 = z2;
                                        observableBoolean = observableBoolean3;
                                        str = str;
                                        nVar = nVar;
                                        str2 = str2;
                                        z12 = z12;
                                        i3 = i3;
                                        i4 = i14;
                                        str5 = str5;
                                        qVar = qVar;
                                        i6 = i6;
                                        z13 = z34;
                                        str4 = str6;
                                        bVar = bVar2;
                                        i2 = i10;
                                        z10 = z37;
                                        i5 = i9;
                                        z6 = z30;
                                        boolean z41111116 = z29;
                                        z = z27;
                                        dVar = dVar2;
                                        j7 = j16;
                                        z8 = zM4;
                                        z9 = z32;
                                        z5 = z41111116;
                                        z7 = z33;
                                        z4 = z28;
                                        pVar = pVar1116;
                                    } else {
                                        lVar = lVar3;
                                        observableBoolean = observableBoolean3;
                                        i4 = i14;
                                    }
                                } else {
                                    lVar = lVar3;
                                    i4 = i13;
                                    observableBoolean = null;
                                }
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z41111117 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z41111117;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar2;
                                z3 = false;
                            } else {
                                i6 = i12;
                            }
                            i13 = 0;
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar1117 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar1117;
                                    p pVar1117 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z41111118 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z41111118;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar1117;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111119 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111119;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            str2 = str7;
                        }
                        i12 = 0;
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar1118 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar1118;
                                    p pVar1118 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z411111110 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z411111110;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar1118;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z411111111 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z411111111;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar1119 = lVar3;
                                gVar = gVar;
                                lVar = lVar1119;
                                p pVar1119 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411111112 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411111112;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar1119;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111113 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111113;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        lVar3 = lVar2;
                        z37 = z36;
                    }
                    if ((j16 & j5) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str2 = str7;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i12 = observableInt2.b;
                        }
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar11110 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar11110;
                                    p pVar11110 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z411111114 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z411111114;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar11110;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z411111115 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z411111115;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar11111 = lVar3;
                                gVar = gVar;
                                lVar = lVar11111;
                                p pVar11111 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411111116 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411111116;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar11111;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111117 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111117;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        str2 = str7;
                    }
                    i12 = 0;
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar11112 = lVar3;
                                gVar = gVar;
                                lVar = lVar11112;
                                p pVar11112 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411111118 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411111118;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar11112;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111119 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111119;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar11113 = lVar3;
                            gVar = gVar;
                            lVar = lVar11113;
                            p pVar11113 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111110 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111110;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar11113;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z4111111111 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z4111111111;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    z11 = z35;
                }
                i11 = 0;
                if ((j16 & 49408) != 0) {
                    if (c0Var != null) {
                        observableField2 = c0Var.V1;
                    } else {
                        observableField2 = null;
                    }
                    i3 = i11;
                    R(8, observableField2);
                    if (observableField2 != null) {
                        lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z36 = lVar2.b;
                    } else {
                        z36 = false;
                    }
                } else {
                    i3 = i11;
                    z36 = false;
                    lVar2 = null;
                }
                if ((j16 & j6) != 0) {
                    lVar3 = lVar2;
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    z37 = z36;
                    R(9, observableField);
                    if (observableField != null) {
                    }
                    if ((j16 & j5) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str2 = str7;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i12 = observableInt2.b;
                        }
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar11114 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar11114;
                                    p pVar11114 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z4111111112 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z4111111112;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar11114;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111113 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111113;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar11115 = lVar3;
                                gVar = gVar;
                                lVar = lVar11115;
                                p pVar11115 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4111111114 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4111111114;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar11115;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111111115 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111111115;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        str2 = str7;
                    }
                    i12 = 0;
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar11116 = lVar3;
                                gVar = gVar;
                                lVar = lVar11116;
                                p pVar11116 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4111111116 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4111111116;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar11116;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111111117 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111111117;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar11117 = lVar3;
                            gVar = gVar;
                            lVar = lVar11117;
                            p pVar11117 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111118 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111118;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar11117;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z4111111119 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z4111111119;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    lVar3 = lVar2;
                    z37 = z36;
                }
                if ((j16 & j5) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str2 = str7;
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i12 = observableInt2.b;
                    }
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar11118 = lVar3;
                                gVar = gVar;
                                lVar = lVar11118;
                                p pVar11118 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z41111111110 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z41111111110;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar11118;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111111111 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111111111;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar11119 = lVar3;
                            gVar = gVar;
                            lVar = lVar11119;
                            p pVar11119 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111111112 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111111112;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar11119;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41111111113 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41111111113;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    str2 = str7;
                }
                i12 = 0;
                if ((j16 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.f2;
                    } else {
                        observableInt = null;
                    }
                    i6 = i12;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    }
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar111110 = lVar3;
                            gVar = gVar;
                            lVar = lVar111110;
                            p pVar111110 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111111114 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111111114;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar111110;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41111111115 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41111111115;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    i6 = i12;
                }
                i13 = 0;
                if ((j16 & j3) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.m2;
                    } else {
                        observableBoolean3 = null;
                    }
                    i14 = i13;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        in.swiggy.android.dish.dishviewmodels.l lVar111111 = lVar3;
                        gVar = gVar;
                        lVar = lVar111111;
                        p pVar111111 = pVar2;
                        z3 = observableBoolean3.b;
                        textStyle = textStyle;
                        str3 = str3;
                        fVar = fVar;
                        function0 = function0;
                        cVar = cVar;
                        z2 = z2;
                        observableBoolean = observableBoolean3;
                        str = str;
                        nVar = nVar;
                        str2 = str2;
                        z12 = z12;
                        i3 = i3;
                        i4 = i14;
                        str5 = str5;
                        qVar = qVar;
                        i6 = i6;
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111111116 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111111116;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar111111;
                    } else {
                        lVar = lVar3;
                        observableBoolean = observableBoolean3;
                        i4 = i14;
                    }
                } else {
                    lVar = lVar3;
                    i4 = i13;
                    observableBoolean = null;
                }
                z13 = z34;
                str4 = str6;
                bVar = bVar2;
                i2 = i10;
                z10 = z37;
                i5 = i9;
                z6 = z30;
                boolean z41111111117 = z29;
                z = z27;
                dVar = dVar2;
                j7 = j16;
                z8 = zM4;
                z9 = z32;
                z5 = z41111111117;
                z7 = z33;
                z4 = z28;
                pVar = pVar2;
                z3 = false;
            } else {
                i9 = i8;
            }
            gVar = gVar3;
            if ((j16 & 53256) != 0) {
                if (c0Var != null) {
                    z35 = c0Var.w;
                } else {
                    z35 = false;
                }
                if ((j16 & 49152) != 0) {
                    if (z35) {
                        j18 = 2097152;
                    } else {
                        j18 = FileUtils.ONE_MB;
                    }
                    j16 |= j18;
                }
                if ((j16 & 53256) != 0) {
                    if (z35) {
                        j17 = 2147483648L;
                    } else {
                        j17 = FileUtils.ONE_GB;
                    }
                    j16 |= j17;
                }
                if ((j16 & 49152) != 0) {
                    i10 = 0;
                } else if (z35) {
                    i10 = 4;
                } else {
                    i10 = 8;
                }
            } else {
                z35 = false;
                i10 = 0;
            }
            if ((j16 & 49280) != 0) {
                if (c0Var != null) {
                    observableInt3 = c0Var.j2;
                } else {
                    observableInt3 = null;
                }
                z11 = z35;
                R(7, observableInt3);
                if (observableInt3 != null) {
                    i11 = observableInt3.b;
                }
                if ((j16 & 49408) != 0) {
                    if (c0Var != null) {
                        observableField2 = c0Var.V1;
                    } else {
                        observableField2 = null;
                    }
                    i3 = i11;
                    R(8, observableField2);
                    if (observableField2 != null) {
                        lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 != null) {
                        z36 = lVar2.b;
                    } else {
                        z36 = false;
                    }
                } else {
                    i3 = i11;
                    z36 = false;
                    lVar2 = null;
                }
                if ((j16 & j6) != 0) {
                    lVar3 = lVar2;
                    if (c0Var != null) {
                        observableField = c0Var.o2;
                    } else {
                        observableField = null;
                    }
                    z37 = z36;
                    R(9, observableField);
                    if (observableField != null) {
                    }
                    if ((j16 & j5) != 0) {
                        if (c0Var != null) {
                            observableInt2 = c0Var.f3;
                        } else {
                            observableInt2 = null;
                        }
                        str2 = str7;
                        R(10, observableInt2);
                        if (observableInt2 != null) {
                            i12 = observableInt2.b;
                        }
                        if ((j16 & j4) != 0) {
                            if (c0Var != null) {
                                observableInt = c0Var.f2;
                            } else {
                                observableInt = null;
                            }
                            i6 = i12;
                            R(11, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            }
                            if ((j16 & j3) != 0) {
                                if (c0Var != null) {
                                    observableBoolean3 = c0Var.m2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                i14 = i13;
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    in.swiggy.android.dish.dishviewmodels.l lVar111112 = lVar3;
                                    gVar = gVar;
                                    lVar = lVar111112;
                                    p pVar111112 = pVar2;
                                    z3 = observableBoolean3.b;
                                    textStyle = textStyle;
                                    str3 = str3;
                                    fVar = fVar;
                                    function0 = function0;
                                    cVar = cVar;
                                    z2 = z2;
                                    observableBoolean = observableBoolean3;
                                    str = str;
                                    nVar = nVar;
                                    str2 = str2;
                                    z12 = z12;
                                    i3 = i3;
                                    i4 = i14;
                                    str5 = str5;
                                    qVar = qVar;
                                    i6 = i6;
                                    z13 = z34;
                                    str4 = str6;
                                    bVar = bVar2;
                                    i2 = i10;
                                    z10 = z37;
                                    i5 = i9;
                                    z6 = z30;
                                    boolean z41111111118 = z29;
                                    z = z27;
                                    dVar = dVar2;
                                    j7 = j16;
                                    z8 = zM4;
                                    z9 = z32;
                                    z5 = z41111111118;
                                    z7 = z33;
                                    z4 = z28;
                                    pVar = pVar111112;
                                } else {
                                    lVar = lVar3;
                                    observableBoolean = observableBoolean3;
                                    i4 = i14;
                                }
                            } else {
                                lVar = lVar3;
                                i4 = i13;
                                observableBoolean = null;
                            }
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111111119 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111111119;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar2;
                            z3 = false;
                        } else {
                            i6 = i12;
                        }
                        i13 = 0;
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar111113 = lVar3;
                                gVar = gVar;
                                lVar = lVar111113;
                                p pVar111113 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411111111110 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411111111110;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar111113;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111111111 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111111111;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        str2 = str7;
                    }
                    i12 = 0;
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar111114 = lVar3;
                                gVar = gVar;
                                lVar = lVar111114;
                                p pVar111114 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411111111112 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411111111112;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar111114;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111111113 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111111113;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar111115 = lVar3;
                            gVar = gVar;
                            lVar = lVar111115;
                            p pVar111115 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z411111111114 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z411111111114;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar111115;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z411111111115 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z411111111115;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    lVar3 = lVar2;
                    z37 = z36;
                }
                if ((j16 & j5) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str2 = str7;
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i12 = observableInt2.b;
                    }
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar111116 = lVar3;
                                gVar = gVar;
                                lVar = lVar111116;
                                p pVar111116 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z411111111116 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z411111111116;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar111116;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z411111111117 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z411111111117;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar111117 = lVar3;
                            gVar = gVar;
                            lVar = lVar111117;
                            p pVar111117 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z411111111118 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z411111111118;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar111117;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z411111111119 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z411111111119;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    str2 = str7;
                }
                i12 = 0;
                if ((j16 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.f2;
                    } else {
                        observableInt = null;
                    }
                    i6 = i12;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    }
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar111118 = lVar3;
                            gVar = gVar;
                            lVar = lVar111118;
                            p pVar111118 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111111110 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111111110;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar111118;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z4111111111111 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z4111111111111;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    i6 = i12;
                }
                i13 = 0;
                if ((j16 & j3) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.m2;
                    } else {
                        observableBoolean3 = null;
                    }
                    i14 = i13;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        in.swiggy.android.dish.dishviewmodels.l lVar111119 = lVar3;
                        gVar = gVar;
                        lVar = lVar111119;
                        p pVar111119 = pVar2;
                        z3 = observableBoolean3.b;
                        textStyle = textStyle;
                        str3 = str3;
                        fVar = fVar;
                        function0 = function0;
                        cVar = cVar;
                        z2 = z2;
                        observableBoolean = observableBoolean3;
                        str = str;
                        nVar = nVar;
                        str2 = str2;
                        z12 = z12;
                        i3 = i3;
                        i4 = i14;
                        str5 = str5;
                        qVar = qVar;
                        i6 = i6;
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111111111112 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111111111112;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar111119;
                    } else {
                        lVar = lVar3;
                        observableBoolean = observableBoolean3;
                        i4 = i14;
                    }
                } else {
                    lVar = lVar3;
                    i4 = i13;
                    observableBoolean = null;
                }
                z13 = z34;
                str4 = str6;
                bVar = bVar2;
                i2 = i10;
                z10 = z37;
                i5 = i9;
                z6 = z30;
                boolean z4111111111113 = z29;
                z = z27;
                dVar = dVar2;
                j7 = j16;
                z8 = zM4;
                z9 = z32;
                z5 = z4111111111113;
                z7 = z33;
                z4 = z28;
                pVar = pVar2;
                z3 = false;
            } else {
                z11 = z35;
            }
            i11 = 0;
            if ((j16 & 49408) != 0) {
                if (c0Var != null) {
                    observableField2 = c0Var.V1;
                } else {
                    observableField2 = null;
                }
                i3 = i11;
                R(8, observableField2);
                if (observableField2 != null) {
                    lVar2 = (in.swiggy.android.dish.dishviewmodels.l) observableField2.e();
                } else {
                    lVar2 = null;
                }
                if (lVar2 != null) {
                    z36 = lVar2.b;
                } else {
                    z36 = false;
                }
            } else {
                i3 = i11;
                z36 = false;
                lVar2 = null;
            }
            if ((j16 & j6) != 0) {
                lVar3 = lVar2;
                if (c0Var != null) {
                    observableField = c0Var.o2;
                } else {
                    observableField = null;
                }
                z37 = z36;
                R(9, observableField);
                if (observableField != null) {
                }
                if ((j16 & j5) != 0) {
                    if (c0Var != null) {
                        observableInt2 = c0Var.f3;
                    } else {
                        observableInt2 = null;
                    }
                    str2 = str7;
                    R(10, observableInt2);
                    if (observableInt2 != null) {
                        i12 = observableInt2.b;
                    }
                    if ((j16 & j4) != 0) {
                        if (c0Var != null) {
                            observableInt = c0Var.f2;
                        } else {
                            observableInt = null;
                        }
                        i6 = i12;
                        R(11, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        }
                        if ((j16 & j3) != 0) {
                            if (c0Var != null) {
                                observableBoolean3 = c0Var.m2;
                            } else {
                                observableBoolean3 = null;
                            }
                            i14 = i13;
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                in.swiggy.android.dish.dishviewmodels.l lVar1111110 = lVar3;
                                gVar = gVar;
                                lVar = lVar1111110;
                                p pVar1111110 = pVar2;
                                z3 = observableBoolean3.b;
                                textStyle = textStyle;
                                str3 = str3;
                                fVar = fVar;
                                function0 = function0;
                                cVar = cVar;
                                z2 = z2;
                                observableBoolean = observableBoolean3;
                                str = str;
                                nVar = nVar;
                                str2 = str2;
                                z12 = z12;
                                i3 = i3;
                                i4 = i14;
                                str5 = str5;
                                qVar = qVar;
                                i6 = i6;
                                z13 = z34;
                                str4 = str6;
                                bVar = bVar2;
                                i2 = i10;
                                z10 = z37;
                                i5 = i9;
                                z6 = z30;
                                boolean z4111111111114 = z29;
                                z = z27;
                                dVar = dVar2;
                                j7 = j16;
                                z8 = zM4;
                                z9 = z32;
                                z5 = z4111111111114;
                                z7 = z33;
                                z4 = z28;
                                pVar = pVar1111110;
                            } else {
                                lVar = lVar3;
                                observableBoolean = observableBoolean3;
                                i4 = i14;
                            }
                        } else {
                            lVar = lVar3;
                            i4 = i13;
                            observableBoolean = null;
                        }
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z4111111111115 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z4111111111115;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar2;
                        z3 = false;
                    } else {
                        i6 = i12;
                    }
                    i13 = 0;
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar1111111 = lVar3;
                            gVar = gVar;
                            lVar = lVar1111111;
                            p pVar1111111 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111111116 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111111116;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar1111111;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z4111111111117 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z4111111111117;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    str2 = str7;
                }
                i12 = 0;
                if ((j16 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.f2;
                    } else {
                        observableInt = null;
                    }
                    i6 = i12;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    }
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar1111112 = lVar3;
                            gVar = gVar;
                            lVar = lVar1111112;
                            p pVar1111112 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z4111111111118 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z4111111111118;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar1111112;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z4111111111119 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z4111111111119;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    i6 = i12;
                }
                i13 = 0;
                if ((j16 & j3) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.m2;
                    } else {
                        observableBoolean3 = null;
                    }
                    i14 = i13;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        in.swiggy.android.dish.dishviewmodels.l lVar1111113 = lVar3;
                        gVar = gVar;
                        lVar = lVar1111113;
                        p pVar1111113 = pVar2;
                        z3 = observableBoolean3.b;
                        textStyle = textStyle;
                        str3 = str3;
                        fVar = fVar;
                        function0 = function0;
                        cVar = cVar;
                        z2 = z2;
                        observableBoolean = observableBoolean3;
                        str = str;
                        nVar = nVar;
                        str2 = str2;
                        z12 = z12;
                        i3 = i3;
                        i4 = i14;
                        str5 = str5;
                        qVar = qVar;
                        i6 = i6;
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111111111110 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111111111110;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar1111113;
                    } else {
                        lVar = lVar3;
                        observableBoolean = observableBoolean3;
                        i4 = i14;
                    }
                } else {
                    lVar = lVar3;
                    i4 = i13;
                    observableBoolean = null;
                }
                z13 = z34;
                str4 = str6;
                bVar = bVar2;
                i2 = i10;
                z10 = z37;
                i5 = i9;
                z6 = z30;
                boolean z41111111111111 = z29;
                z = z27;
                dVar = dVar2;
                j7 = j16;
                z8 = zM4;
                z9 = z32;
                z5 = z41111111111111;
                z7 = z33;
                z4 = z28;
                pVar = pVar2;
                z3 = false;
            } else {
                lVar3 = lVar2;
                z37 = z36;
            }
            if ((j16 & j5) != 0) {
                if (c0Var != null) {
                    observableInt2 = c0Var.f3;
                } else {
                    observableInt2 = null;
                }
                str2 = str7;
                R(10, observableInt2);
                if (observableInt2 != null) {
                    i12 = observableInt2.b;
                }
                if ((j16 & j4) != 0) {
                    if (c0Var != null) {
                        observableInt = c0Var.f2;
                    } else {
                        observableInt = null;
                    }
                    i6 = i12;
                    R(11, observableInt);
                    if (observableInt != null) {
                        i13 = observableInt.b;
                    }
                    if ((j16 & j3) != 0) {
                        if (c0Var != null) {
                            observableBoolean3 = c0Var.m2;
                        } else {
                            observableBoolean3 = null;
                        }
                        i14 = i13;
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            in.swiggy.android.dish.dishviewmodels.l lVar1111114 = lVar3;
                            gVar = gVar;
                            lVar = lVar1111114;
                            p pVar1111114 = pVar2;
                            z3 = observableBoolean3.b;
                            textStyle = textStyle;
                            str3 = str3;
                            fVar = fVar;
                            function0 = function0;
                            cVar = cVar;
                            z2 = z2;
                            observableBoolean = observableBoolean3;
                            str = str;
                            nVar = nVar;
                            str2 = str2;
                            z12 = z12;
                            i3 = i3;
                            i4 = i14;
                            str5 = str5;
                            qVar = qVar;
                            i6 = i6;
                            z13 = z34;
                            str4 = str6;
                            bVar = bVar2;
                            i2 = i10;
                            z10 = z37;
                            i5 = i9;
                            z6 = z30;
                            boolean z41111111111112 = z29;
                            z = z27;
                            dVar = dVar2;
                            j7 = j16;
                            z8 = zM4;
                            z9 = z32;
                            z5 = z41111111111112;
                            z7 = z33;
                            z4 = z28;
                            pVar = pVar1111114;
                        } else {
                            lVar = lVar3;
                            observableBoolean = observableBoolean3;
                            i4 = i14;
                        }
                    } else {
                        lVar = lVar3;
                        i4 = i13;
                        observableBoolean = null;
                    }
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41111111111113 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41111111111113;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar2;
                    z3 = false;
                } else {
                    i6 = i12;
                }
                i13 = 0;
                if ((j16 & j3) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.m2;
                    } else {
                        observableBoolean3 = null;
                    }
                    i14 = i13;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        in.swiggy.android.dish.dishviewmodels.l lVar1111115 = lVar3;
                        gVar = gVar;
                        lVar = lVar1111115;
                        p pVar1111115 = pVar2;
                        z3 = observableBoolean3.b;
                        textStyle = textStyle;
                        str3 = str3;
                        fVar = fVar;
                        function0 = function0;
                        cVar = cVar;
                        z2 = z2;
                        observableBoolean = observableBoolean3;
                        str = str;
                        nVar = nVar;
                        str2 = str2;
                        z12 = z12;
                        i3 = i3;
                        i4 = i14;
                        str5 = str5;
                        qVar = qVar;
                        i6 = i6;
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111111111114 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111111111114;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar1111115;
                    } else {
                        lVar = lVar3;
                        observableBoolean = observableBoolean3;
                        i4 = i14;
                    }
                } else {
                    lVar = lVar3;
                    i4 = i13;
                    observableBoolean = null;
                }
                z13 = z34;
                str4 = str6;
                bVar = bVar2;
                i2 = i10;
                z10 = z37;
                i5 = i9;
                z6 = z30;
                boolean z41111111111115 = z29;
                z = z27;
                dVar = dVar2;
                j7 = j16;
                z8 = zM4;
                z9 = z32;
                z5 = z41111111111115;
                z7 = z33;
                z4 = z28;
                pVar = pVar2;
                z3 = false;
            } else {
                str2 = str7;
            }
            i12 = 0;
            if ((j16 & j4) != 0) {
                if (c0Var != null) {
                    observableInt = c0Var.f2;
                } else {
                    observableInt = null;
                }
                i6 = i12;
                R(11, observableInt);
                if (observableInt != null) {
                    i13 = observableInt.b;
                }
                if ((j16 & j3) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.m2;
                    } else {
                        observableBoolean3 = null;
                    }
                    i14 = i13;
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        in.swiggy.android.dish.dishviewmodels.l lVar1111116 = lVar3;
                        gVar = gVar;
                        lVar = lVar1111116;
                        p pVar1111116 = pVar2;
                        z3 = observableBoolean3.b;
                        textStyle = textStyle;
                        str3 = str3;
                        fVar = fVar;
                        function0 = function0;
                        cVar = cVar;
                        z2 = z2;
                        observableBoolean = observableBoolean3;
                        str = str;
                        nVar = nVar;
                        str2 = str2;
                        z12 = z12;
                        i3 = i3;
                        i4 = i14;
                        str5 = str5;
                        qVar = qVar;
                        i6 = i6;
                        z13 = z34;
                        str4 = str6;
                        bVar = bVar2;
                        i2 = i10;
                        z10 = z37;
                        i5 = i9;
                        z6 = z30;
                        boolean z41111111111116 = z29;
                        z = z27;
                        dVar = dVar2;
                        j7 = j16;
                        z8 = zM4;
                        z9 = z32;
                        z5 = z41111111111116;
                        z7 = z33;
                        z4 = z28;
                        pVar = pVar1111116;
                    } else {
                        lVar = lVar3;
                        observableBoolean = observableBoolean3;
                        i4 = i14;
                    }
                } else {
                    lVar = lVar3;
                    i4 = i13;
                    observableBoolean = null;
                }
                z13 = z34;
                str4 = str6;
                bVar = bVar2;
                i2 = i10;
                z10 = z37;
                i5 = i9;
                z6 = z30;
                boolean z41111111111117 = z29;
                z = z27;
                dVar = dVar2;
                j7 = j16;
                z8 = zM4;
                z9 = z32;
                z5 = z41111111111117;
                z7 = z33;
                z4 = z28;
                pVar = pVar2;
                z3 = false;
            } else {
                i6 = i12;
            }
            i13 = 0;
            if ((j16 & j3) != 0) {
                if (c0Var != null) {
                    observableBoolean3 = c0Var.m2;
                } else {
                    observableBoolean3 = null;
                }
                i14 = i13;
                R(12, observableBoolean3);
                if (observableBoolean3 != null) {
                    in.swiggy.android.dish.dishviewmodels.l lVar1111117 = lVar3;
                    gVar = gVar;
                    lVar = lVar1111117;
                    p pVar1111117 = pVar2;
                    z3 = observableBoolean3.b;
                    textStyle = textStyle;
                    str3 = str3;
                    fVar = fVar;
                    function0 = function0;
                    cVar = cVar;
                    z2 = z2;
                    observableBoolean = observableBoolean3;
                    str = str;
                    nVar = nVar;
                    str2 = str2;
                    z12 = z12;
                    i3 = i3;
                    i4 = i14;
                    str5 = str5;
                    qVar = qVar;
                    i6 = i6;
                    z13 = z34;
                    str4 = str6;
                    bVar = bVar2;
                    i2 = i10;
                    z10 = z37;
                    i5 = i9;
                    z6 = z30;
                    boolean z41111111111118 = z29;
                    z = z27;
                    dVar = dVar2;
                    j7 = j16;
                    z8 = zM4;
                    z9 = z32;
                    z5 = z41111111111118;
                    z7 = z33;
                    z4 = z28;
                    pVar = pVar1111117;
                } else {
                    lVar = lVar3;
                    observableBoolean = observableBoolean3;
                    i4 = i14;
                }
            } else {
                lVar = lVar3;
                i4 = i13;
                observableBoolean = null;
            }
            z13 = z34;
            str4 = str6;
            bVar = bVar2;
            i2 = i10;
            z10 = z37;
            i5 = i9;
            z6 = z30;
            boolean z41111111111119 = z29;
            z = z27;
            dVar = dVar2;
            j7 = j16;
            z8 = zM4;
            z9 = z32;
            z5 = z41111111111119;
            z7 = z33;
            z4 = z28;
            pVar = pVar2;
            z3 = false;
        } else {
            j3 = 53248;
            j4 = 51200;
            j5 = 50176;
            j6 = 49664;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            i4 = 0;
            z11 = false;
            i5 = 0;
            z12 = false;
            z13 = false;
            j7 = j2;
            textStyle = null;
            str = null;
            nVar = null;
            qVar = null;
            dVar = null;
            pVar = null;
            function0 = null;
            cVar = null;
            fVar = null;
            bVar = null;
            observableBoolean = null;
            str2 = null;
            str3 = null;
            str4 = null;
            lVar = null;
            gVar = null;
            str5 = null;
            i6 = 0;
        }
        long j25 = j7 & 49152;
        if (j25 != 0) {
            boolean z50 = z5 ? z6 : false;
            if (!z6) {
                z8 = false;
            }
            if (j25 != 0) {
                j7 |= z50 ? 131072L : 65536L;
            }
            ConstraintLayout constraintLayout = this.M;
            if (z50) {
                resources = constraintLayout.getResources();
                i7 = in.swiggy.android.dls.h.spacing_xx_small;
            } else {
                resources = constraintLayout.getResources();
                i7 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
            }
            dimension = resources.getDimension(i7);
            z14 = z8;
        } else {
            function0 = function0;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z14 = false;
        }
        long j26 = j7 & 53256;
        if (j26 != 0) {
            z15 = z11 ? z7 : false;
            if (!z13) {
                z11 = false;
            }
            if (j26 != 0) {
                j7 |= z15 ? 549755813888L : 274877906944L;
            }
            if ((j7 & 53256) != 0) {
                j7 |= z11 ? 34359738368L : 17179869184L;
            }
        } else {
            z15 = false;
            z11 = false;
        }
        float f2 = dimension;
        if ((j7 & 142606336) != 0) {
            ObservableBoolean observableBoolean6 = c0Var != null ? c0Var.W2 : null;
            z16 = z14;
            R(13, observableBoolean6);
            if (observableBoolean6 != null) {
                z17 = observableBoolean6.b;
            }
            j8 = j7 & 61448;
            if (j8 != 0) {
                if (z13) {
                    z18 = z17;
                } else {
                    z18 = false;
                }
                if (!z7) {
                    z17 = false;
                }
                if (j8 != 0) {
                    if (z18) {
                        j12 = 536870912;
                    } else {
                        j12 = 268435456;
                    }
                    j7 |= j12;
                }
                if ((j7 & 61448) != 0) {
                    if (z17) {
                        j11 = 8589934592L;
                    } else {
                        j11 = 4294967296L;
                    }
                    j7 |= j11;
                }
            } else {
                z17 = false;
                z18 = false;
            }
            if ((j7 & 593242357760L) != 0) {
                if (c0Var != null) {
                    observableBoolean2 = c0Var.m2;
                } else {
                    observableBoolean2 = observableBoolean;
                }
                R(12, observableBoolean2);
                if (observableBoolean2 != null) {
                    z20 = observableBoolean2.b;
                } else {
                    z20 = z3;
                }
                z19 = !z20;
            } else {
                z19 = false;
                z20 = z3;
            }
            j9 = j7 & 61448;
            if (j9 != 0) {
                if (z18) {
                    z26 = z19;
                } else {
                    z26 = false;
                }
                if (z17) {
                    z21 = z19;
                } else {
                    z21 = false;
                }
                z22 = z26;
            } else {
                z21 = false;
                z22 = false;
            }
            j10 = j7 & 53256;
            if (j10 != 0) {
                if (z11) {
                    z25 = z19;
                } else {
                    z25 = false;
                }
                z24 = z25;
                z23 = z15 ? z19 : false;
            } else {
                z23 = false;
                z24 = false;
            }
            if ((j7 & 49280) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.S(this.w, i3);
            }
            if ((j7 & 49152) != 0) {
                this.x.setDataModel(fVar);
                com.facebook.appevents.c.z0(this.x, z2);
                com.facebook.appevents.c.o0(this.y, pVar);
                com.facebook.appevents.c.z0(this.z.f10142e, z);
                this.z.Z(bVar);
                com.bumptech.glide.d.y0(this.A, str);
                kotlin.jvm.internal.m.d(this.A, i2);
                this.A.setTextStyle(textStyle);
                in.swiggy.android.feature.home.bookinghud.f.W(this.C, str);
                this.C.setTextStyle(textStyle);
                this.C.setExpandMoreClickListener(dVar);
                this.C.setMoreStatusListener(cVar);
                in.swiggy.android.feature.home.bookinghud.f.W(this.F, str);
                this.F.setTextStyle(textStyle);
                this.F.setExpandMoreClickListener(dVar);
                this.F.setMoreStatusListener(cVar);
                this.G.c0(nVar);
                com.facebook.appevents.c.o0(this.H, function0);
                com.google.android.play.core.splitinstall.l.P(this.H, str3, str4, Boolean.valueOf(z4), Boolean.TRUE, BucketKey$BucketKeyValue.AGGRESSIVE);
                com.facebook.appevents.c.z0(this.M, z16);
                in.swiggy.android.network.interceptors.v.F(this.M, f2);
                this.J.Z(qVar);
                this.K.setLabel(str5);
                com.facebook.appevents.c.z0(this.K, z12);
                if (androidx.databinding.z.p >= 4) {
                    this.C.setContentDescription(str);
                    this.F.setContentDescription(str);
                }
            }
            if ((j7 & 49168) != 0) {
                this.x.o(i5);
            }
            if ((j7 & j3) != 0) {
                com.facebook.appevents.c.z0(this.y, z20);
            }
            if (j9 != 0) {
                if (!this.B.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z22);
                }
                if (!this.E.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z21);
                }
            }
            if ((j7 & 49184) != 0) {
                if (this.B.m()) {
                    gVar2 = gVar;
                    ((androidx.databinding.z) this.B.b).N(225, gVar2);
                } else {
                    gVar2 = gVar;
                }
                if (this.E.m()) {
                    ((androidx.databinding.z) this.E.b).N(225, gVar2);
                }
            }
            if ((j7 & 32768) != 0) {
                com.facebook.appevents.c.Q(this.C, true);
                this.C.setIsNewUI(true);
                com.facebook.appevents.c.Q(this.F, true);
                this.F.setIsNewUI(true);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.C, z24);
                com.facebook.appevents.c.z0(this.F, z23);
            }
            if ((j7 & j4) != 0) {
                int i15 = i4;
                this.C.setExpansionMode(i15);
                this.F.setExpansionMode(i15);
            }
            if ((j7 & 49408) != 0) {
                if (!this.D.m()) {
                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z10);
                }
                if (this.D.m()) {
                    ((androidx.databinding.z) this.D.b).N(225, lVar);
                }
            }
            if ((j7 & 49156) != 0) {
                com.facebook.appevents.c.z0(this.H, z9);
            }
            if ((j7 & j6) != 0) {
                com.bumptech.glide.d.y0(this.I, str2);
            }
            if ((j7 & j5) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.M, i6);
            }
            this.G.h();
            this.J.h();
            this.z.h();
            zVar = (androidx.databinding.z) this.B.b;
            if (zVar != null) {
                zVar.h();
            }
            zVar2 = (androidx.databinding.z) this.D.b;
            if (zVar2 != null) {
                zVar2.h();
            }
            zVar3 = (androidx.databinding.z) this.E.b;
            if (zVar3 != null) {
                zVar3.h();
            }
        }
        z16 = z14;
        z17 = false;
        j8 = j7 & 61448;
        if (j8 != 0) {
            if (z13) {
                z18 = z17;
            } else {
                z18 = false;
            }
            if (!z7) {
                z17 = false;
            }
            if (j8 != 0) {
                if (z18) {
                    j12 = 536870912;
                } else {
                    j12 = 268435456;
                }
                j7 |= j12;
            }
            if ((j7 & 61448) != 0) {
                if (z17) {
                    j11 = 8589934592L;
                } else {
                    j11 = 4294967296L;
                }
                j7 |= j11;
            }
        } else {
            z17 = false;
            z18 = false;
        }
        if ((j7 & 593242357760L) != 0) {
            if (c0Var != null) {
                observableBoolean2 = c0Var.m2;
            } else {
                observableBoolean2 = observableBoolean;
            }
            R(12, observableBoolean2);
            if (observableBoolean2 != null) {
                z20 = observableBoolean2.b;
            } else {
                z20 = z3;
            }
            z19 = !z20;
        } else {
            z19 = false;
            z20 = z3;
        }
        j9 = j7 & 61448;
        if (j9 != 0) {
            if (z18) {
                z26 = z19;
            } else {
                z26 = false;
            }
            if (z17) {
                z21 = z19;
            } else {
                z21 = false;
            }
            z22 = z26;
        } else {
            z21 = false;
            z22 = false;
        }
        j10 = j7 & 53256;
        if (j10 != 0) {
            if (z11) {
                z25 = z19;
            } else {
                z25 = false;
            }
            z24 = z25;
            z23 = z15 ? z19 : false;
        } else {
            z23 = false;
            z24 = false;
        }
        if ((j7 & 49280) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.S(this.w, i3);
        }
        if ((j7 & 49152) != 0) {
            this.x.setDataModel(fVar);
            com.facebook.appevents.c.z0(this.x, z2);
            com.facebook.appevents.c.o0(this.y, pVar);
            com.facebook.appevents.c.z0(this.z.f10142e, z);
            this.z.Z(bVar);
            com.bumptech.glide.d.y0(this.A, str);
            kotlin.jvm.internal.m.d(this.A, i2);
            this.A.setTextStyle(textStyle);
            in.swiggy.android.feature.home.bookinghud.f.W(this.C, str);
            this.C.setTextStyle(textStyle);
            this.C.setExpandMoreClickListener(dVar);
            this.C.setMoreStatusListener(cVar);
            in.swiggy.android.feature.home.bookinghud.f.W(this.F, str);
            this.F.setTextStyle(textStyle);
            this.F.setExpandMoreClickListener(dVar);
            this.F.setMoreStatusListener(cVar);
            this.G.c0(nVar);
            com.facebook.appevents.c.o0(this.H, function0);
            com.google.android.play.core.splitinstall.l.P(this.H, str3, str4, Boolean.valueOf(z4), Boolean.TRUE, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.facebook.appevents.c.z0(this.M, z16);
            in.swiggy.android.network.interceptors.v.F(this.M, f2);
            this.J.Z(qVar);
            this.K.setLabel(str5);
            com.facebook.appevents.c.z0(this.K, z12);
            if (androidx.databinding.z.p >= 4) {
                this.C.setContentDescription(str);
                this.F.setContentDescription(str);
            }
        }
        if ((j7 & 49168) != 0) {
            this.x.o(i5);
        }
        if ((j7 & j3) != 0) {
            com.facebook.appevents.c.z0(this.y, z20);
        }
        if (j9 != 0) {
            if (!this.B.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.B.f6552a, z22);
            }
            if (!this.E.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z21);
            }
        }
        if ((j7 & 49184) != 0) {
            if (this.B.m()) {
                gVar2 = gVar;
                ((androidx.databinding.z) this.B.b).N(225, gVar2);
            } else {
                gVar2 = gVar;
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(225, gVar2);
            }
        }
        if ((j7 & 32768) != 0) {
            com.facebook.appevents.c.Q(this.C, true);
            this.C.setIsNewUI(true);
            com.facebook.appevents.c.Q(this.F, true);
            this.F.setIsNewUI(true);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.C, z24);
            com.facebook.appevents.c.z0(this.F, z23);
        }
        if ((j7 & j4) != 0) {
            int i16 = i4;
            this.C.setExpansionMode(i16);
            this.F.setExpansionMode(i16);
        }
        if ((j7 & 49408) != 0) {
            if (!this.D.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z10);
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(225, lVar);
            }
        }
        if ((j7 & 49156) != 0) {
            com.facebook.appevents.c.z0(this.H, z9);
        }
        if ((j7 & j6) != 0) {
            com.bumptech.glide.d.y0(this.I, str2);
        }
        if ((j7 & j5) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.M, i6);
        }
        this.G.h();
        this.J.h();
        this.z.h();
        zVar = (androidx.databinding.z) this.B.b;
        if (zVar != null) {
            zVar.h();
        }
        zVar2 = (androidx.databinding.z) this.D.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        zVar3 = (androidx.databinding.z) this.E.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.G.p() || this.J.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 32768L;
        }
        this.G.t();
        this.J.t();
        this.z.t();
        C();
    }
}
