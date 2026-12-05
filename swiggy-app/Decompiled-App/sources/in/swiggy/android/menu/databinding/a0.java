package in.swiggy.android.menu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.header.MenuHeaderViewModelV5$BadgesPosition;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemRating;
import in.swiggy.dls.componentkit.menuitem.MenuHeaderRatingView;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import java.util.HashMap;
import kotlin.Lazy;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z X;
    public static final SparseIntArray Y;
    public final View A;
    public final AppCompatImageView B;
    public final View C;
    public final HorizontalMenuItemRating D;
    public final e0 E;
    public final t F;
    public final DlsTextView G;
    public final MenuHeaderRatingView H;
    public final ConstraintLayout I;
    public final DlsTextView J;
    public final b0 K;
    public final View L;
    public final View M;
    public final DlsIcon N;
    public final DlsTextView O;
    public final View P;
    public final View Q;
    public in.swiggy.android.menu.header.l0 R;
    public in.swiggy.android.menu.header.t S;
    public final ConstraintLayout T;
    public final DlsTextView U;
    public final in.swiggy.android.imshoppinglist.shoppingListV2.popup.g V;
    public long W;
    public final LinearLayout w;
    public final BadgeSlotView x;
    public final BadgeSlotView y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(24);
        X = zVar;
        zVar.Q(0, new String[]{"menu_header_rx_top_section"}, new int[]{20}, new int[]{in.swiggy.android.menu.f.menu_header_rx_top_section});
        zVar.Q(2, new String[]{"menu_nearest_outlet_banner", "menu_header_offers"}, new int[]{21, 22}, new int[]{in.swiggy.android.menu.f.menu_nearest_outlet_banner, in.swiggy.android.menu.f.menu_header_offers});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.top_space, 23);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(21, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 24, X, Y);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        BadgeSlotView badgeSlotView = (BadgeSlotView) objArrX[4];
        BadgeSlotView badgeSlotView2 = (BadgeSlotView) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[13];
        View view2 = (View) objArrX[19];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[17];
        View view3 = (View) objArrX[16];
        HorizontalMenuItemRating horizontalMenuItemRating = (HorizontalMenuItemRating) objArrX[6];
        e0 e0Var = (e0) objArrX[21];
        t tVar = (t) objArrX[22];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        MenuHeaderRatingView menuHeaderRatingView = (MenuHeaderRatingView) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[15];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        b0 b0Var = (b0) objArrX[20];
        View view4 = (View) objArrX[10];
        View view5 = (View) objArrX[7];
        DlsIcon dlsIcon = (DlsIcon) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        View view6 = (View) objArrX[12];
        View view7 = (View) objArrX[23];
        this.w = linearLayout;
        this.x = badgeSlotView;
        this.y = badgeSlotView2;
        this.z = appCompatImageView;
        this.A = view2;
        this.B = appCompatImageView2;
        this.C = view3;
        this.D = horizontalMenuItemRating;
        this.E = e0Var;
        this.F = tVar;
        this.G = dlsTextView;
        this.H = menuHeaderRatingView;
        this.I = constraintLayout;
        this.J = dlsTextView2;
        this.K = b0Var;
        this.L = view4;
        this.M = view5;
        this.N = dlsIcon;
        this.O = dlsTextView3;
        this.P = view6;
        this.Q = view7;
        this.W = -1L;
        linearLayout.setTag(null);
        badgeSlotView.setTag(null);
        badgeSlotView2.setTag(null);
        appCompatImageView.setTag(null);
        view2.setTag(null);
        appCompatImageView2.setTag(null);
        view3.setTag(null);
        horizontalMenuItemRating.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        this.T = constraintLayout2;
        constraintLayout2.setTag(null);
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[18];
        this.U = dlsTextView4;
        dlsTextView4.setTag(null);
        ((ConstraintLayout) objArrX[2]).setTag(null);
        if (e0Var != null) {
            e0Var.f10148k = this;
        }
        if (tVar != null) {
            tVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        menuHeaderRatingView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
        if (b0Var != null) {
            b0Var.f10148k = this;
        }
        view4.setTag(null);
        view5.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView3.setTag(null);
        view6.setTag(null);
        K(view);
        this.V = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, 11);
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
                    this.W |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.W |= FileUtils.ONE_MB;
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
        this.E.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.menu.header.l0) obj);
            return true;
        }
        if (43 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.t) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.t tVar) {
        this.S = tVar;
        synchronized (this) {
            this.W |= 4194304;
        }
        c(43);
        C();
    }

    public final void a0(in.swiggy.android.menu.header.l0 l0Var) {
        this.R = l0Var;
        synchronized (this) {
            this.W |= 2097152;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x0207  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0161  */
    /* JADX WARN: Code duplicated, block: B:73:0x0164  */
    /* JADX WARN: Code duplicated, block: B:75:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:81:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x017b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0180  */
    /* JADX WARN: Code duplicated, block: B:87:0x0188  */
    /* JADX WARN: Code duplicated, block: B:88:0x018f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x019a  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ab  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        long j6;
        in.swiggy.android.mxn.menu.c cVar;
        String str;
        in.swiggy.dls.componentkit.menuitem.z zVar;
        in.swiggy.dls.componentkit.menuitem.z zVar2;
        boolean z2;
        in.swiggy.android.menu.header.r rVar;
        int i2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        String str2;
        in.swiggy.android.menu.header.l lVar;
        String str3;
        String str4;
        boolean z5;
        boolean z6;
        boolean zBooleanValue;
        boolean z7;
        ObservableBoolean observableBoolean;
        boolean z8;
        in.swiggy.android.menu.header.k0 k0Var;
        Lazy lazy;
        boolean z9;
        boolean z10;
        in.swiggy.android.menu.header.t tVar;
        boolean z11;
        TextStyle textStyle;
        String str5;
        String str6;
        ObservableArrayList observableArrayList;
        int i5;
        boolean z12;
        IconColor iconColor;
        TextColor textColor;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        androidx.swiperefreshlayout.widget.i iVar;
        in.swiggy.android.menu.header.r rVar2;
        TextStyleV2 textStyleV2;
        IconColor iconColor2;
        HashMap map;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        androidx.swiperefreshlayout.widget.i iVar2;
        IconColor iconColor3;
        TextColor textColor2;
        TextStyleV2 textStyleV3;
        androidx.swiperefreshlayout.widget.i iVar3;
        boolean z29;
        in.swiggy.android.menu.header.r rVar3;
        boolean z30;
        in.swiggy.android.menu.header.r rVar4;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.menu.header.r rVar5;
        ObservableBoolean observableBoolean3;
        androidx.swiperefreshlayout.widget.i iVar4;
        boolean z31;
        boolean z32;
        in.swiggy.android.menu.header.k0 k0Var2;
        boolean z33;
        int iIntValue;
        int iIntValue2;
        in.swiggy.android.menu.header.l lVar2;
        in.swiggy.android.mxn.menu.c cVar2;
        boolean zBooleanValue2;
        String str7;
        TextStyle textStyleH4;
        int iZ3;
        boolean z34;
        String str8;
        ObservableBoolean observableBoolean4;
        Lazy lazy2;
        String str9;
        String str10;
        boolean z35;
        in.swiggy.android.menu.header.r rVar6;
        in.swiggy.android.menu.header.t tVar2;
        String str11;
        in.swiggy.dls.componentkit.menuitem.z zVar3;
        boolean z36;
        boolean z37;
        String str12;
        in.swiggy.dls.componentkit.menuitem.z zVar4;
        ObservableArrayList observableArrayList2;
        in.swiggy.dls.componentkit.menuitem.z zVar5;
        ObservableArrayList observableArrayList3;
        String str13;
        ObservableBoolean observableBoolean5;
        long j7;
        boolean z38;
        String str14;
        ObservableBoolean observableBoolean6;
        in.swiggy.android.menu.header.r rVar7;
        ObservableField observableField;
        ObservableField observableField2;
        Restaurant restaurant;
        ObservableBoolean observableBoolean7;
        in.swiggy.android.menu.header.c cVarS3;
        synchronized (this) {
            j2 = this.W;
            this.W = 0L;
        }
        in.swiggy.android.menu.header.l0 l0Var = this.R;
        in.swiggy.android.menu.header.t tVar3 = this.S;
        if ((11405693 & j2) != 0) {
            if ((j2 & 10487809) != 0) {
                if (l0Var != null) {
                    observableBoolean7 = l0Var.A1;
                    k0Var2 = l0Var.w2;
                    cVarS3 = l0Var.S3();
                } else {
                    observableBoolean7 = null;
                    k0Var2 = null;
                    cVarS3 = null;
                }
                j3 = 10616832;
                R(0, observableBoolean7);
                z31 = observableBoolean7 != null ? observableBoolean7.b : false;
                ObservableBoolean observableBoolean8 = cVarS3 != null ? cVarS3.f55845m : null;
                R(11, observableBoolean8);
                z32 = observableBoolean8 != null ? observableBoolean8.b : false;
            } else {
                j3 = 10616832;
                z31 = false;
                z32 = false;
                k0Var2 = null;
            }
            long j8 = j2 & 10485760;
            j4 = 10485764;
            if (j8 != 0) {
                if (l0Var != null) {
                    lVar2 = (in.swiggy.android.menu.header.l) l0Var.W.getF87262a();
                    cVar2 = (in.swiggy.android.mxn.menu.c) l0Var.m2.getF87262a();
                    j5 = 10747904;
                    restaurant = l0Var.f55922m;
                    textStyleH4 = l0Var.h4();
                    iZ3 = l0Var.Z3();
                    iIntValue2 = ((Number) l0Var.Y.getF87262a()).intValue();
                    z = true;
                    iIntValue = ((Number) l0Var.Z.getF87262a()).intValue();
                    zBooleanValue2 = ((Boolean) l0Var.X.getF87262a()).booleanValue();
                } else {
                    j5 = 10747904;
                    z = true;
                    iIntValue = 0;
                    iIntValue2 = 0;
                    lVar2 = null;
                    cVar2 = null;
                    zBooleanValue2 = false;
                    restaurant = null;
                    textStyleH4 = null;
                    iZ3 = 0;
                }
                if (j8 != 0) {
                    j2 = zBooleanValue2 ? j2 | 536870912 : j2 | 268435456;
                }
                z3 = !zBooleanValue2;
                if ((j2 & 10485760) != 0) {
                    j2 |= !zBooleanValue2 ? 34359738368L : 17179869184L;
                }
                z33 = cVar2 != null ? cVar2.v : false;
                str7 = restaurant != null ? restaurant.mTotalRatingsString : null;
            } else {
                j5 = 10747904;
                z = true;
                z33 = false;
                iIntValue = 0;
                iIntValue2 = 0;
                z3 = false;
                lVar2 = null;
                cVar2 = null;
                zBooleanValue2 = false;
                str7 = null;
                textStyleH4 = null;
                iZ3 = 0;
            }
            if ((j2 & 10748264) != 0) {
                long j9 = j2;
                Lazy lazy3 = l0Var != null ? l0Var.n2 : null;
                in.swiggy.android.menu.header.t tVar4 = lazy3 != null ? (in.swiggy.android.menu.header.t) lazy3.getF87262a() : null;
                if ((j9 & 10485768) != 0) {
                    lazy2 = lazy3;
                    ObservableField observableField3 = tVar4 != null ? tVar4.f56004k : null;
                    z34 = z33;
                    R(3, observableField3);
                    String str15 = observableField3 != null ? (String) observableField3.e() : null;
                    j7 = j9 & 10485824;
                    str9 = str15;
                    if (j7 != 0) {
                        if (tVar4 != null) {
                            z38 = tVar4.o;
                        } else {
                            z38 = false;
                        }
                        if (j7 != 0) {
                            if (z38) {
                                j9 |= 2147483648L;
                            } else {
                                j9 |= FileUtils.ONE_GB;
                            }
                        }
                    } else {
                        z38 = false;
                    }
                    if ((j9 & 10485792) != 0) {
                        if (tVar4 != null) {
                            observableField2 = tVar4.x;
                        } else {
                            observableField2 = null;
                        }
                        z7 = z38;
                        R(5, observableField2);
                        str14 = observableField2 != null ? (String) observableField2.e() : null;
                        if ((j9 & 10486016) != 0) {
                            if (tVar4 != null) {
                                observableBoolean6 = tVar4.v;
                            } else {
                                observableBoolean6 = null;
                            }
                            str10 = str14;
                            R(8, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z8 = observableBoolean6.b;
                            } else {
                                z8 = false;
                            }
                        } else {
                            str10 = str14;
                            z8 = false;
                            observableBoolean6 = null;
                        }
                        if ((j9 & 10485760) != 0 || tVar4 == null) {
                            rVar7 = null;
                            z35 = false;
                        } else {
                            in.swiggy.android.menu.header.r rVar8 = tVar4.m2;
                            z35 = (tVar4.v.b && com.google.android.play.core.appupdate.b.v0((String) tVar4.f56004k.b)) ? z : false;
                            rVar7 = rVar8;
                        }
                        if ((j9 & j5) != 0) {
                            rVar6 = rVar7;
                            if (tVar4 != null) {
                                observableField = tVar4.f56003j;
                            } else {
                                observableField = null;
                            }
                            tVar2 = tVar4;
                            R(18, observableField);
                            if (observableField != null) {
                                ObservableBoolean observableBoolean9 = observableBoolean6;
                                str8 = (String) observableField.e();
                                j2 = j9;
                                observableBoolean4 = observableBoolean9;
                            }
                        } else {
                            rVar6 = rVar7;
                            tVar2 = tVar4;
                        }
                        j2 = j9;
                        observableBoolean4 = observableBoolean6;
                        str8 = null;
                    } else {
                        z7 = z38;
                    }
                    if ((j9 & 10486016) != 0) {
                        if (tVar4 != null) {
                            observableBoolean6 = tVar4.v;
                        } else {
                            observableBoolean6 = null;
                        }
                        str10 = str14;
                        R(8, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z8 = observableBoolean6.b;
                        } else {
                            z8 = false;
                        }
                    } else {
                        str10 = str14;
                        z8 = false;
                        observableBoolean6 = null;
                    }
                    if ((j9 & 10485760) != 0) {
                        rVar7 = null;
                        z35 = false;
                    } else {
                        rVar7 = null;
                        z35 = false;
                    }
                    if ((j9 & j5) != 0) {
                        rVar6 = rVar7;
                        if (tVar4 != null) {
                            observableField = tVar4.f56003j;
                        } else {
                            observableField = null;
                        }
                        tVar2 = tVar4;
                        R(18, observableField);
                        if (observableField != null) {
                            ObservableBoolean observableBoolean10 = observableBoolean6;
                            str8 = (String) observableField.e();
                            j2 = j9;
                            observableBoolean4 = observableBoolean10;
                        }
                    } else {
                        rVar6 = rVar7;
                        tVar2 = tVar4;
                    }
                    j2 = j9;
                    observableBoolean4 = observableBoolean6;
                    str8 = null;
                } else {
                    lazy2 = lazy3;
                    z34 = z33;
                }
                j7 = j9 & 10485824;
                str9 = str15;
                if (j7 != 0) {
                    if (tVar4 != null) {
                        z38 = tVar4.o;
                    } else {
                        z38 = false;
                    }
                    if (j7 != 0) {
                        if (z38) {
                            j9 |= 2147483648L;
                        } else {
                            j9 |= FileUtils.ONE_GB;
                        }
                    }
                } else {
                    z38 = false;
                }
                if ((j9 & 10485792) != 0) {
                    if (tVar4 != null) {
                        observableField2 = tVar4.x;
                    } else {
                        observableField2 = null;
                    }
                    z7 = z38;
                    R(5, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j9 & 10486016) != 0) {
                        if (tVar4 != null) {
                            observableBoolean6 = tVar4.v;
                        } else {
                            observableBoolean6 = null;
                        }
                        str10 = str14;
                        R(8, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z8 = observableBoolean6.b;
                        } else {
                            z8 = false;
                        }
                    } else {
                        str10 = str14;
                        z8 = false;
                        observableBoolean6 = null;
                    }
                    if ((j9 & 10485760) != 0) {
                        rVar7 = null;
                        z35 = false;
                    } else {
                        rVar7 = null;
                        z35 = false;
                    }
                    if ((j9 & j5) != 0) {
                        rVar6 = rVar7;
                        if (tVar4 != null) {
                            observableField = tVar4.f56003j;
                        } else {
                            observableField = null;
                        }
                        tVar2 = tVar4;
                        R(18, observableField);
                        if (observableField != null) {
                            ObservableBoolean observableBoolean11 = observableBoolean6;
                            str8 = (String) observableField.e();
                            j2 = j9;
                            observableBoolean4 = observableBoolean11;
                        }
                    } else {
                        rVar6 = rVar7;
                        tVar2 = tVar4;
                    }
                    j2 = j9;
                    observableBoolean4 = observableBoolean6;
                    str8 = null;
                } else {
                    z7 = z38;
                }
                if ((j9 & 10486016) != 0) {
                    if (tVar4 != null) {
                        observableBoolean6 = tVar4.v;
                    } else {
                        observableBoolean6 = null;
                    }
                    str10 = str14;
                    R(8, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z8 = observableBoolean6.b;
                    } else {
                        z8 = false;
                    }
                } else {
                    str10 = str14;
                    z8 = false;
                    observableBoolean6 = null;
                }
                if ((j9 & 10485760) != 0) {
                    rVar7 = null;
                    z35 = false;
                } else {
                    rVar7 = null;
                    z35 = false;
                }
                if ((j9 & j5) != 0) {
                    rVar6 = rVar7;
                    if (tVar4 != null) {
                        observableField = tVar4.f56003j;
                    } else {
                        observableField = null;
                    }
                    tVar2 = tVar4;
                    R(18, observableField);
                    if (observableField != null) {
                        ObservableBoolean observableBoolean12 = observableBoolean6;
                        str8 = (String) observableField.e();
                        j2 = j9;
                        observableBoolean4 = observableBoolean12;
                    }
                } else {
                    rVar6 = rVar7;
                    tVar2 = tVar4;
                }
                j2 = j9;
                observableBoolean4 = observableBoolean6;
                str8 = null;
            } else {
                z34 = z33;
                str8 = null;
                observableBoolean4 = null;
                lazy2 = null;
                str9 = null;
                z7 = false;
                str10 = null;
                z8 = false;
                z35 = false;
                rVar6 = null;
                tVar2 = null;
            }
            if ((j2 & 10616852) != 0) {
                in.swiggy.android.menu.header.a0 a0VarW3 = l0Var != null ? l0Var.W3() : null;
                if ((j2 & 10485760) == 0 || a0VarW3 == null) {
                    zVar5 = null;
                    z37 = false;
                    str12 = null;
                    zVar4 = null;
                } else {
                    in.swiggy.dls.componentkit.menuitem.z zVar6 = (in.swiggy.dls.componentkit.menuitem.z) a0VarW3.Z.getF87262a();
                    str12 = a0VarW3.s;
                    zVar4 = (in.swiggy.dls.componentkit.menuitem.z) a0VarW3.Y.getF87262a();
                    z37 = !a0VarW3.f55830l.hideRatings;
                    zVar5 = zVar6;
                }
                if ((j2 & 10485776) != 0) {
                    in.swiggy.android.menu.header.m mVarA = a0VarW3 != null ? a0VarW3.a() : null;
                    observableArrayList3 = mVarA != null ? mVarA.f55930i : null;
                    T(4, observableArrayList3);
                } else {
                    zVar5 = zVar5;
                    observableArrayList3 = null;
                }
                if ((j2 & 10485764) != 0) {
                    ObservableField observableField4 = a0VarW3 != null ? a0VarW3.f55831m : null;
                    observableArrayList2 = observableArrayList3;
                    R(2, observableField4);
                    str13 = observableField4 != null ? (String) observableField4.e() : null;
                    if ((j2 & j3) == 0) {
                        str11 = str13;
                        zVar3 = zVar5;
                        z36 = false;
                    } else {
                        if (a0VarW3 != null) {
                            observableBoolean5 = a0VarW3.r;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(17, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z36 = observableBoolean5.b;
                            str11 = str13;
                            zVar3 = zVar5;
                        } else {
                            str11 = str13;
                            zVar3 = zVar5;
                            z36 = false;
                        }
                    }
                } else {
                    observableArrayList2 = observableArrayList3;
                }
                if ((j2 & j3) == 0) {
                    str11 = str13;
                    zVar3 = zVar5;
                    z36 = false;
                } else {
                    if (a0VarW3 != null) {
                        observableBoolean5 = a0VarW3.r;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(17, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z36 = observableBoolean5.b;
                        str11 = str13;
                        zVar3 = zVar5;
                    } else {
                        str11 = str13;
                        zVar3 = zVar5;
                        z36 = false;
                    }
                }
            } else {
                j2 = j2;
                str8 = str8;
                str11 = null;
                zVar3 = null;
                z36 = false;
                z37 = false;
                str12 = null;
                zVar4 = null;
                observableArrayList2 = null;
            }
            long j10 = j2 & 11010048;
            String str16 = str11;
            if (j10 != 0) {
                ObservableBoolean observableBoolean13 = l0Var != null ? l0Var.h2 : null;
                in.swiggy.dls.componentkit.menuitem.z zVar7 = zVar3;
                R(19, observableBoolean13);
                boolean z39 = observableBoolean13 != null ? observableBoolean13.b : false;
                boolean z40 = !z39;
                if (j10 != 0) {
                    j2 = !z39 ? j2 | 8589934592L : j2 | 4294967296L;
                }
                boolean z41 = z34;
                z6 = z40;
                str = str7;
                lVar = lVar2;
                i4 = iIntValue2;
                rVar = rVar6;
                lazy = lazy2;
                z5 = z31;
                z2 = z41;
                cVar = cVar2;
                z4 = z37;
                str5 = str9;
                str6 = str10;
                observableArrayList = observableArrayList2;
                zBooleanValue = zBooleanValue2;
                observableBoolean = observableBoolean4;
                j6 = j2;
                str2 = str12;
                z10 = z36;
                z11 = z35;
                tVar = tVar2;
                zVar = zVar4;
                k0Var = k0Var2;
                z9 = z32;
                textStyle = textStyleH4;
                i2 = iZ3;
                str4 = str8;
                str3 = str16;
                i3 = iIntValue;
                zVar2 = zVar7;
            } else {
                in.swiggy.dls.componentkit.menuitem.z zVar8 = zVar3;
                cVar = cVar2;
                str = str7;
                z4 = z37;
                str5 = str9;
                str6 = str10;
                observableArrayList = observableArrayList2;
                lVar = lVar2;
                zBooleanValue = zBooleanValue2;
                observableBoolean = observableBoolean4;
                j6 = j2;
                str2 = str12;
                z10 = z36;
                i4 = iIntValue2;
                z11 = z35;
                rVar = rVar6;
                tVar = tVar2;
                zVar = zVar4;
                k0Var = k0Var2;
                z9 = z32;
                textStyle = textStyleH4;
                i2 = iZ3;
                lazy = lazy2;
                str4 = str8;
                str3 = str16;
                i3 = iIntValue;
                z5 = z31;
                z2 = z34;
                zVar2 = zVar8;
                z6 = false;
            }
        } else {
            j3 = 10616832;
            j4 = 10485764;
            j5 = 10747904;
            z = true;
            j6 = j2;
            cVar = null;
            str = null;
            zVar = null;
            zVar2 = null;
            z2 = false;
            rVar = null;
            i2 = 0;
            i3 = 0;
            z3 = false;
            i4 = 0;
            z4 = false;
            str2 = null;
            lVar = null;
            str3 = null;
            str4 = null;
            z5 = false;
            z6 = false;
            zBooleanValue = false;
            z7 = false;
            observableBoolean = null;
            z8 = false;
            k0Var = null;
            lazy = null;
            z9 = false;
            z10 = false;
            tVar = null;
            z11 = false;
            textStyle = null;
            str5 = null;
            str6 = null;
            observableArrayList = null;
        }
        if ((j6 & 15759106) != 0) {
            long j11 = j6 & 13647874;
            i5 = i4;
            if (j11 != 0) {
                ObservableBoolean observableBoolean14 = tVar3 != null ? tVar3.I : null;
                z12 = z4;
                R(z ? 1 : 0, observableBoolean14);
                z13 = observableBoolean14 != null ? observableBoolean14.b : false;
                if (j11 != 0) {
                    j6 = z13 ? j6 | 137438953472L : j6 | 68719476736L;
                }
            } else {
                z12 = z4;
                z13 = false;
            }
            if ((j6 & 12587008) != 0) {
                if (tVar3 != null) {
                    androidx.swiperefreshlayout.widget.i iVar5 = tVar3.v2;
                    observableBoolean3 = tVar3.N;
                    iVar4 = iVar5;
                } else {
                    observableBoolean3 = null;
                    iVar4 = null;
                }
                R(12, observableBoolean3);
                if (observableBoolean3 != null) {
                    z28 = observableBoolean3.b;
                    iVar2 = iVar4;
                } else {
                    iVar2 = iVar4;
                    z28 = false;
                }
            } else {
                z13 = z13;
                z28 = false;
                iVar2 = null;
            }
            if ((j6 & 12582912) == 0 || tVar3 == null) {
                iconColor3 = null;
                textColor2 = null;
                textStyleV3 = null;
            } else {
                textColor2 = tVar3.k2;
                textStyleV3 = tVar3.l2;
                iconColor3 = tVar3.j2;
            }
            long j12 = j6 & 14680832;
            IconColor iconColor4 = iconColor3;
            if (j12 != 0) {
                ObservableBoolean observableBoolean15 = tVar3 != null ? tVar3.T1 : null;
                iVar3 = iVar2;
                R(9, observableBoolean15);
                z15 = observableBoolean15 != null ? observableBoolean15.b : false;
                if (j12 != 0) {
                    j6 = z15 ? j6 | 33554432 : j6 | 16777216;
                }
            } else {
                iVar3 = iVar2;
                z15 = false;
            }
            if ((j6 & 12591104) != 0) {
                if (tVar3 != null) {
                    in.swiggy.android.menu.header.r rVar9 = tVar3.u2;
                    observableBoolean2 = tVar3.O;
                    rVar5 = rVar9;
                } else {
                    observableBoolean2 = null;
                    rVar5 = null;
                }
                R(13, observableBoolean2);
                if (observableBoolean2 != null) {
                    z29 = observableBoolean2.b;
                    rVar3 = rVar5;
                } else {
                    rVar3 = rVar5;
                    z29 = false;
                }
            } else {
                z15 = z15;
                z29 = false;
                rVar3 = null;
            }
            if ((j6 & 12583936) != 0) {
                z30 = z29;
                ObservableBoolean observableBoolean16 = tVar3 != null ? tVar3.D : null;
                rVar4 = rVar3;
                R(10, observableBoolean16);
                if (observableBoolean16 != null) {
                    z16 = z28;
                    textColor = textColor2;
                    textStyleV2 = textStyleV3;
                    iVar = iVar3;
                    z17 = z30;
                    rVar2 = rVar4;
                    z14 = observableBoolean16.b;
                    iconColor = iconColor4;
                }
            } else {
                z30 = z29;
                rVar4 = rVar3;
            }
            z16 = z28;
            textColor = textColor2;
            textStyleV2 = textStyleV3;
            iconColor = iconColor4;
            iVar = iVar3;
            z17 = z30;
            rVar2 = rVar4;
            z14 = false;
        } else {
            i5 = i4;
            z12 = z4;
            iconColor = null;
            textColor = null;
            z13 = false;
            z14 = false;
            z15 = false;
            z16 = false;
            z17 = false;
            iVar = null;
            rVar2 = null;
            textStyleV2 = null;
        }
        HashMap map2 = (j6 & 10485776) != 0 ? (HashMap) in.swiggy.android.menu.viewprovider.a.f56035a.getF87262a() : null;
        if ((j6 & 10770972672L) != 0) {
            if ((j6 & 33554432) != 0) {
                iconColor2 = iconColor;
                if (l0Var != null) {
                    lazy = l0Var.n2;
                }
                if (lazy != null) {
                    tVar = (in.swiggy.android.menu.header.t) lazy.getF87262a();
                }
                in.swiggy.android.menu.header.t tVar5 = tVar;
                ObservableBoolean observableBoolean17 = tVar5 != null ? tVar5.v : observableBoolean;
                map = map2;
                R(8, observableBoolean17);
                if (observableBoolean17 != null) {
                    z8 = observableBoolean17.b;
                }
            } else {
                iconColor2 = iconColor;
                map = map2;
            }
            if ((j6 & 2147483648L) != 0) {
                in.swiggy.grouporder.a aVar = l0Var != null ? l0Var.f55918i : null;
                ObservableBoolean observableBoolean18 = aVar != null ? aVar.b : null;
                R(6, observableBoolean18);
                z27 = !(observableBoolean18 != null ? observableBoolean18.b : false);
            } else {
                z27 = false;
            }
            if ((j6 & 8589934592L) != 0) {
                if (l0Var != null) {
                    zBooleanValue = ((Boolean) l0Var.X.getF87262a()).booleanValue();
                }
                if ((j6 & 10485760) != 0) {
                    j6 = zBooleanValue ? j6 | 536870912 : j6 | 268435456;
                }
            }
            z20 = z27;
            z18 = zBooleanValue;
            z19 = z8;
        } else {
            iconColor2 = iconColor;
            map = map2;
            z18 = zBooleanValue;
            z19 = z8;
            z20 = false;
        }
        if ((j6 & 10485760) != 0) {
            z21 = z3 ? z12 : false;
        } else {
            z21 = false;
        }
        if ((j6 & 137438953472L) != 0) {
            ObservableBoolean observableBoolean19 = tVar3 != null ? tVar3.C : null;
            R(14, observableBoolean19);
            z22 = !(observableBoolean19 != null ? observableBoolean19.b : false);
        } else {
            z22 = false;
        }
        boolean z42 = ((j6 & 14680832) == 0 || !z15) ? false : z19;
        if ((j6 & 10485824) != 0) {
            if (!z7) {
                z20 = false;
            }
            z23 = z20;
        } else {
            z23 = false;
        }
        if ((j6 & 11010048) != 0) {
            z24 = z6 ? z18 : false;
        } else {
            z24 = false;
        }
        long j13 = j6 & 13647874;
        if (j13 != 0) {
            if (!z13) {
                z22 = false;
            }
            if (j13 != 0) {
                j6 = z22 ? j6 | 134217728 : j6 | 67108864;
            }
        } else {
            z22 = false;
        }
        long j14 = j6 & 10485760;
        if (j14 != 0) {
            z25 = z18 ? z11 : false;
        } else {
            z25 = false;
        }
        if ((j6 & 134217728) != 0) {
            ObservableBoolean observableBoolean20 = tVar3 != null ? tVar3.W : null;
            R(20, observableBoolean20);
            z26 = !(observableBoolean20 != null ? observableBoolean20.b : false);
        } else {
            z26 = false;
        }
        long j15 = j6 & 13647874;
        if (j15 == 0 || !z22) {
            z26 = false;
        }
        if (j14 != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.x, z18);
            BadgeSlotView badgeSlotView = this.x;
            MenuHeaderViewModelV5$BadgesPosition menuHeaderViewModelV5$BadgesPosition = MenuHeaderViewModelV5$BadgesPosition.ABOVE_RX_NAME;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            badgeSlotView.getClass();
            menuHeaderViewModelV5$BadgesPosition.getClass();
            androidx.work.impl.utils.a.f(badgeSlotView, false);
            if (lVar != null) {
                lVar.l(badgeSlotView, menuHeaderViewModelV5$BadgesPosition);
            }
            BadgeSlotView badgeSlotView2 = this.y;
            MenuHeaderViewModelV5$BadgesPosition menuHeaderViewModelV5$BadgesPosition2 = MenuHeaderViewModelV5$BadgesPosition.TOP_RIGHT_CORNER;
            badgeSlotView2.getClass();
            menuHeaderViewModelV5$BadgesPosition2.getClass();
            androidx.work.impl.utils.a.f(badgeSlotView2, false);
            if (lVar != null) {
                lVar.l(badgeSlotView2, menuHeaderViewModelV5$BadgesPosition2);
            }
            com.facebook.appevents.c.z0(this.A, z2);
            com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.PASSIVE);
            com.facebook.appevents.c.z0(this.D, z18);
            float f2 = i3;
            kotlin.jvm.internal.m.j0(this.D, f2);
            this.D.setDataModel(zVar2);
            in.swiggy.android.network.interceptors.v.A(this.T, i2);
            com.bumptech.glide.d.y0(this.U, str);
            com.facebook.appevents.c.z0(this.F.f10142e, z2);
            this.F.Z(cVar);
            com.facebook.appevents.c.o0(this.G, rVar);
            com.facebook.appevents.c.z0(this.H, z21);
            this.H.setDataModel(zVar);
            com.facebook.appevents.c.z0(this.I, z12);
            in.swiggy.android.network.interceptors.v.B(this.J, i5);
            this.J.setTextStyle(textStyle);
            this.K.Z(l0Var);
            com.facebook.appevents.c.z0(this.L, z11);
            com.facebook.appevents.c.z0(this.M, z25);
            kotlin.jvm.internal.m.j0(this.O, f2);
        }
        if ((j6 & 8388608) != 0) {
            com.facebook.appevents.c.o0(this.w, this.V);
            this.E.Z(Boolean.TRUE);
            this.E.a0(Boolean.FALSE);
            DlsTextView dlsTextView = this.G;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.menu.h.action_change_content_description), null, null, null, null);
        }
        if ((j6 & 10485776) != 0) {
            in.swiggy.android.menu.adapter.h.a(this.w, map, observableArrayList);
        }
        if ((j6 & 11010048) != 0) {
            com.facebook.appevents.c.z0(this.y, z24);
        }
        if ((j6 & 10485824) != 0) {
            com.facebook.appevents.c.z0(this.z, z23);
        }
        if ((j6 & j3) != 0) {
            boolean z43 = z10;
            com.facebook.appevents.c.z0(this.B, z43);
            com.facebook.appevents.c.z0(this.C, z43);
        }
        if ((j6 & 10487809) != 0) {
            in.swiggy.android.menu.adapter.h.b(this.T, k0Var, z5, z9);
        }
        if (j15 != 0) {
            com.facebook.appevents.c.z0(this.E.f10142e, z26);
        }
        if ((j6 & 12582912) != 0) {
            this.E.c0(tVar3);
            com.facebook.appevents.c.d0(this.N, iconColor2);
            this.O.setTextColor(textColor);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.O, textStyleV2);
        }
        if ((j6 & j5) != 0) {
            com.bumptech.glide.d.y0(this.G, str4);
        }
        if ((j6 & 10485792) != 0 && androidx.databinding.z.p >= 4) {
            this.G.setContentDescription(str6);
        }
        if ((j6 & j4) != 0) {
            com.bumptech.glide.d.y0(this.J, str3);
        }
        if ((j6 & 14680832) != 0) {
            com.facebook.appevents.c.z0(this.N, z42);
        }
        if ((j6 & 10485768) != 0) {
            com.bumptech.glide.d.y0(this.O, str5);
        }
        if ((j6 & 10486016) != 0) {
            com.facebook.appevents.c.z0(this.O, z19);
        }
        if ((j6 & 12583936) != 0) {
            com.facebook.appevents.c.z0(this.P, z14);
        }
        if ((j6 & 12587008) != 0) {
            in.swiggy.android.menu.adapter.h.d(this.P, z16, false, iVar);
        }
        if ((j6 & 12591104) != 0) {
            in.swiggy.android.menu.adapter.h.e(this.P, z17, rVar2);
        }
        this.K.h();
        this.E.h();
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.W != 0) {
                    return true;
                }
                return this.K.p() || this.E.p() || this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.W = 8388608L;
        }
        this.K.t();
        this.E.t();
        this.F.t();
        C();
    }
}
