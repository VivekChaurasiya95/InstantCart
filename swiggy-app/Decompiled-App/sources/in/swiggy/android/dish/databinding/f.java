package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends androidx.databinding.z {
    public static final androidx.work.impl.model.z M;
    public static final SparseIntArray N;
    public final LinearLayout A;
    public final MaterialCardView B;
    public final DlsStrikethroughTextView C;
    public final DlsTextView D;
    public final ConstraintLayout E;
    public final AppCompatImageView F;
    public final DlsTextView G;
    public final AppCompatImageView H;
    public in.swiggy.android.dish.dishviewmodels.p0 I;
    public final UnavailableItemButton J;
    public e K;
    public long L;
    public final AddItemButton w;
    public final g x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(16);
        M = zVar;
        zVar.Q(2, new String[]{"combo_item_image_layout"}, new int[]{13}, new int[]{in.swiggy.android.dish.h.combo_item_image_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.item_chevron_icon, 14);
        sparseIntArray.put(in.swiggy.android.dish.g.add_to_cart, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, M, N);
        AddItemButton addItemButton = (AddItemButton) objArrX[11];
        g gVar2 = (g) objArrX[13];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        LinearLayout linearLayout = (LinearLayout) objArrX[9];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[2];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[10];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[8];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[3];
        this.w = addItemButton;
        this.x = gVar2;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.A = linearLayout;
        this.B = materialCardView;
        this.C = dlsStrikethroughTextView;
        this.D = dlsTextView3;
        this.E = constraintLayout;
        this.F = appCompatImageView;
        this.G = dlsTextView4;
        this.H = appCompatImageView2;
        this.L = -1L;
        addItemButton.setTag(null);
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
        materialCardView.setTag(null);
        materialCardView2.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        dlsTextView3.setTag(null);
        constraintLayout.setTag(null);
        UnavailableItemButton unavailableItemButton = (UnavailableItemButton) objArrX[12];
        this.J = unavailableItemButton;
        unavailableItemButton.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView4.setTag(null);
        appCompatImageView2.setTag(null);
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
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
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.dish.dishviewmodels.p0) obj;
        synchronized (this) {
            this.L |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0190  */
    /* JADX WARN: Code duplicated, block: B:103:0x0195  */
    /* JADX WARN: Code duplicated, block: B:106:0x019e  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01af  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111  */
    /* JADX WARN: Code duplicated, block: B:62:0x011a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    /* JADX WARN: Code duplicated, block: B:73:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0142  */
    /* JADX WARN: Code duplicated, block: B:78:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x014e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0153  */
    /* JADX WARN: Code duplicated, block: B:84:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX WARN: Code duplicated, block: B:89:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x016f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:95:0x017d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        Spanned spanned;
        in.swiggy.android.dish.dishviewmodels.l0 l0Var;
        String str;
        in.swiggy.android.dls.addbutton.f fVar;
        e eVar;
        String str2;
        String str3;
        String str4;
        Drawable drawable;
        String str5;
        float f2;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        long j8;
        String str6;
        String str7;
        int i3;
        String str8;
        in.swiggy.android.dish.dishviewmodels.l0 l0Var2;
        e eVar2;
        String str9;
        String str10;
        String str11;
        boolean zBooleanValue;
        long j9;
        int i4;
        int i5;
        boolean z8;
        boolean z9;
        Spanned spanned2;
        Spanned spanned3;
        String str12;
        String str13;
        Drawable drawable2;
        Drawable drawable3;
        String str14;
        String str15;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.dish.dishviewmodels.l0 l0VarT3;
        Resources resources;
        int i6;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.p0 p0Var = this.I;
        long j10 = 2046 & j2;
        String str16 = null;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j10 != 0) {
            long j11 = j2 & 1536;
            j3 = 1792;
            if (j11 != 0) {
                if (p0Var != null) {
                    eVar2 = this.K;
                    if (eVar2 == null) {
                        eVar2 = new e(0);
                        this.K = eVar2;
                    }
                    eVar2.b = p0Var;
                    str8 = p0Var.E;
                    j4 = 1664;
                    z4 = p0Var.L;
                    z5 = p0Var.F;
                    l0VarT3 = p0Var.T3();
                    j5 = 1600;
                    str9 = p0Var.B;
                    zBooleanValue = ((Boolean) p0Var.J.getF87262a()).booleanValue();
                    j6 = 1568;
                    fVar = (in.swiggy.android.dls.addbutton.f) p0Var.T.getF87262a();
                    str10 = p0Var.M;
                    j7 = 1552;
                    str11 = p0Var.I;
                    z = p0Var.N;
                } else {
                    j4 = 1664;
                    j5 = 1600;
                    j6 = 1568;
                    j7 = 1552;
                    str8 = null;
                    eVar2 = null;
                    str9 = null;
                    fVar = null;
                    str10 = null;
                    str11 = null;
                    l0VarT3 = null;
                    z = false;
                    z4 = false;
                    z5 = false;
                    zBooleanValue = false;
                }
                if (j11 != 0) {
                    j2 |= z4 ? 4096L : 2048L;
                }
                AppCompatImageView appCompatImageView = this.H;
                if (z4) {
                    resources = appCompatImageView.getResources();
                    i3 = 1;
                    i6 = in.swiggy.android.dls.h.spacing_small;
                } else {
                    i3 = 1;
                    resources = appCompatImageView.getResources();
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                float dimension = resources.getDimension(i6);
                z3 = !(str11 != null ? str11.isEmpty() : false);
                in.swiggy.android.dish.dishviewmodels.l0 l0Var3 = l0VarT3;
                f3 = dimension;
                l0Var2 = l0Var3;
            } else {
                j4 = 1664;
                j5 = 1600;
                j6 = 1568;
                j7 = 1552;
                i3 = 1;
                str8 = null;
                l0Var2 = null;
                eVar2 = null;
                str9 = null;
                fVar = null;
                str10 = null;
                str11 = null;
                z = false;
                z3 = false;
                z4 = false;
                z5 = false;
                zBooleanValue = false;
            }
            if ((j2 & 1538) != 0) {
                j9 = j2;
                ObservableInt observableInt = p0Var != null ? p0Var.x : null;
                R(i3, observableInt);
                i4 = observableInt != null ? observableInt.b : 0;
                if ((j9 & 1540) != 0) {
                    if (p0Var != null) {
                        observableBoolean2 = p0Var.P;
                    } else {
                        observableBoolean2 = null;
                    }
                    i5 = i4;
                    R(2, observableBoolean2);
                    z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                    if ((j9 & 1544) != 0) {
                        if (p0Var != null) {
                            observableField5 = p0Var.D;
                        } else {
                            observableField5 = null;
                        }
                        z9 = z8;
                        R(3, observableField5);
                        if (observableField5 != null) {
                            spanned2 = (Spanned) observableField5.e();
                        }
                        if ((j9 & j7) != 0) {
                            if (p0Var != null) {
                                observableField4 = p0Var.v;
                            } else {
                                observableField4 = null;
                            }
                            spanned3 = spanned2;
                            R(4, observableField4);
                            if (observableField4 != null) {
                                str12 = (String) observableField4.e();
                            }
                            if ((j9 & j6) != 0) {
                                if (p0Var != null) {
                                    observableField3 = p0Var.u;
                                } else {
                                    observableField3 = null;
                                }
                                str13 = str12;
                                R(5, observableField3);
                                if (observableField3 != null) {
                                    drawable2 = (Drawable) observableField3.e();
                                }
                                if ((j9 & j5) != 0) {
                                    if (p0Var != null) {
                                        observableField2 = p0Var.z;
                                    } else {
                                        observableField2 = null;
                                    }
                                    drawable3 = drawable2;
                                    R(6, observableField2);
                                    if (observableField2 != null) {
                                        str14 = (String) observableField2.e();
                                    }
                                    if ((j9 & j4) != 0) {
                                        if (p0Var != null) {
                                            observableBoolean = p0Var.O;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        str15 = str14;
                                        R(7, observableBoolean);
                                        boolean z10 = observableBoolean != null ? observableBoolean.b : false;
                                        if ((j9 & 1792) != 0) {
                                            if (p0Var != null) {
                                                observableField = p0Var.w;
                                            } else {
                                                observableField = null;
                                            }
                                            R(8, observableField);
                                            if (observableField != null) {
                                                str16 = (String) observableField.e();
                                            }
                                        }
                                        str6 = str10;
                                        str7 = str11;
                                        i2 = i5;
                                        str5 = str13;
                                        drawable = drawable3;
                                        str4 = str15;
                                        str2 = str8;
                                        eVar = eVar2;
                                        z2 = zBooleanValue;
                                        z7 = z10;
                                        z6 = z9;
                                        spanned = spanned3;
                                        str = str9;
                                        l0Var = l0Var2;
                                        f2 = f3;
                                        long j12 = j9;
                                        str3 = str16;
                                        j8 = j12;
                                    } else {
                                        str15 = str14;
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j13 = j9;
                                    str3 = str16;
                                    j8 = j13;
                                } else {
                                    drawable3 = drawable2;
                                }
                                str14 = null;
                                if ((j9 & j4) != 0) {
                                    if (p0Var != null) {
                                        observableBoolean = p0Var.O;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str15 = str14;
                                    R(7, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j14 = j9;
                                    str3 = str16;
                                    j8 = j14;
                                } else {
                                    str15 = str14;
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j15 = j9;
                                str3 = str16;
                                j8 = j15;
                            } else {
                                str13 = str12;
                            }
                            drawable2 = null;
                            if ((j9 & j5) != 0) {
                                if (p0Var != null) {
                                    observableField2 = p0Var.z;
                                } else {
                                    observableField2 = null;
                                }
                                drawable3 = drawable2;
                                R(6, observableField2);
                                if (observableField2 != null) {
                                    str14 = (String) observableField2.e();
                                }
                                if ((j9 & j4) != 0) {
                                    if (p0Var != null) {
                                        observableBoolean = p0Var.O;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str15 = str14;
                                    R(7, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j16 = j9;
                                    str3 = str16;
                                    j8 = j16;
                                } else {
                                    str15 = str14;
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j17 = j9;
                                str3 = str16;
                                j8 = j17;
                            } else {
                                drawable3 = drawable2;
                            }
                            str14 = null;
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j18 = j9;
                                str3 = str16;
                                j8 = j18;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j19 = j9;
                            str3 = str16;
                            j8 = j19;
                        } else {
                            spanned3 = spanned2;
                        }
                        str12 = null;
                        if ((j9 & j6) != 0) {
                            if (p0Var != null) {
                                observableField3 = p0Var.u;
                            } else {
                                observableField3 = null;
                            }
                            str13 = str12;
                            R(5, observableField3);
                            if (observableField3 != null) {
                                drawable2 = (Drawable) observableField3.e();
                            }
                            if ((j9 & j5) != 0) {
                                if (p0Var != null) {
                                    observableField2 = p0Var.z;
                                } else {
                                    observableField2 = null;
                                }
                                drawable3 = drawable2;
                                R(6, observableField2);
                                if (observableField2 != null) {
                                    str14 = (String) observableField2.e();
                                }
                                if ((j9 & j4) != 0) {
                                    if (p0Var != null) {
                                        observableBoolean = p0Var.O;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str15 = str14;
                                    R(7, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j110 = j9;
                                    str3 = str16;
                                    j8 = j110;
                                } else {
                                    str15 = str14;
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j111 = j9;
                                str3 = str16;
                                j8 = j111;
                            } else {
                                drawable3 = drawable2;
                            }
                            str14 = null;
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j112 = j9;
                                str3 = str16;
                                j8 = j112;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j113 = j9;
                            str3 = str16;
                            j8 = j113;
                        } else {
                            str13 = str12;
                        }
                        drawable2 = null;
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j114 = j9;
                                str3 = str16;
                                j8 = j114;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j115 = j9;
                            str3 = str16;
                            j8 = j115;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j116 = j9;
                            str3 = str16;
                            j8 = j116;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j117 = j9;
                        str3 = str16;
                        j8 = j117;
                    } else {
                        z9 = z8;
                    }
                    spanned2 = null;
                    if ((j9 & j7) != 0) {
                        if (p0Var != null) {
                            observableField4 = p0Var.v;
                        } else {
                            observableField4 = null;
                        }
                        spanned3 = spanned2;
                        R(4, observableField4);
                        if (observableField4 != null) {
                            str12 = (String) observableField4.e();
                        }
                        if ((j9 & j6) != 0) {
                            if (p0Var != null) {
                                observableField3 = p0Var.u;
                            } else {
                                observableField3 = null;
                            }
                            str13 = str12;
                            R(5, observableField3);
                            if (observableField3 != null) {
                                drawable2 = (Drawable) observableField3.e();
                            }
                            if ((j9 & j5) != 0) {
                                if (p0Var != null) {
                                    observableField2 = p0Var.z;
                                } else {
                                    observableField2 = null;
                                }
                                drawable3 = drawable2;
                                R(6, observableField2);
                                if (observableField2 != null) {
                                    str14 = (String) observableField2.e();
                                }
                                if ((j9 & j4) != 0) {
                                    if (p0Var != null) {
                                        observableBoolean = p0Var.O;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str15 = str14;
                                    R(7, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j118 = j9;
                                    str3 = str16;
                                    j8 = j118;
                                } else {
                                    str15 = str14;
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j119 = j9;
                                str3 = str16;
                                j8 = j119;
                            } else {
                                drawable3 = drawable2;
                            }
                            str14 = null;
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j1110 = j9;
                                str3 = str16;
                                j8 = j1110;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111 = j9;
                            str3 = str16;
                            j8 = j1111;
                        } else {
                            str13 = str12;
                        }
                        drawable2 = null;
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j1112 = j9;
                                str3 = str16;
                                j8 = j1112;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1113 = j9;
                            str3 = str16;
                            j8 = j1113;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1114 = j9;
                            str3 = str16;
                            j8 = j1114;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1115 = j9;
                        str3 = str16;
                        j8 = j1115;
                    } else {
                        spanned3 = spanned2;
                    }
                    str12 = null;
                    if ((j9 & j6) != 0) {
                        if (p0Var != null) {
                            observableField3 = p0Var.u;
                        } else {
                            observableField3 = null;
                        }
                        str13 = str12;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            drawable2 = (Drawable) observableField3.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j1116 = j9;
                                str3 = str16;
                                j8 = j1116;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1117 = j9;
                            str3 = str16;
                            j8 = j1117;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1118 = j9;
                            str3 = str16;
                            j8 = j1118;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1119 = j9;
                        str3 = str16;
                        j8 = j1119;
                    } else {
                        str13 = str12;
                    }
                    drawable2 = null;
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j11110 = j9;
                            str3 = str16;
                            j8 = j11110;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111 = j9;
                        str3 = str16;
                        j8 = j11111;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11112 = j9;
                        str3 = str16;
                        j8 = j11112;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11113 = j9;
                    str3 = str16;
                    j8 = j11113;
                } else {
                    i5 = i4;
                }
                if ((j9 & 1544) != 0) {
                    if (p0Var != null) {
                        observableField5 = p0Var.D;
                    } else {
                        observableField5 = null;
                    }
                    z9 = z8;
                    R(3, observableField5);
                    if (observableField5 != null) {
                        spanned2 = (Spanned) observableField5.e();
                    }
                    if ((j9 & j7) != 0) {
                        if (p0Var != null) {
                            observableField4 = p0Var.v;
                        } else {
                            observableField4 = null;
                        }
                        spanned3 = spanned2;
                        R(4, observableField4);
                        if (observableField4 != null) {
                            str12 = (String) observableField4.e();
                        }
                        if ((j9 & j6) != 0) {
                            if (p0Var != null) {
                                observableField3 = p0Var.u;
                            } else {
                                observableField3 = null;
                            }
                            str13 = str12;
                            R(5, observableField3);
                            if (observableField3 != null) {
                                drawable2 = (Drawable) observableField3.e();
                            }
                            if ((j9 & j5) != 0) {
                                if (p0Var != null) {
                                    observableField2 = p0Var.z;
                                } else {
                                    observableField2 = null;
                                }
                                drawable3 = drawable2;
                                R(6, observableField2);
                                if (observableField2 != null) {
                                    str14 = (String) observableField2.e();
                                }
                                if ((j9 & j4) != 0) {
                                    if (p0Var != null) {
                                        observableBoolean = p0Var.O;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str15 = str14;
                                    R(7, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j11114 = j9;
                                    str3 = str16;
                                    j8 = j11114;
                                } else {
                                    str15 = str14;
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j11115 = j9;
                                str3 = str16;
                                j8 = j11115;
                            } else {
                                drawable3 = drawable2;
                            }
                            str14 = null;
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j11116 = j9;
                                str3 = str16;
                                j8 = j11116;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j11117 = j9;
                            str3 = str16;
                            j8 = j11117;
                        } else {
                            str13 = str12;
                        }
                        drawable2 = null;
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j11118 = j9;
                                str3 = str16;
                                j8 = j11118;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j11119 = j9;
                            str3 = str16;
                            j8 = j11119;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111110 = j9;
                            str3 = str16;
                            j8 = j111110;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111 = j9;
                        str3 = str16;
                        j8 = j111111;
                    } else {
                        spanned3 = spanned2;
                    }
                    str12 = null;
                    if ((j9 & j6) != 0) {
                        if (p0Var != null) {
                            observableField3 = p0Var.u;
                        } else {
                            observableField3 = null;
                        }
                        str13 = str12;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            drawable2 = (Drawable) observableField3.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j111112 = j9;
                                str3 = str16;
                                j8 = j111112;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111113 = j9;
                            str3 = str16;
                            j8 = j111113;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111114 = j9;
                            str3 = str16;
                            j8 = j111114;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111115 = j9;
                        str3 = str16;
                        j8 = j111115;
                    } else {
                        str13 = str12;
                    }
                    drawable2 = null;
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111116 = j9;
                            str3 = str16;
                            j8 = j111116;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111117 = j9;
                        str3 = str16;
                        j8 = j111117;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111118 = j9;
                        str3 = str16;
                        j8 = j111118;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j111119 = j9;
                    str3 = str16;
                    j8 = j111119;
                } else {
                    z9 = z8;
                }
                spanned2 = null;
                if ((j9 & j7) != 0) {
                    if (p0Var != null) {
                        observableField4 = p0Var.v;
                    } else {
                        observableField4 = null;
                    }
                    spanned3 = spanned2;
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str12 = (String) observableField4.e();
                    }
                    if ((j9 & j6) != 0) {
                        if (p0Var != null) {
                            observableField3 = p0Var.u;
                        } else {
                            observableField3 = null;
                        }
                        str13 = str12;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            drawable2 = (Drawable) observableField3.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j1111110 = j9;
                                str3 = str16;
                                j8 = j1111110;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111111 = j9;
                            str3 = str16;
                            j8 = j1111111;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111112 = j9;
                            str3 = str16;
                            j8 = j1111112;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111113 = j9;
                        str3 = str16;
                        j8 = j1111113;
                    } else {
                        str13 = str12;
                    }
                    drawable2 = null;
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111114 = j9;
                            str3 = str16;
                            j8 = j1111114;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111115 = j9;
                        str3 = str16;
                        j8 = j1111115;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111116 = j9;
                        str3 = str16;
                        j8 = j1111116;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111117 = j9;
                    str3 = str16;
                    j8 = j1111117;
                } else {
                    spanned3 = spanned2;
                }
                str12 = null;
                if ((j9 & j6) != 0) {
                    if (p0Var != null) {
                        observableField3 = p0Var.u;
                    } else {
                        observableField3 = null;
                    }
                    str13 = str12;
                    R(5, observableField3);
                    if (observableField3 != null) {
                        drawable2 = (Drawable) observableField3.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111118 = j9;
                            str3 = str16;
                            j8 = j1111118;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111119 = j9;
                        str3 = str16;
                        j8 = j1111119;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111110 = j9;
                        str3 = str16;
                        j8 = j11111110;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111 = j9;
                    str3 = str16;
                    j8 = j11111111;
                } else {
                    str13 = str12;
                }
                drawable2 = null;
                if ((j9 & j5) != 0) {
                    if (p0Var != null) {
                        observableField2 = p0Var.z;
                    } else {
                        observableField2 = null;
                    }
                    drawable3 = drawable2;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str14 = (String) observableField2.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111112 = j9;
                        str3 = str16;
                        j8 = j11111112;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111113 = j9;
                    str3 = str16;
                    j8 = j11111113;
                } else {
                    drawable3 = drawable2;
                }
                str14 = null;
                if ((j9 & j4) != 0) {
                    if (p0Var != null) {
                        observableBoolean = p0Var.O;
                    } else {
                        observableBoolean = null;
                    }
                    str15 = str14;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111114 = j9;
                    str3 = str16;
                    j8 = j11111114;
                } else {
                    str15 = str14;
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j11111115 = j9;
                str3 = str16;
                j8 = j11111115;
            } else {
                j9 = j2;
            }
            if ((j9 & 1540) != 0) {
                if (p0Var != null) {
                    observableBoolean2 = p0Var.P;
                } else {
                    observableBoolean2 = null;
                }
                i5 = i4;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j9 & 1544) != 0) {
                    if (p0Var != null) {
                        observableField5 = p0Var.D;
                    } else {
                        observableField5 = null;
                    }
                    z9 = z8;
                    R(3, observableField5);
                    if (observableField5 != null) {
                        spanned2 = (Spanned) observableField5.e();
                    }
                    if ((j9 & j7) != 0) {
                        if (p0Var != null) {
                            observableField4 = p0Var.v;
                        } else {
                            observableField4 = null;
                        }
                        spanned3 = spanned2;
                        R(4, observableField4);
                        if (observableField4 != null) {
                            str12 = (String) observableField4.e();
                        }
                        if ((j9 & j6) != 0) {
                            if (p0Var != null) {
                                observableField3 = p0Var.u;
                            } else {
                                observableField3 = null;
                            }
                            str13 = str12;
                            R(5, observableField3);
                            if (observableField3 != null) {
                                drawable2 = (Drawable) observableField3.e();
                            }
                            if ((j9 & j5) != 0) {
                                if (p0Var != null) {
                                    observableField2 = p0Var.z;
                                } else {
                                    observableField2 = null;
                                }
                                drawable3 = drawable2;
                                R(6, observableField2);
                                if (observableField2 != null) {
                                    str14 = (String) observableField2.e();
                                }
                                if ((j9 & j4) != 0) {
                                    if (p0Var != null) {
                                        observableBoolean = p0Var.O;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    str15 = str14;
                                    R(7, observableBoolean);
                                    if (observableBoolean != null) {
                                    }
                                    if ((j9 & 1792) != 0) {
                                        if (p0Var != null) {
                                            observableField = p0Var.w;
                                        } else {
                                            observableField = null;
                                        }
                                        R(8, observableField);
                                        if (observableField != null) {
                                            str16 = (String) observableField.e();
                                        }
                                    }
                                    str6 = str10;
                                    str7 = str11;
                                    i2 = i5;
                                    str5 = str13;
                                    drawable = drawable3;
                                    str4 = str15;
                                    str2 = str8;
                                    eVar = eVar2;
                                    z2 = zBooleanValue;
                                    z7 = z10;
                                    z6 = z9;
                                    spanned = spanned3;
                                    str = str9;
                                    l0Var = l0Var2;
                                    f2 = f3;
                                    long j11111116 = j9;
                                    str3 = str16;
                                    j8 = j11111116;
                                } else {
                                    str15 = str14;
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j11111117 = j9;
                                str3 = str16;
                                j8 = j11111117;
                            } else {
                                drawable3 = drawable2;
                            }
                            str14 = null;
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j11111118 = j9;
                                str3 = str16;
                                j8 = j11111118;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j11111119 = j9;
                            str3 = str16;
                            j8 = j11111119;
                        } else {
                            str13 = str12;
                        }
                        drawable2 = null;
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j111111110 = j9;
                                str3 = str16;
                                j8 = j111111110;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111111 = j9;
                            str3 = str16;
                            j8 = j111111111;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111112 = j9;
                            str3 = str16;
                            j8 = j111111112;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111113 = j9;
                        str3 = str16;
                        j8 = j111111113;
                    } else {
                        spanned3 = spanned2;
                    }
                    str12 = null;
                    if ((j9 & j6) != 0) {
                        if (p0Var != null) {
                            observableField3 = p0Var.u;
                        } else {
                            observableField3 = null;
                        }
                        str13 = str12;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            drawable2 = (Drawable) observableField3.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j111111114 = j9;
                                str3 = str16;
                                j8 = j111111114;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111115 = j9;
                            str3 = str16;
                            j8 = j111111115;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111116 = j9;
                            str3 = str16;
                            j8 = j111111116;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111117 = j9;
                        str3 = str16;
                        j8 = j111111117;
                    } else {
                        str13 = str12;
                    }
                    drawable2 = null;
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111118 = j9;
                            str3 = str16;
                            j8 = j111111118;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111119 = j9;
                        str3 = str16;
                        j8 = j111111119;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111110 = j9;
                        str3 = str16;
                        j8 = j1111111110;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111111111 = j9;
                    str3 = str16;
                    j8 = j1111111111;
                } else {
                    z9 = z8;
                }
                spanned2 = null;
                if ((j9 & j7) != 0) {
                    if (p0Var != null) {
                        observableField4 = p0Var.v;
                    } else {
                        observableField4 = null;
                    }
                    spanned3 = spanned2;
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str12 = (String) observableField4.e();
                    }
                    if ((j9 & j6) != 0) {
                        if (p0Var != null) {
                            observableField3 = p0Var.u;
                        } else {
                            observableField3 = null;
                        }
                        str13 = str12;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            drawable2 = (Drawable) observableField3.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j1111111112 = j9;
                                str3 = str16;
                                j8 = j1111111112;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111111113 = j9;
                            str3 = str16;
                            j8 = j1111111113;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111111114 = j9;
                            str3 = str16;
                            j8 = j1111111114;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111115 = j9;
                        str3 = str16;
                        j8 = j1111111115;
                    } else {
                        str13 = str12;
                    }
                    drawable2 = null;
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111111116 = j9;
                            str3 = str16;
                            j8 = j1111111116;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111117 = j9;
                        str3 = str16;
                        j8 = j1111111117;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111118 = j9;
                        str3 = str16;
                        j8 = j1111111118;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111111119 = j9;
                    str3 = str16;
                    j8 = j1111111119;
                } else {
                    spanned3 = spanned2;
                }
                str12 = null;
                if ((j9 & j6) != 0) {
                    if (p0Var != null) {
                        observableField3 = p0Var.u;
                    } else {
                        observableField3 = null;
                    }
                    str13 = str12;
                    R(5, observableField3);
                    if (observableField3 != null) {
                        drawable2 = (Drawable) observableField3.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j11111111110 = j9;
                            str3 = str16;
                            j8 = j11111111110;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111111111 = j9;
                        str3 = str16;
                        j8 = j11111111111;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111111112 = j9;
                        str3 = str16;
                        j8 = j11111111112;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111113 = j9;
                    str3 = str16;
                    j8 = j11111111113;
                } else {
                    str13 = str12;
                }
                drawable2 = null;
                if ((j9 & j5) != 0) {
                    if (p0Var != null) {
                        observableField2 = p0Var.z;
                    } else {
                        observableField2 = null;
                    }
                    drawable3 = drawable2;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str14 = (String) observableField2.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111111114 = j9;
                        str3 = str16;
                        j8 = j11111111114;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111115 = j9;
                    str3 = str16;
                    j8 = j11111111115;
                } else {
                    drawable3 = drawable2;
                }
                str14 = null;
                if ((j9 & j4) != 0) {
                    if (p0Var != null) {
                        observableBoolean = p0Var.O;
                    } else {
                        observableBoolean = null;
                    }
                    str15 = str14;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111116 = j9;
                    str3 = str16;
                    j8 = j11111111116;
                } else {
                    str15 = str14;
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j11111111117 = j9;
                str3 = str16;
                j8 = j11111111117;
            } else {
                i5 = i4;
            }
            if ((j9 & 1544) != 0) {
                if (p0Var != null) {
                    observableField5 = p0Var.D;
                } else {
                    observableField5 = null;
                }
                z9 = z8;
                R(3, observableField5);
                if (observableField5 != null) {
                    spanned2 = (Spanned) observableField5.e();
                }
                if ((j9 & j7) != 0) {
                    if (p0Var != null) {
                        observableField4 = p0Var.v;
                    } else {
                        observableField4 = null;
                    }
                    spanned3 = spanned2;
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str12 = (String) observableField4.e();
                    }
                    if ((j9 & j6) != 0) {
                        if (p0Var != null) {
                            observableField3 = p0Var.u;
                        } else {
                            observableField3 = null;
                        }
                        str13 = str12;
                        R(5, observableField3);
                        if (observableField3 != null) {
                            drawable2 = (Drawable) observableField3.e();
                        }
                        if ((j9 & j5) != 0) {
                            if (p0Var != null) {
                                observableField2 = p0Var.z;
                            } else {
                                observableField2 = null;
                            }
                            drawable3 = drawable2;
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str14 = (String) observableField2.e();
                            }
                            if ((j9 & j4) != 0) {
                                if (p0Var != null) {
                                    observableBoolean = p0Var.O;
                                } else {
                                    observableBoolean = null;
                                }
                                str15 = str14;
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                }
                                if ((j9 & 1792) != 0) {
                                    if (p0Var != null) {
                                        observableField = p0Var.w;
                                    } else {
                                        observableField = null;
                                    }
                                    R(8, observableField);
                                    if (observableField != null) {
                                        str16 = (String) observableField.e();
                                    }
                                }
                                str6 = str10;
                                str7 = str11;
                                i2 = i5;
                                str5 = str13;
                                drawable = drawable3;
                                str4 = str15;
                                str2 = str8;
                                eVar = eVar2;
                                z2 = zBooleanValue;
                                z7 = z10;
                                z6 = z9;
                                spanned = spanned3;
                                str = str9;
                                l0Var = l0Var2;
                                f2 = f3;
                                long j11111111118 = j9;
                                str3 = str16;
                                j8 = j11111111118;
                            } else {
                                str15 = str14;
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j11111111119 = j9;
                            str3 = str16;
                            j8 = j11111111119;
                        } else {
                            drawable3 = drawable2;
                        }
                        str14 = null;
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111111110 = j9;
                            str3 = str16;
                            j8 = j111111111110;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111111111 = j9;
                        str3 = str16;
                        j8 = j111111111111;
                    } else {
                        str13 = str12;
                    }
                    drawable2 = null;
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111111112 = j9;
                            str3 = str16;
                            j8 = j111111111112;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111111113 = j9;
                        str3 = str16;
                        j8 = j111111111113;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111111114 = j9;
                        str3 = str16;
                        j8 = j111111111114;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j111111111115 = j9;
                    str3 = str16;
                    j8 = j111111111115;
                } else {
                    spanned3 = spanned2;
                }
                str12 = null;
                if ((j9 & j6) != 0) {
                    if (p0Var != null) {
                        observableField3 = p0Var.u;
                    } else {
                        observableField3 = null;
                    }
                    str13 = str12;
                    R(5, observableField3);
                    if (observableField3 != null) {
                        drawable2 = (Drawable) observableField3.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j111111111116 = j9;
                            str3 = str16;
                            j8 = j111111111116;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111111117 = j9;
                        str3 = str16;
                        j8 = j111111111117;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j111111111118 = j9;
                        str3 = str16;
                        j8 = j111111111118;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j111111111119 = j9;
                    str3 = str16;
                    j8 = j111111111119;
                } else {
                    str13 = str12;
                }
                drawable2 = null;
                if ((j9 & j5) != 0) {
                    if (p0Var != null) {
                        observableField2 = p0Var.z;
                    } else {
                        observableField2 = null;
                    }
                    drawable3 = drawable2;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str14 = (String) observableField2.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111111110 = j9;
                        str3 = str16;
                        j8 = j1111111111110;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111111111111 = j9;
                    str3 = str16;
                    j8 = j1111111111111;
                } else {
                    drawable3 = drawable2;
                }
                str14 = null;
                if ((j9 & j4) != 0) {
                    if (p0Var != null) {
                        observableBoolean = p0Var.O;
                    } else {
                        observableBoolean = null;
                    }
                    str15 = str14;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111111111112 = j9;
                    str3 = str16;
                    j8 = j1111111111112;
                } else {
                    str15 = str14;
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j1111111111113 = j9;
                str3 = str16;
                j8 = j1111111111113;
            } else {
                z9 = z8;
            }
            spanned2 = null;
            if ((j9 & j7) != 0) {
                if (p0Var != null) {
                    observableField4 = p0Var.v;
                } else {
                    observableField4 = null;
                }
                spanned3 = spanned2;
                R(4, observableField4);
                if (observableField4 != null) {
                    str12 = (String) observableField4.e();
                }
                if ((j9 & j6) != 0) {
                    if (p0Var != null) {
                        observableField3 = p0Var.u;
                    } else {
                        observableField3 = null;
                    }
                    str13 = str12;
                    R(5, observableField3);
                    if (observableField3 != null) {
                        drawable2 = (Drawable) observableField3.e();
                    }
                    if ((j9 & j5) != 0) {
                        if (p0Var != null) {
                            observableField2 = p0Var.z;
                        } else {
                            observableField2 = null;
                        }
                        drawable3 = drawable2;
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str14 = (String) observableField2.e();
                        }
                        if ((j9 & j4) != 0) {
                            if (p0Var != null) {
                                observableBoolean = p0Var.O;
                            } else {
                                observableBoolean = null;
                            }
                            str15 = str14;
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                            }
                            if ((j9 & 1792) != 0) {
                                if (p0Var != null) {
                                    observableField = p0Var.w;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    str16 = (String) observableField.e();
                                }
                            }
                            str6 = str10;
                            str7 = str11;
                            i2 = i5;
                            str5 = str13;
                            drawable = drawable3;
                            str4 = str15;
                            str2 = str8;
                            eVar = eVar2;
                            z2 = zBooleanValue;
                            z7 = z10;
                            z6 = z9;
                            spanned = spanned3;
                            str = str9;
                            l0Var = l0Var2;
                            f2 = f3;
                            long j1111111111114 = j9;
                            str3 = str16;
                            j8 = j1111111111114;
                        } else {
                            str15 = str14;
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111111115 = j9;
                        str3 = str16;
                        j8 = j1111111111115;
                    } else {
                        drawable3 = drawable2;
                    }
                    str14 = null;
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111111116 = j9;
                        str3 = str16;
                        j8 = j1111111111116;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111111111117 = j9;
                    str3 = str16;
                    j8 = j1111111111117;
                } else {
                    str13 = str12;
                }
                drawable2 = null;
                if ((j9 & j5) != 0) {
                    if (p0Var != null) {
                        observableField2 = p0Var.z;
                    } else {
                        observableField2 = null;
                    }
                    drawable3 = drawable2;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str14 = (String) observableField2.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j1111111111118 = j9;
                        str3 = str16;
                        j8 = j1111111111118;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j1111111111119 = j9;
                    str3 = str16;
                    j8 = j1111111111119;
                } else {
                    drawable3 = drawable2;
                }
                str14 = null;
                if ((j9 & j4) != 0) {
                    if (p0Var != null) {
                        observableBoolean = p0Var.O;
                    } else {
                        observableBoolean = null;
                    }
                    str15 = str14;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111111110 = j9;
                    str3 = str16;
                    j8 = j11111111111110;
                } else {
                    str15 = str14;
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j11111111111111 = j9;
                str3 = str16;
                j8 = j11111111111111;
            } else {
                spanned3 = spanned2;
            }
            str12 = null;
            if ((j9 & j6) != 0) {
                if (p0Var != null) {
                    observableField3 = p0Var.u;
                } else {
                    observableField3 = null;
                }
                str13 = str12;
                R(5, observableField3);
                if (observableField3 != null) {
                    drawable2 = (Drawable) observableField3.e();
                }
                if ((j9 & j5) != 0) {
                    if (p0Var != null) {
                        observableField2 = p0Var.z;
                    } else {
                        observableField2 = null;
                    }
                    drawable3 = drawable2;
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str14 = (String) observableField2.e();
                    }
                    if ((j9 & j4) != 0) {
                        if (p0Var != null) {
                            observableBoolean = p0Var.O;
                        } else {
                            observableBoolean = null;
                        }
                        str15 = str14;
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                        }
                        if ((j9 & 1792) != 0) {
                            if (p0Var != null) {
                                observableField = p0Var.w;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                str16 = (String) observableField.e();
                            }
                        }
                        str6 = str10;
                        str7 = str11;
                        i2 = i5;
                        str5 = str13;
                        drawable = drawable3;
                        str4 = str15;
                        str2 = str8;
                        eVar = eVar2;
                        z2 = zBooleanValue;
                        z7 = z10;
                        z6 = z9;
                        spanned = spanned3;
                        str = str9;
                        l0Var = l0Var2;
                        f2 = f3;
                        long j11111111111112 = j9;
                        str3 = str16;
                        j8 = j11111111111112;
                    } else {
                        str15 = str14;
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111111113 = j9;
                    str3 = str16;
                    j8 = j11111111111113;
                } else {
                    drawable3 = drawable2;
                }
                str14 = null;
                if ((j9 & j4) != 0) {
                    if (p0Var != null) {
                        observableBoolean = p0Var.O;
                    } else {
                        observableBoolean = null;
                    }
                    str15 = str14;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111111114 = j9;
                    str3 = str16;
                    j8 = j11111111111114;
                } else {
                    str15 = str14;
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j11111111111115 = j9;
                str3 = str16;
                j8 = j11111111111115;
            } else {
                str13 = str12;
            }
            drawable2 = null;
            if ((j9 & j5) != 0) {
                if (p0Var != null) {
                    observableField2 = p0Var.z;
                } else {
                    observableField2 = null;
                }
                drawable3 = drawable2;
                R(6, observableField2);
                if (observableField2 != null) {
                    str14 = (String) observableField2.e();
                }
                if ((j9 & j4) != 0) {
                    if (p0Var != null) {
                        observableBoolean = p0Var.O;
                    } else {
                        observableBoolean = null;
                    }
                    str15 = str14;
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    if ((j9 & 1792) != 0) {
                        if (p0Var != null) {
                            observableField = p0Var.w;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str16 = (String) observableField.e();
                        }
                    }
                    str6 = str10;
                    str7 = str11;
                    i2 = i5;
                    str5 = str13;
                    drawable = drawable3;
                    str4 = str15;
                    str2 = str8;
                    eVar = eVar2;
                    z2 = zBooleanValue;
                    z7 = z10;
                    z6 = z9;
                    spanned = spanned3;
                    str = str9;
                    l0Var = l0Var2;
                    f2 = f3;
                    long j11111111111116 = j9;
                    str3 = str16;
                    j8 = j11111111111116;
                } else {
                    str15 = str14;
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j11111111111117 = j9;
                str3 = str16;
                j8 = j11111111111117;
            } else {
                drawable3 = drawable2;
            }
            str14 = null;
            if ((j9 & j4) != 0) {
                if (p0Var != null) {
                    observableBoolean = p0Var.O;
                } else {
                    observableBoolean = null;
                }
                str15 = str14;
                R(7, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j9 & 1792) != 0) {
                    if (p0Var != null) {
                        observableField = p0Var.w;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str16 = (String) observableField.e();
                    }
                }
                str6 = str10;
                str7 = str11;
                i2 = i5;
                str5 = str13;
                drawable = drawable3;
                str4 = str15;
                str2 = str8;
                eVar = eVar2;
                z2 = zBooleanValue;
                z7 = z10;
                z6 = z9;
                spanned = spanned3;
                str = str9;
                l0Var = l0Var2;
                f2 = f3;
                long j11111111111118 = j9;
                str3 = str16;
                j8 = j11111111111118;
            } else {
                str15 = str14;
            }
            if ((j9 & 1792) != 0) {
                if (p0Var != null) {
                    observableField = p0Var.w;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    str16 = (String) observableField.e();
                }
            }
            str6 = str10;
            str7 = str11;
            i2 = i5;
            str5 = str13;
            drawable = drawable3;
            str4 = str15;
            str2 = str8;
            eVar = eVar2;
            z2 = zBooleanValue;
            z7 = z10;
            z6 = z9;
            spanned = spanned3;
            str = str9;
            l0Var = l0Var2;
            f2 = f3;
            long j11111111111119 = j9;
            str3 = str16;
            j8 = j11111111111119;
        } else {
            j3 = 1792;
            j4 = 1664;
            j5 = 1600;
            j6 = 1568;
            j7 = 1552;
            spanned = null;
            l0Var = null;
            str = null;
            fVar = null;
            eVar = null;
            str2 = null;
            str3 = null;
            str4 = null;
            drawable = null;
            str5 = null;
            f2 = 0.0f;
            i2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            j8 = j2;
            str6 = null;
            str7 = null;
        }
        if ((j8 & 1536) != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            this.w.setDataModel(fVar);
            this.x.Z(l0Var);
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.o0(this.A, eVar);
            com.facebook.appevents.c.z0(this.B, z4);
            com.bumptech.glide.d.y0(this.C, str2);
            com.facebook.appevents.c.z0(this.C, z5);
            com.facebook.appevents.c.z0(this.J, z);
            this.J.setLabel(str6);
            com.facebook.appevents.c.z0(this.F, z3);
            com.bumptech.glide.d.y0(this.G, str7);
            com.facebook.appevents.c.z0(this.G, z3);
            kotlin.jvm.internal.m.j0(this.H, f2);
        }
        if ((j8 & 1538) != 0) {
            this.w.o(i2);
        }
        if ((j8 & 1544) != 0) {
            com.bumptech.glide.d.y0(this.z, spanned);
        }
        if ((j8 & j3) != 0 && androidx.databinding.z.p >= 4) {
            this.z.setContentDescription(str3);
        }
        if ((j8 & j4) != 0) {
            com.facebook.appevents.c.z0(this.A, z7);
        }
        if ((j8 & j5) != 0) {
            com.bumptech.glide.d.y0(this.D, str4);
        }
        if ((j8 & 1540) != 0) {
            com.facebook.appevents.c.z0(this.E, z6);
        }
        if ((j8 & j6) != 0) {
            this.H.setImageDrawable(drawable);
        }
        if ((j8 & j7) != 0 && androidx.databinding.z.p >= 4) {
            this.H.setContentDescription(str5);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = FileUtils.ONE_KB;
        }
        this.x.t();
        C();
    }
}
