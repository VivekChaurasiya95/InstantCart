package in.swiggy.android.foodcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.apputils.models.ExplicitSignalConfigDetails;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.explicitSignals.viewmodels.RestaurantState;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.dls.componentkit.buttonicon.ButtonIcon;
import in.swiggy.dls.componentkit.buttonicon.Position;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray M;
    public final DlsTextView A;
    public final ConstraintLayout B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final SwiggyImageView E;
    public final SwiggyImageView F;
    public in.swiggy.android.feature.explicitSignals.viewmodels.d G;
    public final DlsTextView H;
    public i I;
    public i J;
    public i K;
    public long L;
    public final NormalButton w;
    public final ButtonIcon x;
    public final ConstraintLayout y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcommons.e.ic_close_feedback_icon, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, M);
        NormalButton normalButton = (NormalButton) objArrX[6];
        ButtonIcon buttonIcon = (ButtonIcon) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[8];
        SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX[2];
        this.w = normalButton;
        this.x = buttonIcon;
        this.y = constraintLayout;
        this.z = constraintLayout2;
        this.A = dlsTextView;
        this.B = constraintLayout3;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.E = swiggyImageView;
        this.F = swiggyImageView2;
        this.L = -1L;
        normalButton.setTag(null);
        buttonIcon.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout3.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        swiggyImageView.setTag(null);
        swiggyImageView2.setTag(null);
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[10];
        this.H = dlsTextView4;
        dlsTextView4.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.feature.explicitSignals.viewmodels.d) obj;
        synchronized (this) {
            this.L |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x015e  */
    /* JADX WARN: Code duplicated, block: B:123:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0191  */
    /* JADX WARN: Code duplicated, block: B:125:0x0194  */
    /* JADX WARN: Code duplicated, block: B:128:0x019c  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0138  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        String str;
        String str2;
        String str3;
        String str4;
        i iVar;
        i iVar2;
        i iVar3;
        in.swiggy.dls.componentkit.buttonicon.a aVar;
        String str5;
        String str6;
        String str7;
        String str8;
        float f2;
        int i2;
        int i3;
        int i4;
        String str9;
        int i5;
        int i6;
        int i7;
        String str10;
        String subtitle;
        String str11;
        String str12;
        long j9;
        String str13;
        String str14;
        String str15;
        String str16;
        ObservableField observableField;
        in.swiggy.android.dls.a aVar2;
        ObservableField observableField2;
        in.swiggy.android.dls.a aVar3;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.feature.explicitSignals.viewmodels.d dVar = this.G;
        long j10 = 511 & j2;
        String str17 = null;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j10 != 0) {
            long j11 = j2 & 384;
            j3 = 448;
            j4 = 416;
            if (j11 != 0) {
                if (dVar != null) {
                    iVar = this.I;
                    if (iVar == null) {
                        iVar = new i(2);
                        this.I = iVar;
                    }
                    iVar.b = dVar;
                    iVar2 = this.J;
                    if (iVar2 == null) {
                        iVar2 = new i(0);
                        this.J = iVar2;
                    }
                    iVar2.b = dVar;
                    j5 = 400;
                    iVar3 = this.K;
                    if (iVar3 == null) {
                        iVar3 = new i(1);
                        this.K = iVar3;
                    }
                    iVar3.b = dVar;
                    aVar = dVar.f48697l;
                    j6 = 392;
                    i5 = dVar.f48693h;
                } else {
                    j5 = 400;
                    j6 = 392;
                    i5 = 0;
                    iVar = null;
                    iVar2 = null;
                    iVar3 = null;
                    aVar = null;
                }
                boolean z = i5 > 0;
                if (j11 != 0) {
                    j2 |= z ? 4096L : 2048L;
                }
                dimension = this.B.getResources().getDimension(z ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.mxn.i.dimen_16dp);
            } else {
                j5 = 400;
                j6 = 392;
                i5 = 0;
                iVar = null;
                iVar2 = null;
                iVar3 = null;
                aVar = null;
            }
            long j12 = j2 & 385;
            if (j12 != 0) {
                ObservableField observableField3 = dVar != null ? dVar.f48694i : null;
                R(0, observableField3);
                RestaurantState restaurantState = observableField3 != null ? (RestaurantState) observableField3.e() : null;
                boolean z2 = restaurantState == RestaurantState.HIDDEN;
                j7 = 388;
                boolean z3 = restaurantState == RestaurantState.FEEDBACK_RECEIVED;
                if (j12 != 0) {
                    j2 |= z2 ? 16384L : 8192L;
                }
                if ((j2 & 385) != 0) {
                    j2 |= z3 ? FileUtils.ONE_KB : 512L;
                }
                i7 = z2 ? 0 : 8;
                i6 = z3 ? 0 : 8;
            } else {
                j7 = 388;
                i6 = 0;
                i7 = 0;
            }
            if ((j2 & 386) == 0) {
                str10 = null;
            } else {
                ObservableField observableField4 = dVar != null ? dVar.f48698m : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    str10 = (String) observableField4.e();
                } else {
                    str10 = null;
                }
            }
            if ((j2 & j7) == 0) {
                subtitle = null;
                str11 = null;
            } else {
                ObservableField observableField5 = dVar != null ? dVar.f48695j : null;
                R(2, observableField5);
                ExplicitSignalConfigDetails explicitSignalConfigDetails = observableField5 != null ? (ExplicitSignalConfigDetails) observableField5.e() : null;
                if (explicitSignalConfigDetails != null) {
                    str11 = explicitSignalConfigDetails.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String();
                    subtitle = explicitSignalConfigDetails.getSubtitle();
                } else {
                    subtitle = null;
                    str11 = null;
                }
            }
            if ((j2 & j6) == 0) {
                str6 = null;
                str12 = null;
            } else {
                ObservableField observableField6 = dVar != null ? dVar.q : null;
                R(3, observableField6);
                in.swiggy.android.dls.a aVar4 = observableField6 != null ? (in.swiggy.android.dls.a) observableField6.e() : null;
                if (aVar4 != null) {
                    str12 = aVar4.b;
                    str6 = aVar4.f43904a;
                } else {
                    str6 = null;
                    str12 = null;
                }
            }
            if ((j2 & j5) != 0) {
                ObservableField observableField7 = dVar != null ? dVar.o : null;
                j9 = j2;
                R(4, observableField7);
                in.swiggy.android.dls.a aVar5 = observableField7 != null ? (in.swiggy.android.dls.a) observableField7.e() : null;
                if (aVar5 != null) {
                    str13 = aVar5.f43904a;
                }
                if ((j9 & 416) == 0) {
                    str14 = null;
                    str15 = null;
                } else {
                    if (dVar != null) {
                        observableField2 = dVar.p;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        aVar3 = (in.swiggy.android.dls.a) observableField2.e();
                    } else {
                        aVar3 = null;
                    }
                    if (aVar3 != null) {
                        str15 = aVar3.f43904a;
                        str14 = aVar3.b;
                    } else {
                        str14 = null;
                        str15 = null;
                    }
                }
                if ((j9 & 448) != 0) {
                    if (dVar != null) {
                        observableField = dVar.r;
                    } else {
                        observableField = null;
                    }
                    str16 = str13;
                    R(6, observableField);
                    if (observableField != null) {
                        aVar2 = (in.swiggy.android.dls.a) observableField.e();
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        str = aVar2.f43904a;
                        str17 = str14;
                        f2 = dimension;
                        j8 = j9;
                        str9 = aVar2.b;
                        i2 = i6;
                        i4 = i5;
                        str8 = str12;
                        str7 = str10;
                        str5 = str11;
                        str2 = str15;
                        str4 = subtitle;
                        i3 = i7;
                        str3 = str16;
                    }
                } else {
                    str16 = str13;
                }
                i2 = i6;
                i4 = i5;
                str = null;
                j8 = j9;
                str17 = str14;
                str5 = str11;
                str8 = str12;
                f2 = dimension;
                str7 = str10;
                str4 = subtitle;
                str9 = null;
                str3 = str16;
                str2 = str15;
                i3 = i7;
            } else {
                j9 = j2;
            }
            str13 = null;
            if ((j9 & 416) == 0) {
                str14 = null;
                str15 = null;
            } else {
                if (dVar != null) {
                    observableField2 = dVar.p;
                } else {
                    observableField2 = null;
                }
                R(5, observableField2);
                if (observableField2 != null) {
                    aVar3 = (in.swiggy.android.dls.a) observableField2.e();
                } else {
                    aVar3 = null;
                }
                if (aVar3 != null) {
                    str15 = aVar3.f43904a;
                    str14 = aVar3.b;
                } else {
                    str14 = null;
                    str15 = null;
                }
            }
            if ((j9 & 448) != 0) {
                if (dVar != null) {
                    observableField = dVar.r;
                } else {
                    observableField = null;
                }
                str16 = str13;
                R(6, observableField);
                if (observableField != null) {
                    aVar2 = (in.swiggy.android.dls.a) observableField.e();
                } else {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    str = aVar2.f43904a;
                    str17 = str14;
                    f2 = dimension;
                    j8 = j9;
                    str9 = aVar2.b;
                    i2 = i6;
                    i4 = i5;
                    str8 = str12;
                    str7 = str10;
                    str5 = str11;
                    str2 = str15;
                    str4 = subtitle;
                    i3 = i7;
                    str3 = str16;
                }
            } else {
                str16 = str13;
            }
            i2 = i6;
            i4 = i5;
            str = null;
            j8 = j9;
            str17 = str14;
            str5 = str11;
            str8 = str12;
            f2 = dimension;
            str7 = str10;
            str4 = subtitle;
            str9 = null;
            str3 = str16;
            str2 = str15;
            i3 = i7;
        } else {
            j3 = 448;
            j4 = 416;
            j5 = 400;
            j6 = 392;
            j7 = 388;
            j8 = j2;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            iVar = null;
            iVar2 = null;
            iVar3 = null;
            aVar = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            f2 = 0.0f;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            str9 = null;
        }
        if ((j8 & 384) != 0) {
            com.facebook.appevents.c.o0(this.w, iVar3);
            com.facebook.appevents.c.o0(this.x, iVar);
            this.x.setButtonAsset(aVar);
            com.facebook.appevents.c.l0(this.B, i4);
            m.i0(this.B, f2);
            m.f0(this.B, f2);
            com.facebook.appevents.c.o0(this.E, iVar2);
            com.facebook.appevents.c.o0(this.F, iVar2);
        }
        if ((j8 & 256) != 0) {
            this.w.setButtonType(ButtonType.Primary);
            this.x.setButtonType(ButtonType.Secondary);
            this.x.setAssetPosition(Position.START);
            this.x.setButtonSize(NormalButtonSize.Medium);
        }
        if ((j8 & j6) != 0) {
            if (z.p >= 4) {
                this.w.setContentDescription(str6);
            }
            com.facebook.appevents.c.W(this.w, str8, null, null, null, null);
        }
        if ((j8 & j4) != 0) {
            if (z.p >= 4) {
                this.x.setContentDescription(str2);
            }
            com.facebook.appevents.c.W(this.x, str17, null, null, null, null);
        }
        if ((j8 & 385) != 0) {
            m.d(this.y, i2);
            m.d(this.z, i3);
        }
        if ((j8 & j5) != 0 && z.p >= 4) {
            this.z.setContentDescription(str3);
        }
        if ((j8 & j7) != 0) {
            com.bumptech.glide.d.y0(this.A, str5);
            com.bumptech.glide.d.y0(this.C, str4);
            com.bumptech.glide.d.y0(this.H, str4);
        }
        if ((j8 & 386) != 0) {
            com.bumptech.glide.d.y0(this.D, str7);
        }
        if ((j8 & j3) != 0) {
            if (z.p >= 4) {
                String str18 = str;
                this.E.setContentDescription(str18);
                this.F.setContentDescription(str18);
            }
            String str19 = str9;
            com.facebook.appevents.c.W(this.E, str19, null, null, null, null);
            com.facebook.appevents.c.W(this.F, str19, null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 256L;
        }
        C();
    }
}
