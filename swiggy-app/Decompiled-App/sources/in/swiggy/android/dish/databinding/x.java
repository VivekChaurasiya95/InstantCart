package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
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
import in.swiggy.android.customisationsheets.sheets.ui.DlsCustomEllipsisTextView;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends androidx.databinding.z {
    public static final androidx.work.impl.model.z S;
    public static final SparseIntArray T;
    public final DlsCustomEllipsisTextView A;
    public final LinearLayout B;
    public final w C;
    public final View D;
    public final androidx.compose.runtime.internal.b E;
    public final ShapeableImageView F;
    public final DlsStrikethroughTextView G;
    public final DlsTextView H;
    public final DlsTextView I;
    public final DlsTextView J;
    public final ConstraintLayout K;
    public final DlsTextView L;
    public final AppCompatImageView M;
    public final AppCompatImageView N;
    public in.swiggy.android.dish.dishviewmodels.c0 O;
    public final UnavailableItemButton P;
    public p Q;
    public long R;
    public final AddItemButton w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(23);
        S = zVar;
        zVar.Q(0, new String[]{"layout_dish_rating_layout"}, new int[]{17}, new int[]{in.swiggy.android.dish.h.layout_dish_rating_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.guiltFree_tag, 12);
        sparseIntArray.put(in.swiggy.android.dish.g.item_price_layout, 18);
        sparseIntArray.put(in.swiggy.android.dish.g.add_layout, 19);
        sparseIntArray.put(in.swiggy.android.dish.g.tags_layout, 20);
        sparseIntArray.put(in.swiggy.android.dish.g.item_chevron_icon, 21);
        sparseIntArray.put(in.swiggy.android.dish.g.dummy, 22);
    }

    public x(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 23, S, T);
        AddItemButton addItemButton = (AddItemButton) objArrX[10];
        DlsTextView dlsTextView = (DlsTextView) objArrX[16];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView = (DlsCustomEllipsisTextView) objArrX[15];
        LinearLayout linearLayout = (LinearLayout) objArrX[13];
        w wVar = (w) objArrX[17];
        View view2 = (View) objArrX[22];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[12]);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[1];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[14];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[9];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[8];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[2];
        super(9, view, gVar);
        this.w = addItemButton;
        this.x = dlsTextView;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = dlsCustomEllipsisTextView;
        this.B = linearLayout;
        this.C = wVar;
        this.D = view2;
        this.E = bVar;
        this.F = shapeableImageView;
        this.G = dlsStrikethroughTextView;
        this.H = dlsTextView2;
        this.I = dlsTextView3;
        this.J = dlsTextView4;
        this.K = constraintLayout;
        this.L = dlsTextView5;
        this.M = appCompatImageView3;
        this.N = appCompatImageView4;
        this.R = -1L;
        addItemButton.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        dlsCustomEllipsisTextView.setTag(null);
        linearLayout.setTag(null);
        if (wVar != null) {
            wVar.f10148k = this;
        }
        bVar.f6555e = this;
        shapeableImageView.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        constraintLayout.setTag(null);
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) objArrX[11];
        this.P = unavailableItemButton;
        unavailableItemButton.setTag(null);
        dlsTextView5.setTag(null);
        appCompatImageView3.setTag(null);
        appCompatImageView4.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.O = (in.swiggy.android.dish.dishviewmodels.c0) obj;
        synchronized (this) {
            this.R |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0229  */
    /* JADX WARN: Code duplicated, block: B:101:0x022c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0238  */
    /* JADX WARN: Code duplicated, block: B:107:0x023d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0243  */
    /* JADX WARN: Code duplicated, block: B:112:0x024a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0252  */
    /* JADX WARN: Code duplicated, block: B:116:0x0259  */
    /* JADX WARN: Code duplicated, block: B:119:0x0261 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0279  */
    /* JADX WARN: Code duplicated, block: B:122:0x0283  */
    /* JADX WARN: Code duplicated, block: B:125:0x0296  */
    /* JADX WARN: Code duplicated, block: B:127:0x029a  */
    /* JADX WARN: Code duplicated, block: B:129:0x029f  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:133:0x02af  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:148:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0202  */
    /* JADX WARN: Code duplicated, block: B:89:0x0209  */
    /* JADX WARN: Code duplicated, block: B:90:0x020c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0219  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0221  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        p pVar;
        in.swiggy.android.menucommons.viewmodel.b bVar;
        com.google.android.exoplayer2.text.pgs.c cVar;
        Drawable drawable;
        in.swiggy.android.dls.addbutton.f fVar;
        Function0 function0;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Drawable drawable2;
        String str6;
        Spanned spanned;
        String str7;
        String str8;
        String str9;
        Object obj;
        String str10;
        String str11;
        String str12;
        long j8;
        boolean z16;
        int i3;
        String str13;
        float dimension;
        boolean z17;
        int i4;
        String str14;
        Resources resources;
        int i5;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        int i6;
        boolean z24;
        boolean z25;
        boolean z26;
        String str15;
        String str16;
        String str17;
        String str18;
        com.google.android.exoplayer2.text.pgs.c cVar2;
        String str19;
        p pVar2;
        String str20;
        String str21;
        String str22;
        Spanned spanned2;
        String str23;
        in.swiggy.android.menucommons.viewmodel.b bVar2;
        boolean z27;
        Function0 function1;
        int i7;
        int i8;
        boolean z28;
        String str24;
        long j9;
        String str25;
        boolean z29;
        boolean z30;
        long j10;
        long j11;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        Drawable drawable3;
        String str26;
        Drawable drawable4;
        Drawable drawable5;
        boolean z35;
        boolean z36;
        in.swiggy.android.dish.dishviewmodels.l lVar;
        Object obj2;
        boolean z37;
        String str27;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        in.swiggy.android.dish.dishviewmodels.n nVarG4;
        ObservableField observableField4;
        String str28;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        boolean z38;
        boolean zL4;
        boolean zD4;
        boolean zBooleanValue;
        boolean zO4;
        in.swiggy.android.menucommons.viewmodel.b bVar3;
        String str29;
        String str30;
        String str31;
        in.swiggy.android.dls.addbutton.f fVar2;
        com.google.android.exoplayer2.text.pgs.c cVar3;
        in.swiggy.android.dish.dishviewmodels.q qVarH4;
        p pVar3;
        Function0 function0K4;
        String str32;
        String str33;
        String str34;
        boolean z39;
        synchronized (this) {
            j2 = this.R;
            this.R = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.O;
        boolean z40 = false;
        String str35 = null;
        if ((2046 & j2) != 0) {
            long j12 = j2 & 1536;
            j3 = 1792;
            if (j12 != 0) {
                if (c0Var != null) {
                    fVar2 = (in.swiggy.android.dls.addbutton.f) c0Var.l3.getF87262a();
                    function0K4 = c0Var.k4();
                    j4 = 1600;
                    z38 = c0Var.C;
                    zL4 = c0Var.l4();
                    j5 = 1568;
                    cVar3 = c0Var.j3;
                    qVarH4 = c0Var.h4();
                    j6 = 1538;
                    pVar3 = this.Q;
                    if (pVar3 == null) {
                        pVar3 = new p(2);
                        this.Q = pVar3;
                    }
                    pVar3.b = c0Var;
                    zD4 = c0Var.d4();
                    in.swiggy.android.menucommons.viewmodel.b bVarI4 = c0Var.i4();
                    j7 = 1552;
                    zBooleanValue = ((Boolean) c0Var.L2.getF87262a()).booleanValue();
                    z18 = true;
                    str30 = c0Var.v;
                    str29 = (String) c0Var.X2.getF87262a();
                    str31 = c0Var.s;
                    zO4 = c0Var.o4();
                    int iIntValue = ((Number) c0Var.Q2.getF87262a()).intValue();
                    str20 = (String) c0Var.E.getF87262a();
                    i6 = iIntValue;
                    bVar3 = bVarI4;
                } else {
                    z18 = true;
                    j4 = 1600;
                    j5 = 1568;
                    j6 = 1538;
                    j7 = 1552;
                    z38 = false;
                    zL4 = false;
                    zD4 = false;
                    zBooleanValue = false;
                    i6 = 0;
                    zO4 = false;
                    bVar3 = null;
                    str20 = null;
                    str29 = null;
                    str30 = null;
                    str31 = null;
                    fVar2 = null;
                    cVar3 = null;
                    qVarH4 = null;
                    pVar3 = null;
                    function0K4 = null;
                }
                if (j12 != 0) {
                    j2 |= z38 ? 4096L : 2048L;
                }
                if (qVarH4 != null) {
                    String str36 = qVarH4.p;
                    str21 = qVarH4.f43660k;
                    str22 = qVarH4.u;
                    spanned2 = qVarH4.f43657h;
                    str33 = qVarH4.f43656g;
                    str32 = qVarH4.q;
                    str34 = str36;
                } else {
                    str32 = null;
                    str33 = null;
                    str34 = null;
                    str21 = null;
                    str22 = null;
                    spanned2 = null;
                }
                str23 = str29;
                boolean z41 = bVar3 != null ? bVar3.f56161d : false;
                boolean zIsEmpty = str23 != null ? str23.isEmpty() : false;
                int length = str21 != null ? str21.length() : 0;
                bVar2 = bVar3;
                if (str32 != null) {
                    int length2 = str32.length();
                    z26 = z41;
                    int iCharCount = 0;
                    while (true) {
                        if (iCharCount >= length2) {
                            z39 = z18;
                            break;
                        } else {
                            int iCodePointAt = str32.codePointAt(iCharCount);
                            if (Character.isWhitespace(iCodePointAt)) {
                                iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                            }
                        }
                    }
                    boolean z42 = !zIsEmpty;
                    if (length > 0) {
                        z25 = z18;
                    } else {
                        z25 = false;
                    }
                    z19 = !z39;
                    String str37 = str30;
                    str15 = str32;
                    j2 = j2;
                    function1 = function0K4;
                    z27 = zO4;
                    z23 = zD4;
                    z24 = zBooleanValue;
                    str19 = str34;
                    pVar2 = pVar3;
                    z22 = zL4;
                    cVar2 = cVar3;
                    fVar = fVar2;
                    z21 = z38;
                    str17 = str33;
                    str18 = str31;
                    z20 = z42;
                    str16 = str37;
                } else {
                    z26 = z41;
                }
                z39 = false;
                boolean z43 = !zIsEmpty;
                if (length > 0) {
                    z25 = z18;
                } else {
                    z25 = false;
                }
                z19 = !z39;
                String str38 = str30;
                str15 = str32;
                j2 = j2;
                function1 = function0K4;
                z27 = zO4;
                z23 = zD4;
                z24 = zBooleanValue;
                str19 = str34;
                pVar2 = pVar3;
                z22 = zL4;
                cVar2 = cVar3;
                fVar = fVar2;
                z21 = z38;
                str17 = str33;
                str18 = str31;
                z20 = z43;
                str16 = str38;
            } else {
                z18 = true;
                j4 = 1600;
                j5 = 1568;
                j6 = 1538;
                j7 = 1552;
                z19 = false;
                z20 = false;
                z21 = false;
                z22 = false;
                z23 = false;
                i6 = 0;
                z24 = false;
                z25 = false;
                z26 = false;
                str15 = null;
                str16 = null;
                str17 = null;
                str18 = null;
                fVar = null;
                cVar2 = null;
                str19 = null;
                pVar2 = null;
                str20 = null;
                str21 = null;
                str22 = null;
                spanned2 = null;
                str23 = null;
                bVar2 = null;
                z27 = false;
                function1 = null;
            }
            long j13 = j2;
            if ((j2 & 1540) == 0) {
                i7 = 0;
            } else {
                ObservableInt observableInt = c0Var != null ? c0Var.x : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i7 = observableInt.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j13 & 1544) != 0) {
                ObservableField observableField5 = c0Var != null ? c0Var.W1 : null;
                i8 = i7;
                R(3, observableField5);
                in.swiggy.android.dish.dishviewmodels.g gVar = observableField5 != null ? (in.swiggy.android.dish.dishviewmodels.g) observableField5.e() : null;
                if (gVar != null) {
                    str24 = gVar.f43560a;
                    z28 = gVar.b;
                }
                j9 = j13 & 1664;
                boolean z44 = z28;
                if (j9 != 0) {
                    if (c0Var != null) {
                        z30 = c0Var.w;
                        observableBoolean2 = c0Var.m2;
                    } else {
                        z30 = false;
                        observableBoolean2 = null;
                    }
                    str25 = str24;
                    R(7, observableBoolean2);
                    if (j9 != 0) {
                        if (z30) {
                            j13 |= 16384;
                        } else {
                            j13 |= 8192;
                        }
                    }
                    if (observableBoolean2 != null) {
                        z29 = observableBoolean2.b;
                    } else {
                        z29 = false;
                    }
                } else {
                    str25 = str24;
                    z29 = false;
                    z30 = false;
                }
                j10 = j13;
                if ((j10 & j7) != 0) {
                    j11 = j10;
                    if (c0Var != null) {
                        observableBoolean = c0Var.t2;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z31 = observableBoolean.b;
                    }
                    if ((j11 & j6) != 0) {
                        if (c0Var != null) {
                            nVarG4 = c0Var.g4();
                        } else {
                            nVarG4 = null;
                        }
                        z14 = z31;
                        if (nVarG4 != null) {
                            observableField4 = nVarG4.f43629f;
                        } else {
                            observableField4 = null;
                        }
                        z32 = z19;
                        R(z18 ? 1 : 0, observableField4);
                        if (observableField4 != null) {
                            str28 = (String) observableField4.e();
                        } else {
                            str28 = null;
                        }
                        if ((j11 & 1536) != 0 || nVarG4 == null) {
                            str26 = str28;
                            z33 = false;
                            z34 = false;
                            drawable3 = null;
                            drawable4 = null;
                        } else {
                            Drawable drawable6 = nVarG4.f43630g;
                            str26 = str28;
                            Drawable drawable7 = nVarG4.f43632i;
                            boolean z45 = nVarG4.f43633j;
                            boolean z46 = nVarG4.f43634k;
                            z33 = z45;
                            drawable3 = drawable7;
                            drawable4 = drawable6;
                            z34 = z46;
                        }
                    } else {
                        z14 = z31;
                        z32 = z19;
                        z33 = false;
                        z34 = false;
                        drawable3 = null;
                        str26 = null;
                        drawable4 = null;
                    }
                    if ((j11 & j5) != 0) {
                        drawable5 = drawable3;
                        if (c0Var != null) {
                            observableField3 = c0Var.V1;
                        } else {
                            observableField3 = null;
                        }
                        z35 = z33;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            lVar = (in.swiggy.android.dish.dishviewmodels.l) observableField3.e();
                        } else {
                            lVar = null;
                        }
                        if (lVar != null) {
                            z36 = lVar.b;
                        } else {
                            z36 = false;
                        }
                    } else {
                        drawable5 = drawable3;
                        z35 = z33;
                        z36 = false;
                        lVar = null;
                    }
                    if ((j11 & j4) != 0) {
                        obj2 = lVar;
                        if (c0Var != null) {
                            observableField2 = c0Var.o2;
                        } else {
                            observableField2 = null;
                        }
                        z37 = z36;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str27 = (String) observableField2.e();
                        }
                        if ((j11 & 1792) != 0) {
                            if (c0Var != null) {
                                observableField = c0Var.u;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str35 = (String) observableField.e();
                            }
                        }
                        str10 = str27;
                        str8 = str15;
                        cVar = cVar2;
                        pVar = pVar2;
                        str11 = str35;
                        function0 = function1;
                        z15 = z27;
                        str2 = str21;
                        str13 = str22;
                        str4 = str23;
                        bVar = bVar2;
                        z10 = z30;
                        str9 = str25;
                        str12 = str26;
                        drawable2 = drawable4;
                        z2 = z35;
                        obj = obj2;
                        str7 = str17;
                        z16 = z21;
                        i3 = i8;
                        z9 = z24;
                        z13 = z29;
                        z6 = z26;
                        j8 = j11;
                        z11 = z32;
                        z4 = z34;
                        str6 = str18;
                        z12 = z22;
                        i2 = i6;
                        z = z25;
                        z8 = z44;
                        z5 = z20;
                        spanned = spanned2;
                        drawable = drawable5;
                        str5 = str20;
                        str3 = str19;
                        str = str16;
                        z3 = z23;
                        z7 = z37;
                    } else {
                        obj2 = lVar;
                        z37 = z36;
                    }
                    str27 = null;
                    if ((j11 & 1792) != 0) {
                        if (c0Var != null) {
                            observableField = c0Var.u;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str35 = (String) observableField.e();
                        }
                    }
                    str10 = str27;
                    str8 = str15;
                    cVar = cVar2;
                    pVar = pVar2;
                    str11 = str35;
                    function0 = function1;
                    z15 = z27;
                    str2 = str21;
                    str13 = str22;
                    str4 = str23;
                    bVar = bVar2;
                    z10 = z30;
                    str9 = str25;
                    str12 = str26;
                    drawable2 = drawable4;
                    z2 = z35;
                    obj = obj2;
                    str7 = str17;
                    z16 = z21;
                    i3 = i8;
                    z9 = z24;
                    z13 = z29;
                    z6 = z26;
                    j8 = j11;
                    z11 = z32;
                    z4 = z34;
                    str6 = str18;
                    z12 = z22;
                    i2 = i6;
                    z = z25;
                    z8 = z44;
                    z5 = z20;
                    spanned = spanned2;
                    drawable = drawable5;
                    str5 = str20;
                    str3 = str19;
                    str = str16;
                    z3 = z23;
                    z7 = z37;
                } else {
                    j11 = j10;
                }
                z31 = false;
                if ((j11 & j6) != 0) {
                    if (c0Var != null) {
                        nVarG4 = c0Var.g4();
                    } else {
                        nVarG4 = null;
                    }
                    z14 = z31;
                    if (nVarG4 != null) {
                        observableField4 = nVarG4.f43629f;
                    } else {
                        observableField4 = null;
                    }
                    z32 = z19;
                    R(z18 ? 1 : 0, observableField4);
                    if (observableField4 != null) {
                        str28 = (String) observableField4.e();
                    } else {
                        str28 = null;
                    }
                    if ((j11 & 1536) != 0) {
                        str26 = str28;
                        z33 = false;
                        z34 = false;
                        drawable3 = null;
                        drawable4 = null;
                    } else {
                        str26 = str28;
                        z33 = false;
                        z34 = false;
                        drawable3 = null;
                        drawable4 = null;
                    }
                } else {
                    z14 = z31;
                    z32 = z19;
                    z33 = false;
                    z34 = false;
                    drawable3 = null;
                    str26 = null;
                    drawable4 = null;
                }
                if ((j11 & j5) != 0) {
                    drawable5 = drawable3;
                    if (c0Var != null) {
                        observableField3 = c0Var.V1;
                    } else {
                        observableField3 = null;
                    }
                    z35 = z33;
                    R(5, observableField3);
                    if (observableField3 != null) {
                        lVar = (in.swiggy.android.dish.dishviewmodels.l) observableField3.e();
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        z36 = lVar.b;
                    } else {
                        z36 = false;
                    }
                } else {
                    drawable5 = drawable3;
                    z35 = z33;
                    z36 = false;
                    lVar = null;
                }
                if ((j11 & j4) != 0) {
                    obj2 = lVar;
                    if (c0Var != null) {
                        observableField2 = c0Var.o2;
                    } else {
                        observableField2 = null;
                    }
                    z37 = z36;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str27 = (String) observableField2.e();
                    }
                    if ((j11 & 1792) != 0) {
                        if (c0Var != null) {
                            observableField = c0Var.u;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str35 = (String) observableField.e();
                        }
                    }
                    str10 = str27;
                    str8 = str15;
                    cVar = cVar2;
                    pVar = pVar2;
                    str11 = str35;
                    function0 = function1;
                    z15 = z27;
                    str2 = str21;
                    str13 = str22;
                    str4 = str23;
                    bVar = bVar2;
                    z10 = z30;
                    str9 = str25;
                    str12 = str26;
                    drawable2 = drawable4;
                    z2 = z35;
                    obj = obj2;
                    str7 = str17;
                    z16 = z21;
                    i3 = i8;
                    z9 = z24;
                    z13 = z29;
                    z6 = z26;
                    j8 = j11;
                    z11 = z32;
                    z4 = z34;
                    str6 = str18;
                    z12 = z22;
                    i2 = i6;
                    z = z25;
                    z8 = z44;
                    z5 = z20;
                    spanned = spanned2;
                    drawable = drawable5;
                    str5 = str20;
                    str3 = str19;
                    str = str16;
                    z3 = z23;
                    z7 = z37;
                } else {
                    obj2 = lVar;
                    z37 = z36;
                }
                str27 = null;
                if ((j11 & 1792) != 0) {
                    if (c0Var != null) {
                        observableField = c0Var.u;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str35 = (String) observableField.e();
                    }
                }
                str10 = str27;
                str8 = str15;
                cVar = cVar2;
                pVar = pVar2;
                str11 = str35;
                function0 = function1;
                z15 = z27;
                str2 = str21;
                str13 = str22;
                str4 = str23;
                bVar = bVar2;
                z10 = z30;
                str9 = str25;
                str12 = str26;
                drawable2 = drawable4;
                z2 = z35;
                obj = obj2;
                str7 = str17;
                z16 = z21;
                i3 = i8;
                z9 = z24;
                z13 = z29;
                z6 = z26;
                j8 = j11;
                z11 = z32;
                z4 = z34;
                str6 = str18;
                z12 = z22;
                i2 = i6;
                z = z25;
                z8 = z44;
                z5 = z20;
                spanned = spanned2;
                drawable = drawable5;
                str5 = str20;
                str3 = str19;
                str = str16;
                z3 = z23;
                z7 = z37;
            } else {
                i8 = i7;
            }
            z28 = false;
            str24 = null;
            j9 = j13 & 1664;
            boolean z47 = z28;
            if (j9 != 0) {
                if (c0Var != null) {
                    z30 = c0Var.w;
                    observableBoolean2 = c0Var.m2;
                } else {
                    z30 = false;
                    observableBoolean2 = null;
                }
                str25 = str24;
                R(7, observableBoolean2);
                if (j9 != 0) {
                    if (z30) {
                        j13 |= 16384;
                    } else {
                        j13 |= 8192;
                    }
                }
                if (observableBoolean2 != null) {
                    z29 = observableBoolean2.b;
                } else {
                    z29 = false;
                }
            } else {
                str25 = str24;
                z29 = false;
                z30 = false;
            }
            j10 = j13;
            if ((j10 & j7) != 0) {
                j11 = j10;
                if (c0Var != null) {
                    observableBoolean = c0Var.t2;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z31 = observableBoolean.b;
                }
                if ((j11 & j6) != 0) {
                    if (c0Var != null) {
                        nVarG4 = c0Var.g4();
                    } else {
                        nVarG4 = null;
                    }
                    z14 = z31;
                    if (nVarG4 != null) {
                        observableField4 = nVarG4.f43629f;
                    } else {
                        observableField4 = null;
                    }
                    z32 = z19;
                    R(z18 ? 1 : 0, observableField4);
                    if (observableField4 != null) {
                        str28 = (String) observableField4.e();
                    } else {
                        str28 = null;
                    }
                    if ((j11 & 1536) != 0) {
                        str26 = str28;
                        z33 = false;
                        z34 = false;
                        drawable3 = null;
                        drawable4 = null;
                    } else {
                        str26 = str28;
                        z33 = false;
                        z34 = false;
                        drawable3 = null;
                        drawable4 = null;
                    }
                } else {
                    z14 = z31;
                    z32 = z19;
                    z33 = false;
                    z34 = false;
                    drawable3 = null;
                    str26 = null;
                    drawable4 = null;
                }
                if ((j11 & j5) != 0) {
                    drawable5 = drawable3;
                    if (c0Var != null) {
                        observableField3 = c0Var.V1;
                    } else {
                        observableField3 = null;
                    }
                    z35 = z33;
                    R(5, observableField3);
                    if (observableField3 != null) {
                        lVar = (in.swiggy.android.dish.dishviewmodels.l) observableField3.e();
                    } else {
                        lVar = null;
                    }
                    if (lVar != null) {
                        z36 = lVar.b;
                    } else {
                        z36 = false;
                    }
                } else {
                    drawable5 = drawable3;
                    z35 = z33;
                    z36 = false;
                    lVar = null;
                }
                if ((j11 & j4) != 0) {
                    obj2 = lVar;
                    if (c0Var != null) {
                        observableField2 = c0Var.o2;
                    } else {
                        observableField2 = null;
                    }
                    z37 = z36;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str27 = (String) observableField2.e();
                    }
                    if ((j11 & 1792) != 0) {
                        if (c0Var != null) {
                            observableField = c0Var.u;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str35 = (String) observableField.e();
                        }
                    }
                    str10 = str27;
                    str8 = str15;
                    cVar = cVar2;
                    pVar = pVar2;
                    str11 = str35;
                    function0 = function1;
                    z15 = z27;
                    str2 = str21;
                    str13 = str22;
                    str4 = str23;
                    bVar = bVar2;
                    z10 = z30;
                    str9 = str25;
                    str12 = str26;
                    drawable2 = drawable4;
                    z2 = z35;
                    obj = obj2;
                    str7 = str17;
                    z16 = z21;
                    i3 = i8;
                    z9 = z24;
                    z13 = z29;
                    z6 = z26;
                    j8 = j11;
                    z11 = z32;
                    z4 = z34;
                    str6 = str18;
                    z12 = z22;
                    i2 = i6;
                    z = z25;
                    z8 = z47;
                    z5 = z20;
                    spanned = spanned2;
                    drawable = drawable5;
                    str5 = str20;
                    str3 = str19;
                    str = str16;
                    z3 = z23;
                    z7 = z37;
                } else {
                    obj2 = lVar;
                    z37 = z36;
                }
                str27 = null;
                if ((j11 & 1792) != 0) {
                    if (c0Var != null) {
                        observableField = c0Var.u;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str35 = (String) observableField.e();
                    }
                }
                str10 = str27;
                str8 = str15;
                cVar = cVar2;
                pVar = pVar2;
                str11 = str35;
                function0 = function1;
                z15 = z27;
                str2 = str21;
                str13 = str22;
                str4 = str23;
                bVar = bVar2;
                z10 = z30;
                str9 = str25;
                str12 = str26;
                drawable2 = drawable4;
                z2 = z35;
                obj = obj2;
                str7 = str17;
                z16 = z21;
                i3 = i8;
                z9 = z24;
                z13 = z29;
                z6 = z26;
                j8 = j11;
                z11 = z32;
                z4 = z34;
                str6 = str18;
                z12 = z22;
                i2 = i6;
                z = z25;
                z8 = z47;
                z5 = z20;
                spanned = spanned2;
                drawable = drawable5;
                str5 = str20;
                str3 = str19;
                str = str16;
                z3 = z23;
                z7 = z37;
            } else {
                j11 = j10;
            }
            z31 = false;
            if ((j11 & j6) != 0) {
                if (c0Var != null) {
                    nVarG4 = c0Var.g4();
                } else {
                    nVarG4 = null;
                }
                z14 = z31;
                if (nVarG4 != null) {
                    observableField4 = nVarG4.f43629f;
                } else {
                    observableField4 = null;
                }
                z32 = z19;
                R(z18 ? 1 : 0, observableField4);
                if (observableField4 != null) {
                    str28 = (String) observableField4.e();
                } else {
                    str28 = null;
                }
                if ((j11 & 1536) != 0) {
                    str26 = str28;
                    z33 = false;
                    z34 = false;
                    drawable3 = null;
                    drawable4 = null;
                } else {
                    str26 = str28;
                    z33 = false;
                    z34 = false;
                    drawable3 = null;
                    drawable4 = null;
                }
            } else {
                z14 = z31;
                z32 = z19;
                z33 = false;
                z34 = false;
                drawable3 = null;
                str26 = null;
                drawable4 = null;
            }
            if ((j11 & j5) != 0) {
                drawable5 = drawable3;
                if (c0Var != null) {
                    observableField3 = c0Var.V1;
                } else {
                    observableField3 = null;
                }
                z35 = z33;
                R(5, observableField3);
                if (observableField3 != null) {
                    lVar = (in.swiggy.android.dish.dishviewmodels.l) observableField3.e();
                } else {
                    lVar = null;
                }
                if (lVar != null) {
                    z36 = lVar.b;
                } else {
                    z36 = false;
                }
            } else {
                drawable5 = drawable3;
                z35 = z33;
                z36 = false;
                lVar = null;
            }
            if ((j11 & j4) != 0) {
                obj2 = lVar;
                if (c0Var != null) {
                    observableField2 = c0Var.o2;
                } else {
                    observableField2 = null;
                }
                z37 = z36;
                R(6, observableField2);
                if (observableField2 != null) {
                    str27 = (String) observableField2.e();
                }
                if ((j11 & 1792) != 0) {
                    if (c0Var != null) {
                        observableField = c0Var.u;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str35 = (String) observableField.e();
                    }
                }
                str10 = str27;
                str8 = str15;
                cVar = cVar2;
                pVar = pVar2;
                str11 = str35;
                function0 = function1;
                z15 = z27;
                str2 = str21;
                str13 = str22;
                str4 = str23;
                bVar = bVar2;
                z10 = z30;
                str9 = str25;
                str12 = str26;
                drawable2 = drawable4;
                z2 = z35;
                obj = obj2;
                str7 = str17;
                z16 = z21;
                i3 = i8;
                z9 = z24;
                z13 = z29;
                z6 = z26;
                j8 = j11;
                z11 = z32;
                z4 = z34;
                str6 = str18;
                z12 = z22;
                i2 = i6;
                z = z25;
                z8 = z47;
                z5 = z20;
                spanned = spanned2;
                drawable = drawable5;
                str5 = str20;
                str3 = str19;
                str = str16;
                z3 = z23;
                z7 = z37;
            } else {
                obj2 = lVar;
                z37 = z36;
            }
            str27 = null;
            if ((j11 & 1792) != 0) {
                if (c0Var != null) {
                    observableField = c0Var.u;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    str35 = (String) observableField.e();
                }
            }
            str10 = str27;
            str8 = str15;
            cVar = cVar2;
            pVar = pVar2;
            str11 = str35;
            function0 = function1;
            z15 = z27;
            str2 = str21;
            str13 = str22;
            str4 = str23;
            bVar = bVar2;
            z10 = z30;
            str9 = str25;
            str12 = str26;
            drawable2 = drawable4;
            z2 = z35;
            obj = obj2;
            str7 = str17;
            z16 = z21;
            i3 = i8;
            z9 = z24;
            z13 = z29;
            z6 = z26;
            j8 = j11;
            z11 = z32;
            z4 = z34;
            str6 = str18;
            z12 = z22;
            i2 = i6;
            z = z25;
            z8 = z47;
            z5 = z20;
            spanned = spanned2;
            drawable = drawable5;
            str5 = str20;
            str3 = str19;
            str = str16;
            z3 = z23;
            z7 = z37;
        } else {
            j3 = 1792;
            j4 = 1600;
            j5 = 1568;
            j6 = 1538;
            j7 = 1552;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            i2 = 0;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = false;
            pVar = null;
            bVar = null;
            cVar = null;
            drawable = null;
            fVar = null;
            function0 = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            drawable2 = null;
            str6 = null;
            spanned = null;
            str7 = null;
            str8 = null;
            str9 = null;
            obj = null;
            str10 = null;
            str11 = null;
            str12 = null;
            j8 = j2;
            z16 = false;
            i3 = 0;
            str13 = null;
        }
        long j14 = j8 & 1536;
        boolean z48 = z;
        if (j14 != 0) {
            boolean z49 = z16 ? z12 : false;
            if (j14 != 0) {
                j8 |= z49 ? 65536L : 32768L;
            }
            ConstraintLayout constraintLayout = this.K;
            if (z49) {
                resources = constraintLayout.getResources();
                i5 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            } else {
                resources = constraintLayout.getResources();
                i5 = in.swiggy.android.dls.h.spacing_large;
            }
            dimension = resources.getDimension(i5);
        } else {
            str2 = str2;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        boolean z50 = (j8 & 16384) != 0 ? !z13 : false;
        long j15 = j8 & 1664;
        if (j15 != 0 && z10) {
            z40 = z50;
        }
        boolean z51 = z40;
        if ((j8 & 1536) != 0) {
            z17 = z51;
            com.facebook.appevents.c.z0(this.w, z3);
            this.w.setDataModel(fVar);
            com.facebook.appevents.c.z0(this.y, z2);
            this.z.setImageDrawable(drawable);
            com.facebook.appevents.c.z0(this.z, z4);
            this.A.setMoreStatusListener(cVar);
            in.swiggy.android.feature.home.bookinghud.f.W(this.A, str);
            com.facebook.appevents.c.o0(this.B, pVar);
            com.facebook.appevents.c.z0(this.C.f10142e, z6);
            this.C.Z(bVar);
            com.facebook.appevents.c.z0(this.F, z5);
            com.facebook.appevents.c.k0(this.F, i2);
            com.facebook.appevents.c.o0(this.F, function0);
            com.google.android.play.core.splitinstall.l.P(this.F, str4, str5, Boolean.valueOf(z9), Boolean.TRUE, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.G, str2);
            com.facebook.appevents.c.z0(this.G, z48);
            com.bumptech.glide.d.y0(this.I, str7);
            com.bumptech.glide.d.y0(this.J, spanned);
            com.facebook.appevents.c.z0(this.K, z12);
            in.swiggy.android.network.interceptors.v.F(this.K, dimension);
            com.facebook.appevents.c.z0(this.P, z15);
            this.P.setLabel(str6);
            com.bumptech.glide.d.y0(this.L, str8);
            boolean z52 = z11;
            com.facebook.appevents.c.z0(this.L, z52);
            com.facebook.appevents.c.z0(this.M, z52);
            this.N.setImageDrawable(drawable2);
            if (androidx.databinding.z.p >= 4) {
                this.A.setContentDescription(str);
                this.G.setContentDescription(str3);
                this.I.setContentDescription(str13);
            }
        } else {
            z17 = z51;
        }
        if ((j8 & 1540) != 0) {
            this.w.o(i3);
        }
        if ((j8 & 1544) != 0) {
            if (androidx.databinding.z.p >= 4) {
                str14 = str9;
                this.x.setContentDescription(str14);
            } else {
                str14 = str9;
            }
            com.bumptech.glide.d.y0(this.x, str14);
            com.facebook.appevents.c.z0(this.x, z8);
        }
        if ((j8 & FileUtils.ONE_KB) != 0) {
            com.facebook.appevents.c.Q(this.A, true);
            this.A.setIsNewUI(true);
        }
        if (j15 != 0) {
            com.facebook.appevents.c.z0(this.A, z17);
            com.facebook.appevents.c.z0(this.B, z13);
        }
        if ((j8 & j5) != 0) {
            if (!this.E.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.E.f6552a, z7);
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(225, obj);
            }
        }
        if ((j8 & j7) != 0) {
            ShapeableImageView shapeableImageView = this.F;
            shapeableImageView.getClass();
            if (z14) {
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                shapeableImageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            } else {
                shapeableImageView.clearColorFilter();
            }
        }
        if ((j8 & j4) != 0) {
            com.bumptech.glide.d.y0(this.H, str10);
        }
        if ((j8 & j3) != 0) {
            i4 = 4;
            if (androidx.databinding.z.p >= 4) {
                this.J.setContentDescription(str11);
            }
        } else {
            i4 = 4;
        }
        if ((j8 & j6) != 0 && androidx.databinding.z.p >= i4) {
            this.N.setContentDescription(str12);
        }
        this.C.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.E.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.R != 0) {
                    return true;
                }
                return this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.R = FileUtils.ONE_KB;
        }
        this.C.t();
        C();
    }
}
