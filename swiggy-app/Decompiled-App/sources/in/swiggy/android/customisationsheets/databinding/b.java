package in.swiggy.android.customisationsheets.databinding;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import com.wibmo.threeds2.sdk.ui.l;
import in.swiggy.android.customisationsheets.sheets.ui.DlsCustomEllipsisTextView;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends z {
    public static final SparseIntArray O;
    public final View A;
    public final LinearLayout B;
    public final ConstraintLayout C;
    public final DlsTextView D;
    public final View E;
    public final AppCompatEditText F;
    public final DlsTextView G;
    public final View H;
    public final DlsTextView I;
    public final AppCompatImageView J;
    public in.swiggy.android.customisationsheets.sheets.viewmodels.c K;
    public a L;
    public a M;
    public long N;
    public final DlsTextView w;
    public final ComposeView x;
    public final AddItemButtonV2ToingVariant y;
    public final DlsCustomEllipsisTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.customisationsheets.d.edit, 14);
        sparseIntArray.put(in.swiggy.android.customisationsheets.d.chevron_right, 15);
        sparseIntArray.put(in.swiggy.android.customisationsheets.d.price_layout, 16);
        sparseIntArray.put(in.swiggy.android.customisationsheets.d.qty_text, 17);
        sparseIntArray.put(in.swiggy.android.customisationsheets.d.qty_spacing, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 19, null, O);
        DlsTextView dlsTextView = (DlsTextView) objArrX[13];
        ComposeView composeView = (ComposeView) objArrX[6];
        AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = (AddItemButtonV2ToingVariant) objArrX[7];
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView = (DlsCustomEllipsisTextView) objArrX[3];
        View view2 = (View) objArrX[12];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[8];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        View view3 = (View) objArrX[18];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[10];
        View view4 = (View) objArrX[11];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        this.w = dlsTextView;
        this.x = composeView;
        this.y = addItemButtonV2ToingVariant;
        this.z = dlsCustomEllipsisTextView;
        this.A = view2;
        this.B = linearLayout;
        this.C = constraintLayout;
        this.D = dlsTextView2;
        this.E = view3;
        this.F = appCompatEditText;
        this.G = dlsTextView3;
        this.H = view4;
        this.I = dlsTextView4;
        this.J = appCompatImageView;
        this.N = -1L;
        dlsTextView.setTag(null);
        composeView.setTag(null);
        addItemButtonV2ToingVariant.setTag(null);
        dlsCustomEllipsisTextView.setTag(null);
        view2.setTag(null);
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView2.setTag(null);
        appCompatEditText.setTag(null);
        dlsTextView3.setTag(null);
        view4.setTag(null);
        dlsTextView4.setTag(null);
        appCompatImageView.setTag(null);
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
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.K = (in.swiggy.android.customisationsheets.sheets.viewmodels.c) obj;
        synchronized (this) {
            this.N |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0232  */
    /* JADX WARN: Code duplicated, block: B:135:0x0258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x025a  */
    /* JADX WARN: Code duplicated, block: B:138:0x025f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0267  */
    /* JADX WARN: Code duplicated, block: B:142:0x026a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0273 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x0275  */
    /* JADX WARN: Code duplicated, block: B:149:0x027a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0282  */
    /* JADX WARN: Code duplicated, block: B:153:0x0289  */
    /* JADX WARN: Code duplicated, block: B:157:0x0292 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0294  */
    /* JADX WARN: Code duplicated, block: B:160:0x0299  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x02af  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:170:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:173:0x02b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:175:0x02be  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:182:0x030f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0312  */
    /* JADX WARN: Code duplicated, block: B:237:0x0427 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x0429  */
    /* JADX WARN: Code duplicated, block: B:240:0x042e  */
    /* JADX WARN: Code duplicated, block: B:243:0x0436  */
    /* JADX WARN: Code duplicated, block: B:244:0x043b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0473 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x0476  */
    /* JADX WARN: Code duplicated, block: B:268:0x047b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0488  */
    /* JADX WARN: Code duplicated, block: B:273:0x0494  */
    /* JADX WARN: Code duplicated, block: B:274:0x049c  */
    /* JADX WARN: Code duplicated, block: B:276:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:278:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:295:0x0555  */
    /* JADX WARN: Code duplicated, block: B:298:0x0569  */
    /* JADX WARN: Code duplicated, block: B:301:0x0598  */
    /* JADX WARN: Code duplicated, block: B:304:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:307:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:310:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:313:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:316:0x05df  */
    /* JADX WARN: Code duplicated, block: B:319:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        float f3;
        SpannableString spannableString;
        a aVar;
        TextColor textColor;
        TextColor textColor2;
        com.google.android.exoplayer2.text.pgs.c cVar;
        TextColor textColor3;
        l lVar;
        a aVar2;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        int i2;
        int i3;
        Spanned spanned;
        int i4;
        int i5;
        in.swiggy.android.dls.addbutton.g gVar;
        ThemeColorMode themeColorMode;
        com.google.android.gms.dynamic.d dVar;
        boolean z5;
        boolean z6;
        String str2;
        h1 h1Var;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        l lVar2;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        long j9;
        boolean z18;
        boolean z19;
        DlsCustomEllipsisTextView dlsCustomEllipsisTextView;
        AppCompatEditText appCompatEditText;
        Boolean boolValueOf;
        Boolean bool;
        AppCompatEditText appCompatEditText2;
        AppCompatEditText appCompatEditText3;
        boolean z20;
        boolean z21;
        ObservableBoolean observableBoolean;
        int i6;
        float f4;
        boolean z22;
        String str3;
        SpannableString spannableString2;
        a aVar3;
        boolean z23;
        String str4;
        boolean z24;
        com.google.android.exoplayer2.text.pgs.c cVar2;
        boolean z25;
        boolean z26;
        l lVar3;
        ThemeColorMode themeColorMode2;
        com.google.android.gms.dynamic.d dVar2;
        boolean z27;
        ThemeColorMode themeColorMode3;
        long j10;
        Spanned spanned2;
        TextColor textColor4;
        h1 h1Var2;
        boolean z28;
        boolean z29;
        float f5;
        TextColor textColor5;
        int i7;
        int i8;
        TextColor textColor6;
        TextColor textColor7;
        int i9;
        int i10;
        in.swiggy.android.dls.addbutton.g gVar2;
        in.swiggy.android.dls.addbutton.g gVar3;
        int i11;
        boolean z30;
        long j11;
        ObservableInt observableInt;
        MutableLiveData mutableLiveData;
        ObservableInt observableInt2;
        float dimension;
        boolean z31;
        Resources resources;
        int i12;
        ObservableField observableField;
        com.google.android.gms.dynamic.d dVar3;
        String str5;
        SpannableString spannableStringValueOf;
        a aVar4;
        a aVar5;
        boolean z32;
        String str6;
        boolean z33;
        com.google.android.exoplayer2.text.pgs.c cVar3;
        boolean z34;
        boolean z35;
        l lVar4;
        synchronized (this) {
            j2 = this.N;
            this.N = 0L;
        }
        in.swiggy.android.customisationsheets.sheets.viewmodels.c cVar4 = this.K;
        if ((2047 & j2) != 0) {
            if ((j2 & 1537) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt3 = cVar4 != null ? cVar4.q : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i6 = observableInt3.b;
                } else {
                    i6 = 0;
                }
            }
            long j12 = j2 & 1536;
            j3 = 268435456;
            if (j12 != 0) {
                if (cVar4 != null) {
                    aVar4 = this.L;
                    if (aVar4 == null) {
                        aVar4 = new a(1);
                        this.L = aVar4;
                    }
                    aVar4.b = cVar4;
                    aVar5 = this.M;
                    if (aVar5 == null) {
                        aVar5 = new a(0);
                        this.M = aVar5;
                    }
                    aVar5.b = cVar4;
                    j4 = 1664;
                    z32 = cVar4.n;
                    str6 = cVar4.s;
                    j5 = 1600;
                    z33 = cVar4.f39234i;
                    cVar3 = cVar4.B;
                    j6 = 1568;
                    z34 = cVar4.f39233h;
                    z35 = cVar4.u;
                    j7 = 1552;
                    boolean z36 = cVar4.f39229d;
                    in.swiggy.android.composer.feature.customisationsheets.data.a aVar6 = cVar4.f39227a;
                    if (z36) {
                        spannableStringValueOf = aVar6.b;
                    } else {
                        spannableStringValueOf = SpannableString.valueOf(StringsKt.u0(CollectionsKt.b0(aVar6.a(), " • ", null, null, null, 62)).toString());
                        spannableStringValueOf.getClass();
                    }
                    lVar4 = cVar4.A;
                    str5 = cVar4.p;
                } else {
                    j4 = 1664;
                    j5 = 1600;
                    j6 = 1568;
                    j7 = 1552;
                    str5 = null;
                    spannableStringValueOf = null;
                    aVar4 = null;
                    aVar5 = null;
                    z32 = false;
                    str6 = null;
                    z33 = false;
                    cVar3 = null;
                    z34 = false;
                    z35 = false;
                    lVar4 = null;
                }
                if (j12 != 0) {
                    j2 |= z33 ? 4096L : 2048L;
                }
                if ((j2 & 1536) != 0) {
                    j2 |= z34 ? FileUtils.ONE_GB : 536870912L;
                }
                long j13 = j2;
                float dimension2 = this.C.getResources().getDimension(z33 ? in.swiggy.android.commonsui.ui.g.dimen_14dp : h.spacing_xx_small);
                boolean z37 = !z34;
                if ((j13 & 1536) != 0) {
                    j13 |= !z34 ? 67108864L : 33554432L;
                }
                z26 = z35;
                cVar2 = cVar3;
                str4 = str6;
                aVar2 = aVar5;
                spannableString2 = spannableStringValueOf;
                z22 = z37;
                String str7 = str5;
                f4 = dimension2;
                j2 = j13;
                lVar3 = lVar4;
                z25 = z34;
                z24 = z33;
                z23 = z32;
                aVar3 = aVar4;
                str3 = str7;
            } else {
                j4 = 1664;
                j5 = 1600;
                j6 = 1568;
                j7 = 1552;
                f4 = 0.0f;
                z22 = false;
                str3 = null;
                spannableString2 = null;
                aVar3 = null;
                aVar2 = null;
                z23 = false;
                str4 = null;
                z24 = false;
                cVar2 = null;
                z25 = false;
                z26 = false;
                lVar3 = null;
            }
            long j14 = j2 & 1538;
            long j15 = j2;
            if (j14 != 0) {
                if (cVar4 != null) {
                    ObservableField observableField2 = cVar4.x;
                    boolean z38 = cVar4.f39236k;
                    dVar3 = cVar4.z;
                    observableField = observableField2;
                    z27 = z38;
                } else {
                    observableField = null;
                    z27 = false;
                    dVar3 = null;
                }
                R(1, observableField);
                if (observableField != null) {
                    themeColorMode2 = (ThemeColorMode) observableField.e();
                    dVar2 = dVar3;
                } else {
                    dVar2 = dVar3;
                    themeColorMode2 = null;
                }
            } else {
                themeColorMode2 = null;
                dVar2 = null;
                z27 = false;
            }
            if ((j15 & 1794) != 0) {
                themeColorMode3 = themeColorMode2;
                in.swiggy.android.composer.feature.customisationsheets.data.a aVar7 = cVar4 != null ? cVar4.f39227a : null;
                long j16 = j15 & 1536;
                h1Var2 = (j14 == 0 || aVar7 == null) ? null : aVar7.f37849c;
                if (j16 != 0) {
                    boolean z39 = aVar7 != null ? aVar7.f37853g : false;
                    if (j16 != 0) {
                        j15 |= z39 ? 4312006656L : 2156003328L;
                    }
                    textColor5 = z39 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    textColor4 = z39 ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    z28 = !z39;
                    boolean z40 = z39;
                    DlsTextView dlsTextView = this.D;
                    if (z40) {
                        resources = dlsTextView.getResources();
                        i12 = h.spacing_medium;
                    } else {
                        resources = dlsTextView.getResources();
                        i12 = h.spacing_small;
                    }
                    dimension = resources.getDimension(i12);
                    z31 = z40;
                } else {
                    f4 = f4;
                    dimension = 0.0f;
                    z31 = false;
                    textColor5 = null;
                    textColor4 = null;
                    z28 = false;
                }
                if ((j15 & 1792) != 0) {
                    ObservableField observableField3 = aVar7 != null ? aVar7.f37851e : null;
                    z29 = z31;
                    R(8, observableField3);
                    if (observableField3 != null) {
                        float f6 = dimension;
                        spanned2 = (Spanned) observableField3.e();
                        j10 = j15;
                        f5 = f6;
                    }
                } else {
                    z29 = z31;
                }
                j10 = j15;
                f5 = dimension;
                spanned2 = null;
            } else {
                themeColorMode3 = themeColorMode2;
                dVar2 = dVar2;
                f4 = f4;
                j10 = j15;
                spanned2 = null;
                textColor4 = null;
                h1Var2 = null;
                z28 = false;
                z29 = false;
                f5 = 0.0f;
                textColor5 = null;
            }
            long j17 = j10;
            if ((j10 & 1544) == 0) {
                i7 = 0;
            } else {
                ObservableInt observableInt4 = cVar4 != null ? cVar4.f39238m : null;
                R(3, observableInt4);
                if (observableInt4 != null) {
                    i7 = observableInt4.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j17 & j7) != 0) {
                ObservableField observableField4 = cVar4 != null ? cVar4.y : null;
                i8 = i7;
                R(4, observableField4);
                textColor6 = observableField4 != null ? (TextColor) observableField4.e() : null;
                if ((j17 & j6) != 0) {
                    if (cVar4 != null) {
                        observableInt2 = cVar4.r;
                    } else {
                        observableInt2 = null;
                    }
                    textColor7 = textColor6;
                    R(5, observableInt2);
                    i9 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j17 & j5) != 0) {
                        if (cVar4 != null) {
                            mutableLiveData = cVar4.f39237l;
                        } else {
                            mutableLiveData = null;
                        }
                        i10 = i9;
                        O(6, mutableLiveData);
                        gVar2 = mutableLiveData != null ? (in.swiggy.android.dls.addbutton.g) mutableLiveData.getValue() : null;
                        if ((j17 & j4) != 0) {
                            if (cVar4 != null) {
                                observableInt = cVar4.t;
                            } else {
                                observableInt = null;
                            }
                            gVar3 = gVar2;
                            R(7, observableInt);
                            i11 = observableInt != null ? observableInt.b : 0;
                            if ((j17 & 1540) != 0) {
                                if (cVar4 != null) {
                                    z30 = cVar4.f39228c;
                                } else {
                                    z30 = false;
                                }
                                if ((j17 & 9732) != 0) {
                                    if (z30) {
                                        j17 |= 268435456;
                                    } else {
                                        j17 |= 134217728;
                                    }
                                }
                                z8 = !z30;
                                if ((j17 & 1540) != 0) {
                                    if (z30) {
                                        j11 = 8192;
                                    } else {
                                        j11 = 16384;
                                    }
                                    j17 |= j11;
                                }
                                boolean z41 = z25;
                                str = str3;
                                cVar = cVar2;
                                z3 = z41;
                                z9 = z27;
                                z10 = z28;
                                i4 = i10;
                                dVar = dVar2;
                                float f7 = f5;
                                i3 = i11;
                                spannableString = spannableString2;
                                textColor3 = textColor4;
                                gVar = gVar3;
                                TextColor textColor8 = textColor5;
                                z4 = z30;
                                aVar = aVar3;
                                lVar = lVar3;
                                j8 = j17;
                                str2 = str4;
                                z = z24;
                                h1Var = h1Var2;
                                z2 = z22;
                                themeColorMode = themeColorMode3;
                                textColor2 = textColor7;
                                i5 = i6;
                                z7 = z29;
                                f2 = f4;
                                z6 = z23;
                                z5 = z26;
                                f3 = f7;
                                i2 = i8;
                                spanned = spanned2;
                                textColor = textColor8;
                            } else {
                                boolean z42 = z25;
                                str = str3;
                                cVar = cVar2;
                                z3 = z42;
                                aVar = aVar3;
                                lVar = lVar3;
                                z9 = z27;
                                z10 = z28;
                                i4 = i10;
                                z8 = false;
                                dVar = dVar2;
                                j8 = j17;
                                str2 = str4;
                                z = z24;
                                h1Var = h1Var2;
                                z2 = z22;
                                themeColorMode = themeColorMode3;
                                textColor2 = textColor7;
                                i5 = i6;
                                z7 = z29;
                                f2 = f4;
                                z6 = z23;
                                z5 = z26;
                                f3 = f5;
                                i2 = i8;
                                i3 = i11;
                                spanned = spanned2;
                                spannableString = spannableString2;
                                textColor = textColor5;
                                textColor3 = textColor4;
                                gVar = gVar3;
                                z4 = false;
                            }
                        } else {
                            gVar3 = gVar2;
                        }
                        if ((j17 & 1540) != 0) {
                            if (cVar4 != null) {
                                z30 = cVar4.f39228c;
                            } else {
                                z30 = false;
                            }
                            if ((j17 & 9732) != 0) {
                                if (z30) {
                                    j17 |= 268435456;
                                } else {
                                    j17 |= 134217728;
                                }
                            }
                            z8 = !z30;
                            if ((j17 & 1540) != 0) {
                                if (z30) {
                                    j11 = 16384;
                                } else {
                                    j11 = 8192;
                                }
                                j17 |= j11;
                            }
                            boolean z43 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z43;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            dVar = dVar2;
                            float f8 = f5;
                            i3 = i11;
                            spannableString = spannableString2;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            TextColor textColor9 = textColor5;
                            z4 = z30;
                            aVar = aVar3;
                            lVar = lVar3;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f8;
                            i2 = i8;
                            spanned = spanned2;
                            textColor = textColor9;
                        } else {
                            boolean z44 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z44;
                            aVar = aVar3;
                            lVar = lVar3;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            z8 = false;
                            dVar = dVar2;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f5;
                            i2 = i8;
                            i3 = i11;
                            spanned = spanned2;
                            spannableString = spannableString2;
                            textColor = textColor5;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            z4 = false;
                        }
                    } else {
                        i10 = i9;
                    }
                    if ((j17 & j4) != 0) {
                        if (cVar4 != null) {
                            observableInt = cVar4.t;
                        } else {
                            observableInt = null;
                        }
                        gVar3 = gVar2;
                        R(7, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j17 & 1540) != 0) {
                            if (cVar4 != null) {
                                z30 = cVar4.f39228c;
                            } else {
                                z30 = false;
                            }
                            if ((j17 & 9732) != 0) {
                                if (z30) {
                                    j17 |= 268435456;
                                } else {
                                    j17 |= 134217728;
                                }
                            }
                            z8 = !z30;
                            if ((j17 & 1540) != 0) {
                                if (z30) {
                                    j11 = 16384;
                                } else {
                                    j11 = 8192;
                                }
                                j17 |= j11;
                            }
                            boolean z45 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z45;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            dVar = dVar2;
                            float f9 = f5;
                            i3 = i11;
                            spannableString = spannableString2;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            TextColor textColor10 = textColor5;
                            z4 = z30;
                            aVar = aVar3;
                            lVar = lVar3;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f9;
                            i2 = i8;
                            spanned = spanned2;
                            textColor = textColor10;
                        } else {
                            boolean z46 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z46;
                            aVar = aVar3;
                            lVar = lVar3;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            z8 = false;
                            dVar = dVar2;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f5;
                            i2 = i8;
                            i3 = i11;
                            spanned = spanned2;
                            spannableString = spannableString2;
                            textColor = textColor5;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            z4 = false;
                        }
                    } else {
                        gVar3 = gVar2;
                    }
                    if ((j17 & 1540) != 0) {
                        if (cVar4 != null) {
                            z30 = cVar4.f39228c;
                        } else {
                            z30 = false;
                        }
                        if ((j17 & 9732) != 0) {
                            if (z30) {
                                j17 |= 268435456;
                            } else {
                                j17 |= 134217728;
                            }
                        }
                        z8 = !z30;
                        if ((j17 & 1540) != 0) {
                            if (z30) {
                                j11 = 16384;
                            } else {
                                j11 = 8192;
                            }
                            j17 |= j11;
                        }
                        boolean z47 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z47;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        dVar = dVar2;
                        float f10 = f5;
                        i3 = i11;
                        spannableString = spannableString2;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        TextColor textColor11 = textColor5;
                        z4 = z30;
                        aVar = aVar3;
                        lVar = lVar3;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f10;
                        i2 = i8;
                        spanned = spanned2;
                        textColor = textColor11;
                    } else {
                        boolean z48 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z48;
                        aVar = aVar3;
                        lVar = lVar3;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        z8 = false;
                        dVar = dVar2;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f5;
                        i2 = i8;
                        i3 = i11;
                        spanned = spanned2;
                        spannableString = spannableString2;
                        textColor = textColor5;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        z4 = false;
                    }
                } else {
                    textColor7 = textColor6;
                }
                if ((j17 & j5) != 0) {
                    if (cVar4 != null) {
                        mutableLiveData = cVar4.f39237l;
                    } else {
                        mutableLiveData = null;
                    }
                    i10 = i9;
                    O(6, mutableLiveData);
                    if (mutableLiveData != null) {
                    }
                    if ((j17 & j4) != 0) {
                        if (cVar4 != null) {
                            observableInt = cVar4.t;
                        } else {
                            observableInt = null;
                        }
                        gVar3 = gVar2;
                        R(7, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j17 & 1540) != 0) {
                            if (cVar4 != null) {
                                z30 = cVar4.f39228c;
                            } else {
                                z30 = false;
                            }
                            if ((j17 & 9732) != 0) {
                                if (z30) {
                                    j17 |= 268435456;
                                } else {
                                    j17 |= 134217728;
                                }
                            }
                            z8 = !z30;
                            if ((j17 & 1540) != 0) {
                                if (z30) {
                                    j11 = 16384;
                                } else {
                                    j11 = 8192;
                                }
                                j17 |= j11;
                            }
                            boolean z49 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z49;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            dVar = dVar2;
                            float f11 = f5;
                            i3 = i11;
                            spannableString = spannableString2;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            TextColor textColor12 = textColor5;
                            z4 = z30;
                            aVar = aVar3;
                            lVar = lVar3;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f11;
                            i2 = i8;
                            spanned = spanned2;
                            textColor = textColor12;
                        } else {
                            boolean z410 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z410;
                            aVar = aVar3;
                            lVar = lVar3;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            z8 = false;
                            dVar = dVar2;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f5;
                            i2 = i8;
                            i3 = i11;
                            spanned = spanned2;
                            spannableString = spannableString2;
                            textColor = textColor5;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            z4 = false;
                        }
                    } else {
                        gVar3 = gVar2;
                    }
                    if ((j17 & 1540) != 0) {
                        if (cVar4 != null) {
                            z30 = cVar4.f39228c;
                        } else {
                            z30 = false;
                        }
                        if ((j17 & 9732) != 0) {
                            if (z30) {
                                j17 |= 268435456;
                            } else {
                                j17 |= 134217728;
                            }
                        }
                        z8 = !z30;
                        if ((j17 & 1540) != 0) {
                            if (z30) {
                                j11 = 16384;
                            } else {
                                j11 = 8192;
                            }
                            j17 |= j11;
                        }
                        boolean z411 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z411;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        dVar = dVar2;
                        float f12 = f5;
                        i3 = i11;
                        spannableString = spannableString2;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        TextColor textColor13 = textColor5;
                        z4 = z30;
                        aVar = aVar3;
                        lVar = lVar3;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f12;
                        i2 = i8;
                        spanned = spanned2;
                        textColor = textColor13;
                    } else {
                        boolean z412 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z412;
                        aVar = aVar3;
                        lVar = lVar3;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        z8 = false;
                        dVar = dVar2;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f5;
                        i2 = i8;
                        i3 = i11;
                        spanned = spanned2;
                        spannableString = spannableString2;
                        textColor = textColor5;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        z4 = false;
                    }
                } else {
                    i10 = i9;
                }
                if ((j17 & j4) != 0) {
                    if (cVar4 != null) {
                        observableInt = cVar4.t;
                    } else {
                        observableInt = null;
                    }
                    gVar3 = gVar2;
                    R(7, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j17 & 1540) != 0) {
                        if (cVar4 != null) {
                            z30 = cVar4.f39228c;
                        } else {
                            z30 = false;
                        }
                        if ((j17 & 9732) != 0) {
                            if (z30) {
                                j17 |= 268435456;
                            } else {
                                j17 |= 134217728;
                            }
                        }
                        z8 = !z30;
                        if ((j17 & 1540) != 0) {
                            if (z30) {
                                j11 = 16384;
                            } else {
                                j11 = 8192;
                            }
                            j17 |= j11;
                        }
                        boolean z413 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z413;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        dVar = dVar2;
                        float f13 = f5;
                        i3 = i11;
                        spannableString = spannableString2;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        TextColor textColor14 = textColor5;
                        z4 = z30;
                        aVar = aVar3;
                        lVar = lVar3;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f13;
                        i2 = i8;
                        spanned = spanned2;
                        textColor = textColor14;
                    } else {
                        boolean z414 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z414;
                        aVar = aVar3;
                        lVar = lVar3;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        z8 = false;
                        dVar = dVar2;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f5;
                        i2 = i8;
                        i3 = i11;
                        spanned = spanned2;
                        spannableString = spannableString2;
                        textColor = textColor5;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        z4 = false;
                    }
                } else {
                    gVar3 = gVar2;
                }
                if ((j17 & 1540) != 0) {
                    if (cVar4 != null) {
                        z30 = cVar4.f39228c;
                    } else {
                        z30 = false;
                    }
                    if ((j17 & 9732) != 0) {
                        if (z30) {
                            j17 |= 268435456;
                        } else {
                            j17 |= 134217728;
                        }
                    }
                    z8 = !z30;
                    if ((j17 & 1540) != 0) {
                        if (z30) {
                            j11 = 16384;
                        } else {
                            j11 = 8192;
                        }
                        j17 |= j11;
                    }
                    boolean z415 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z415;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    dVar = dVar2;
                    float f14 = f5;
                    i3 = i11;
                    spannableString = spannableString2;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    TextColor textColor15 = textColor5;
                    z4 = z30;
                    aVar = aVar3;
                    lVar = lVar3;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f14;
                    i2 = i8;
                    spanned = spanned2;
                    textColor = textColor15;
                } else {
                    boolean z416 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z416;
                    aVar = aVar3;
                    lVar = lVar3;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    z8 = false;
                    dVar = dVar2;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f5;
                    i2 = i8;
                    i3 = i11;
                    spanned = spanned2;
                    spannableString = spannableString2;
                    textColor = textColor5;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    z4 = false;
                }
            } else {
                i8 = i7;
            }
            if ((j17 & j6) != 0) {
                if (cVar4 != null) {
                    observableInt2 = cVar4.r;
                } else {
                    observableInt2 = null;
                }
                textColor7 = textColor6;
                R(5, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j17 & j5) != 0) {
                    if (cVar4 != null) {
                        mutableLiveData = cVar4.f39237l;
                    } else {
                        mutableLiveData = null;
                    }
                    i10 = i9;
                    O(6, mutableLiveData);
                    if (mutableLiveData != null) {
                    }
                    if ((j17 & j4) != 0) {
                        if (cVar4 != null) {
                            observableInt = cVar4.t;
                        } else {
                            observableInt = null;
                        }
                        gVar3 = gVar2;
                        R(7, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j17 & 1540) != 0) {
                            if (cVar4 != null) {
                                z30 = cVar4.f39228c;
                            } else {
                                z30 = false;
                            }
                            if ((j17 & 9732) != 0) {
                                if (z30) {
                                    j17 |= 268435456;
                                } else {
                                    j17 |= 134217728;
                                }
                            }
                            z8 = !z30;
                            if ((j17 & 1540) != 0) {
                                if (z30) {
                                    j11 = 16384;
                                } else {
                                    j11 = 8192;
                                }
                                j17 |= j11;
                            }
                            boolean z417 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z417;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            dVar = dVar2;
                            float f15 = f5;
                            i3 = i11;
                            spannableString = spannableString2;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            TextColor textColor16 = textColor5;
                            z4 = z30;
                            aVar = aVar3;
                            lVar = lVar3;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f15;
                            i2 = i8;
                            spanned = spanned2;
                            textColor = textColor16;
                        } else {
                            boolean z418 = z25;
                            str = str3;
                            cVar = cVar2;
                            z3 = z418;
                            aVar = aVar3;
                            lVar = lVar3;
                            z9 = z27;
                            z10 = z28;
                            i4 = i10;
                            z8 = false;
                            dVar = dVar2;
                            j8 = j17;
                            str2 = str4;
                            z = z24;
                            h1Var = h1Var2;
                            z2 = z22;
                            themeColorMode = themeColorMode3;
                            textColor2 = textColor7;
                            i5 = i6;
                            z7 = z29;
                            f2 = f4;
                            z6 = z23;
                            z5 = z26;
                            f3 = f5;
                            i2 = i8;
                            i3 = i11;
                            spanned = spanned2;
                            spannableString = spannableString2;
                            textColor = textColor5;
                            textColor3 = textColor4;
                            gVar = gVar3;
                            z4 = false;
                        }
                    } else {
                        gVar3 = gVar2;
                    }
                    if ((j17 & 1540) != 0) {
                        if (cVar4 != null) {
                            z30 = cVar4.f39228c;
                        } else {
                            z30 = false;
                        }
                        if ((j17 & 9732) != 0) {
                            if (z30) {
                                j17 |= 268435456;
                            } else {
                                j17 |= 134217728;
                            }
                        }
                        z8 = !z30;
                        if ((j17 & 1540) != 0) {
                            if (z30) {
                                j11 = 16384;
                            } else {
                                j11 = 8192;
                            }
                            j17 |= j11;
                        }
                        boolean z419 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z419;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        dVar = dVar2;
                        float f16 = f5;
                        i3 = i11;
                        spannableString = spannableString2;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        TextColor textColor17 = textColor5;
                        z4 = z30;
                        aVar = aVar3;
                        lVar = lVar3;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f16;
                        i2 = i8;
                        spanned = spanned2;
                        textColor = textColor17;
                    } else {
                        boolean z4110 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z4110;
                        aVar = aVar3;
                        lVar = lVar3;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        z8 = false;
                        dVar = dVar2;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f5;
                        i2 = i8;
                        i3 = i11;
                        spanned = spanned2;
                        spannableString = spannableString2;
                        textColor = textColor5;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        z4 = false;
                    }
                } else {
                    i10 = i9;
                }
                if ((j17 & j4) != 0) {
                    if (cVar4 != null) {
                        observableInt = cVar4.t;
                    } else {
                        observableInt = null;
                    }
                    gVar3 = gVar2;
                    R(7, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j17 & 1540) != 0) {
                        if (cVar4 != null) {
                            z30 = cVar4.f39228c;
                        } else {
                            z30 = false;
                        }
                        if ((j17 & 9732) != 0) {
                            if (z30) {
                                j17 |= 268435456;
                            } else {
                                j17 |= 134217728;
                            }
                        }
                        z8 = !z30;
                        if ((j17 & 1540) != 0) {
                            if (z30) {
                                j11 = 16384;
                            } else {
                                j11 = 8192;
                            }
                            j17 |= j11;
                        }
                        boolean z4111 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z4111;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        dVar = dVar2;
                        float f17 = f5;
                        i3 = i11;
                        spannableString = spannableString2;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        TextColor textColor18 = textColor5;
                        z4 = z30;
                        aVar = aVar3;
                        lVar = lVar3;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f17;
                        i2 = i8;
                        spanned = spanned2;
                        textColor = textColor18;
                    } else {
                        boolean z4112 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z4112;
                        aVar = aVar3;
                        lVar = lVar3;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        z8 = false;
                        dVar = dVar2;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f5;
                        i2 = i8;
                        i3 = i11;
                        spanned = spanned2;
                        spannableString = spannableString2;
                        textColor = textColor5;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        z4 = false;
                    }
                } else {
                    gVar3 = gVar2;
                }
                if ((j17 & 1540) != 0) {
                    if (cVar4 != null) {
                        z30 = cVar4.f39228c;
                    } else {
                        z30 = false;
                    }
                    if ((j17 & 9732) != 0) {
                        if (z30) {
                            j17 |= 268435456;
                        } else {
                            j17 |= 134217728;
                        }
                    }
                    z8 = !z30;
                    if ((j17 & 1540) != 0) {
                        if (z30) {
                            j11 = 16384;
                        } else {
                            j11 = 8192;
                        }
                        j17 |= j11;
                    }
                    boolean z4113 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z4113;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    dVar = dVar2;
                    float f18 = f5;
                    i3 = i11;
                    spannableString = spannableString2;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    TextColor textColor19 = textColor5;
                    z4 = z30;
                    aVar = aVar3;
                    lVar = lVar3;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f18;
                    i2 = i8;
                    spanned = spanned2;
                    textColor = textColor19;
                } else {
                    boolean z4114 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z4114;
                    aVar = aVar3;
                    lVar = lVar3;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    z8 = false;
                    dVar = dVar2;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f5;
                    i2 = i8;
                    i3 = i11;
                    spanned = spanned2;
                    spannableString = spannableString2;
                    textColor = textColor5;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    z4 = false;
                }
            } else {
                textColor7 = textColor6;
            }
            if ((j17 & j5) != 0) {
                if (cVar4 != null) {
                    mutableLiveData = cVar4.f39237l;
                } else {
                    mutableLiveData = null;
                }
                i10 = i9;
                O(6, mutableLiveData);
                if (mutableLiveData != null) {
                }
                if ((j17 & j4) != 0) {
                    if (cVar4 != null) {
                        observableInt = cVar4.t;
                    } else {
                        observableInt = null;
                    }
                    gVar3 = gVar2;
                    R(7, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j17 & 1540) != 0) {
                        if (cVar4 != null) {
                            z30 = cVar4.f39228c;
                        } else {
                            z30 = false;
                        }
                        if ((j17 & 9732) != 0) {
                            if (z30) {
                                j17 |= 268435456;
                            } else {
                                j17 |= 134217728;
                            }
                        }
                        z8 = !z30;
                        if ((j17 & 1540) != 0) {
                            if (z30) {
                                j11 = 16384;
                            } else {
                                j11 = 8192;
                            }
                            j17 |= j11;
                        }
                        boolean z4115 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z4115;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        dVar = dVar2;
                        float f19 = f5;
                        i3 = i11;
                        spannableString = spannableString2;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        TextColor textColor110 = textColor5;
                        z4 = z30;
                        aVar = aVar3;
                        lVar = lVar3;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f19;
                        i2 = i8;
                        spanned = spanned2;
                        textColor = textColor110;
                    } else {
                        boolean z4116 = z25;
                        str = str3;
                        cVar = cVar2;
                        z3 = z4116;
                        aVar = aVar3;
                        lVar = lVar3;
                        z9 = z27;
                        z10 = z28;
                        i4 = i10;
                        z8 = false;
                        dVar = dVar2;
                        j8 = j17;
                        str2 = str4;
                        z = z24;
                        h1Var = h1Var2;
                        z2 = z22;
                        themeColorMode = themeColorMode3;
                        textColor2 = textColor7;
                        i5 = i6;
                        z7 = z29;
                        f2 = f4;
                        z6 = z23;
                        z5 = z26;
                        f3 = f5;
                        i2 = i8;
                        i3 = i11;
                        spanned = spanned2;
                        spannableString = spannableString2;
                        textColor = textColor5;
                        textColor3 = textColor4;
                        gVar = gVar3;
                        z4 = false;
                    }
                } else {
                    gVar3 = gVar2;
                }
                if ((j17 & 1540) != 0) {
                    if (cVar4 != null) {
                        z30 = cVar4.f39228c;
                    } else {
                        z30 = false;
                    }
                    if ((j17 & 9732) != 0) {
                        if (z30) {
                            j17 |= 268435456;
                        } else {
                            j17 |= 134217728;
                        }
                    }
                    z8 = !z30;
                    if ((j17 & 1540) != 0) {
                        if (z30) {
                            j11 = 16384;
                        } else {
                            j11 = 8192;
                        }
                        j17 |= j11;
                    }
                    boolean z4117 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z4117;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    dVar = dVar2;
                    float f110 = f5;
                    i3 = i11;
                    spannableString = spannableString2;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    TextColor textColor111 = textColor5;
                    z4 = z30;
                    aVar = aVar3;
                    lVar = lVar3;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f110;
                    i2 = i8;
                    spanned = spanned2;
                    textColor = textColor111;
                } else {
                    boolean z4118 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z4118;
                    aVar = aVar3;
                    lVar = lVar3;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    z8 = false;
                    dVar = dVar2;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f5;
                    i2 = i8;
                    i3 = i11;
                    spanned = spanned2;
                    spannableString = spannableString2;
                    textColor = textColor5;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    z4 = false;
                }
            } else {
                i10 = i9;
            }
            if ((j17 & j4) != 0) {
                if (cVar4 != null) {
                    observableInt = cVar4.t;
                } else {
                    observableInt = null;
                }
                gVar3 = gVar2;
                R(7, observableInt);
                if (observableInt != null) {
                }
                if ((j17 & 1540) != 0) {
                    if (cVar4 != null) {
                        z30 = cVar4.f39228c;
                    } else {
                        z30 = false;
                    }
                    if ((j17 & 9732) != 0) {
                        if (z30) {
                            j17 |= 268435456;
                        } else {
                            j17 |= 134217728;
                        }
                    }
                    z8 = !z30;
                    if ((j17 & 1540) != 0) {
                        if (z30) {
                            j11 = 16384;
                        } else {
                            j11 = 8192;
                        }
                        j17 |= j11;
                    }
                    boolean z4119 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z4119;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    dVar = dVar2;
                    float f111 = f5;
                    i3 = i11;
                    spannableString = spannableString2;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    TextColor textColor112 = textColor5;
                    z4 = z30;
                    aVar = aVar3;
                    lVar = lVar3;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f111;
                    i2 = i8;
                    spanned = spanned2;
                    textColor = textColor112;
                } else {
                    boolean z41110 = z25;
                    str = str3;
                    cVar = cVar2;
                    z3 = z41110;
                    aVar = aVar3;
                    lVar = lVar3;
                    z9 = z27;
                    z10 = z28;
                    i4 = i10;
                    z8 = false;
                    dVar = dVar2;
                    j8 = j17;
                    str2 = str4;
                    z = z24;
                    h1Var = h1Var2;
                    z2 = z22;
                    themeColorMode = themeColorMode3;
                    textColor2 = textColor7;
                    i5 = i6;
                    z7 = z29;
                    f2 = f4;
                    z6 = z23;
                    z5 = z26;
                    f3 = f5;
                    i2 = i8;
                    i3 = i11;
                    spanned = spanned2;
                    spannableString = spannableString2;
                    textColor = textColor5;
                    textColor3 = textColor4;
                    gVar = gVar3;
                    z4 = false;
                }
            } else {
                gVar3 = gVar2;
            }
            if ((j17 & 1540) != 0) {
                if (cVar4 != null) {
                    z30 = cVar4.f39228c;
                } else {
                    z30 = false;
                }
                if ((j17 & 9732) != 0) {
                    if (z30) {
                        j17 |= 268435456;
                    } else {
                        j17 |= 134217728;
                    }
                }
                z8 = !z30;
                if ((j17 & 1540) != 0) {
                    if (z30) {
                        j11 = 16384;
                    } else {
                        j11 = 8192;
                    }
                    j17 |= j11;
                }
                boolean z41111 = z25;
                str = str3;
                cVar = cVar2;
                z3 = z41111;
                z9 = z27;
                z10 = z28;
                i4 = i10;
                dVar = dVar2;
                float f112 = f5;
                i3 = i11;
                spannableString = spannableString2;
                textColor3 = textColor4;
                gVar = gVar3;
                TextColor textColor113 = textColor5;
                z4 = z30;
                aVar = aVar3;
                lVar = lVar3;
                j8 = j17;
                str2 = str4;
                z = z24;
                h1Var = h1Var2;
                z2 = z22;
                themeColorMode = themeColorMode3;
                textColor2 = textColor7;
                i5 = i6;
                z7 = z29;
                f2 = f4;
                z6 = z23;
                z5 = z26;
                f3 = f112;
                i2 = i8;
                spanned = spanned2;
                textColor = textColor113;
            } else {
                boolean z41112 = z25;
                str = str3;
                cVar = cVar2;
                z3 = z41112;
                aVar = aVar3;
                lVar = lVar3;
                z9 = z27;
                z10 = z28;
                i4 = i10;
                z8 = false;
                dVar = dVar2;
                j8 = j17;
                str2 = str4;
                z = z24;
                h1Var = h1Var2;
                z2 = z22;
                themeColorMode = themeColorMode3;
                textColor2 = textColor7;
                i5 = i6;
                z7 = z29;
                f2 = f4;
                z6 = z23;
                z5 = z26;
                f3 = f5;
                i2 = i8;
                i3 = i11;
                spanned = spanned2;
                spannableString = spannableString2;
                textColor = textColor5;
                textColor3 = textColor4;
                gVar = gVar3;
                z4 = false;
            }
        } else {
            j3 = 268435456;
            j4 = 1664;
            j5 = 1600;
            j6 = 1568;
            j7 = 1552;
            j8 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            spannableString = null;
            aVar = null;
            textColor = null;
            textColor2 = null;
            cVar = null;
            textColor3 = null;
            lVar = null;
            aVar2 = null;
            z = false;
            z2 = false;
            z3 = false;
            str = null;
            z4 = false;
            i2 = 0;
            i3 = 0;
            spanned = null;
            i4 = 0;
            i5 = 0;
            gVar = null;
            themeColorMode = null;
            dVar = null;
            z5 = false;
            z6 = false;
            str2 = null;
            h1Var = null;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
        }
        int i13 = (j8 & FileUtils.ONE_KB) != 0 ? f.textAppearanceHeader4 : 0;
        if ((j8 & j3) != 0) {
            z11 = !(cVar4 != null ? cVar4.f39229d : false);
        } else {
            z11 = false;
        }
        long j18 = j8 & 1536;
        if (j18 != 0) {
            z13 = z2 ? z7 : false;
            if (!z3) {
                z7 = false;
            }
            if (j18 != 0) {
                j8 = z13 ? j8 | 5242880 : j8 | 2621440;
            }
            z12 = z7;
        } else {
            z12 = false;
            z13 = false;
        }
        long j19 = j8 & 9732;
        if (j19 != 0) {
            if (!z4) {
                z11 = false;
            }
            if (j19 != 0) {
                j8 = z11 ? j8 | 65536 : j8 | 32768;
            }
        } else {
            z11 = false;
        }
        if ((j8 & 5308416) != 0) {
            if ((j8 & 5242880) != 0) {
                lVar2 = lVar;
                z20 = cVar4 != null ? cVar4.v : false;
                z16 = (j8 & FileUtils.ONE_MB) != 0 ? !z20 : false;
                if ((j8 & 65536) != 0) {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.w;
                    } else {
                        observableBoolean = null;
                    }
                    z21 = z20;
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z14 = observableBoolean.b;
                        z15 = z21;
                    }
                } else {
                    z21 = z20;
                }
                z15 = z21;
                z14 = false;
            } else {
                lVar2 = lVar;
                z20 = false;
            }
            if ((j8 & 65536) != 0) {
                if (cVar4 != null) {
                    observableBoolean = cVar4.w;
                } else {
                    observableBoolean = null;
                }
                z21 = z20;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z14 = observableBoolean.b;
                    z15 = z21;
                }
            } else {
                z21 = z20;
            }
            z15 = z21;
            z14 = false;
        } else {
            lVar2 = lVar;
            z14 = false;
            z15 = false;
            z16 = false;
        }
        if ((j8 & 9732) != 0) {
            if (!z11) {
                z14 = false;
            }
            if ((j8 & 1540) != 0) {
                z15 = z15;
                z17 = z8 ? true : z14;
            }
            j9 = j8 & 1536;
            if (j9 != 0) {
                if (!z13) {
                    z16 = false;
                }
                if (!z13) {
                    z15 = false;
                }
                z19 = z15;
                z18 = z16;
            } else {
                z18 = false;
                z19 = false;
            }
            if ((j8 & j7) != 0) {
                this.w.setTextColor(textColor2);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.o0(this.w, aVar);
                com.facebook.appevents.c.z0(this.x, z18);
                com.facebook.appevents.c.z0(this.y, z19);
                this.z.setTextColor(textColor);
                com.facebook.appevents.c.z0(this.z, z);
                this.z.setExpandMoreClickListener(cVar);
                dlsCustomEllipsisTextView = this.z;
                dlsCustomEllipsisTextView.getClass();
                dlsCustomEllipsisTextView.setOriginalText(spannableString);
                dlsCustomEllipsisTextView.setText(spannableString);
                if (com.bumptech.glide.d.a0(spannableString)) {
                    dlsCustomEllipsisTextView.setNumberOfLines(0);
                }
                com.facebook.appevents.c.z0(this.B, z);
                com.facebook.appevents.c.o0(this.B, aVar2);
                m.j0(this.C, f2);
                com.facebook.appevents.c.z0(this.C, z12);
                this.D.setTextColor(textColor3);
                m.j0(this.D, f3);
                com.facebook.appevents.c.z0(this.D, z2);
                com.bumptech.glide.d.y0(this.F, str);
                appCompatEditText = this.F;
                boolValueOf = Boolean.valueOf(z3);
                bool = Boolean.TRUE;
                if (boolValueOf.equals(bool) && appCompatEditText != null) {
                    appCompatEditText.setOnFocusChangeListener(new in.swiggy.android.customisationsheets.utils.a());
                }
                appCompatEditText2 = this.F;
                if (Boolean.valueOf(z5).equals(bool) && appCompatEditText2 != null) {
                    appCompatEditText2.requestFocus();
                }
                appCompatEditText3 = this.F;
                if (z3 != 0 && lVar2 != null && appCompatEditText3 != null) {
                    appCompatEditText3.addTextChangedListener(lVar2);
                }
                com.facebook.appevents.c.z0(this.G, z3);
                com.bumptech.glide.d.y0(this.I, str2);
                com.facebook.appevents.c.z0(this.I, z10);
                com.facebook.appevents.c.z0(this.J, z6);
            }
            if ((j8 & 1540) != 0) {
                com.facebook.appevents.c.z0(this.w, z14);
                com.facebook.appevents.c.z0(this.A, z17);
            }
            if ((j8 & 1538) != 0) {
                ComposeView composeView = this.x;
                composeView.getClass();
                dVar.getClass();
                h1Var.getClass();
                composeView.setViewCompositionStrategy(n2.f8101a);
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.customisationsheets.sheets.ui.a(themeColorMode, dVar, z9, h1Var), true, 2133543889));
            }
            if ((j8 & j5) != 0) {
                this.y.setDataModel(gVar);
            }
            if ((j8 & 1537) != 0) {
                this.y.B(i5);
            }
            if ((j8 & FileUtils.ONE_KB) != 0) {
                this.z.setIsNewUI(true);
                in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.F, i13);
            }
            if ((j8 & j6) != 0) {
                this.z.setExpansionMode(i4);
            }
            if ((j8 & 1792) != 0) {
                com.bumptech.glide.d.y0(this.D, spanned);
            }
            if ((j8 & j4) != 0) {
                m.d0(this.H, i3);
            }
            if ((j8 & 1544) != 0) {
                com.facebook.appevents.c.i0(this.J, i2);
            }
        }
        z14 = false;
        z17 = false;
        j9 = j8 & 1536;
        if (j9 != 0) {
            if (!z13) {
                z16 = false;
            }
            if (!z13) {
                z15 = false;
            }
            z19 = z15;
            z18 = z16;
        } else {
            z18 = false;
            z19 = false;
        }
        if ((j8 & j7) != 0) {
            this.w.setTextColor(textColor2);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.o0(this.w, aVar);
            com.facebook.appevents.c.z0(this.x, z18);
            com.facebook.appevents.c.z0(this.y, z19);
            this.z.setTextColor(textColor);
            com.facebook.appevents.c.z0(this.z, z);
            this.z.setExpandMoreClickListener(cVar);
            dlsCustomEllipsisTextView = this.z;
            dlsCustomEllipsisTextView.getClass();
            dlsCustomEllipsisTextView.setOriginalText(spannableString);
            dlsCustomEllipsisTextView.setText(spannableString);
            if (com.bumptech.glide.d.a0(spannableString)) {
                dlsCustomEllipsisTextView.setNumberOfLines(0);
            }
            com.facebook.appevents.c.z0(this.B, z);
            com.facebook.appevents.c.o0(this.B, aVar2);
            m.j0(this.C, f2);
            com.facebook.appevents.c.z0(this.C, z12);
            this.D.setTextColor(textColor3);
            m.j0(this.D, f3);
            com.facebook.appevents.c.z0(this.D, z2);
            com.bumptech.glide.d.y0(this.F, str);
            appCompatEditText = this.F;
            boolValueOf = Boolean.valueOf(z3);
            bool = Boolean.TRUE;
            if (boolValueOf.equals(bool)) {
                appCompatEditText.setOnFocusChangeListener(new in.swiggy.android.customisationsheets.utils.a());
            }
            appCompatEditText2 = this.F;
            if (Boolean.valueOf(z5).equals(bool)) {
                appCompatEditText2.requestFocus();
            }
            appCompatEditText3 = this.F;
            if (z3 != 0) {
                appCompatEditText3.addTextChangedListener(lVar2);
            }
            com.facebook.appevents.c.z0(this.G, z3);
            com.bumptech.glide.d.y0(this.I, str2);
            com.facebook.appevents.c.z0(this.I, z10);
            com.facebook.appevents.c.z0(this.J, z6);
        }
        if ((j8 & 1540) != 0) {
            com.facebook.appevents.c.z0(this.w, z14);
            com.facebook.appevents.c.z0(this.A, z17);
        }
        if ((j8 & 1538) != 0) {
            ComposeView composeView2 = this.x;
            composeView2.getClass();
            dVar.getClass();
            h1Var.getClass();
            composeView2.setViewCompositionStrategy(n2.f8101a);
            composeView2.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.customisationsheets.sheets.ui.a(themeColorMode, dVar, z9, h1Var), true, 2133543889));
        }
        if ((j8 & j5) != 0) {
            this.y.setDataModel(gVar);
        }
        if ((j8 & 1537) != 0) {
            this.y.B(i5);
        }
        if ((j8 & FileUtils.ONE_KB) != 0) {
            this.z.setIsNewUI(true);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.F, i13);
        }
        if ((j8 & j6) != 0) {
            this.z.setExpansionMode(i4);
        }
        if ((j8 & 1792) != 0) {
            com.bumptech.glide.d.y0(this.D, spanned);
        }
        if ((j8 & j4) != 0) {
            m.d0(this.H, i3);
        }
        if ((j8 & 1544) != 0) {
            com.facebook.appevents.c.i0(this.J, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = FileUtils.ONE_KB;
        }
        C();
    }
}
