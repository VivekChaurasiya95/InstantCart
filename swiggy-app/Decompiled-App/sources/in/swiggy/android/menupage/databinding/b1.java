package in.swiggy.android.menupage.databinding;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableInt;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantChain;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends androidx.databinding.z {
    public static final SparseIntArray L;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final RestaurantRatingComponent E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final DlsIcon H;
    public in.swiggy.android.menupage.subpages.outletselector.viewmodels.c I;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g J;
    public long K;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final MaterialCardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.root_layout, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[5];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[4];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[7];
        DlsIcon dlsIcon = (DlsIcon) objArrX[8];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = dlsTextView;
        this.z = materialCardView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = dlsTextView4;
        this.D = dlsTextView5;
        this.E = restaurantRatingComponent;
        this.F = dlsTextView6;
        this.G = dlsTextView7;
        this.H = dlsIcon;
        this.K = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView.setTag(null);
        materialCardView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        restaurantRatingComponent.setTag(null);
        dlsTextView6.setTag(null);
        dlsTextView7.setTag(null);
        dlsIcon.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.menupage.subpages.outletselector.viewmodels.c) obj;
        synchronized (this) {
            this.K |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code duplicated, block: B:62:0x0179  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:73:0x0195  */
    /* JADX WARN: Code duplicated, block: B:76:0x019e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:83:0x01af  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dc  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float dimension;
        String str;
        TextColor textColor;
        String str2;
        TextColor textColor2;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        String str3;
        TextColor textColor3;
        in.swiggy.dls.componentkit.rating.b bVar;
        IconColor iconColor;
        TextColor textColor4;
        String str4;
        String str5;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z8;
        TextColor textColor5;
        in.swiggy.dls.componentkit.rating.b bVar2;
        TextColor textColor6;
        in.swiggy.dls.componentkit.rating.b bVar3;
        String str6;
        IconColor iconColor2;
        int i6;
        int i7;
        int i8;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        String str7;
        TextColor textColor7;
        TextColor textColor8;
        String str8;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        in.swiggy.dls.componentkit.rating.b bVar4;
        IconColor iconColor3;
        boolean z9;
        boolean z10;
        boolean zBooleanValue;
        boolean z11;
        boolean z12;
        boolean z13;
        Resources resources;
        int i9;
        synchronized (this) {
            j2 = this.K;
            this.K = 0L;
        }
        in.swiggy.android.menupage.subpages.outletselector.viewmodels.c cVar = this.I;
        long j8 = 48;
        if ((63 & j2) != 0) {
            long j9 = j2 & 48;
            if (j9 != 0) {
                if (cVar != null) {
                    z10 = cVar.w;
                    j4 = 56;
                    zBooleanValue = ((Boolean) cVar.F.getF87262a()).booleanValue();
                    str7 = cVar.p;
                    j5 = 52;
                    in.swiggy.android.apputils.configurablerating.b bVar5 = cVar.f56648k;
                    RestaurantChain restaurantChain = cVar.f56641d;
                    restaurantChain.c();
                    bVar5.getClass();
                    RatingAssetBracket ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                    j7 = 50;
                    RatingAssetBracket ratingAssetBracketA = bVar5.a(restaurantChain.c());
                    int i10 = in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp;
                    String strC = restaurantChain.c();
                    if (strC == null) {
                        strC = "--";
                    }
                    bVar4 = new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket, ConfigurableRatingType.FILLED, strC, i10);
                    z11 = cVar.q;
                    z12 = cVar.C;
                    textColor7 = cVar.A;
                    textColor8 = cVar.E;
                    j6 = 49;
                    z13 = cVar.v;
                    str8 = cVar.r;
                    gVar2 = this.J;
                    if (gVar2 == null) {
                        gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(18);
                        this.J = gVar2;
                    }
                    gVar2.b = cVar;
                    textColor2 = cVar.D;
                    IconColor iconColor4 = cVar.B;
                    str = cVar.n;
                    iconColor3 = iconColor4;
                    z6 = cVar.z;
                    str6 = cVar.f56650m;
                    str4 = cVar.o;
                    z = cVar.s;
                    z9 = cVar.f56643f;
                } else {
                    j4 = 56;
                    j5 = 52;
                    j6 = 49;
                    j7 = 50;
                    str = null;
                    textColor2 = null;
                    str7 = null;
                    textColor7 = null;
                    textColor8 = null;
                    str8 = null;
                    gVar2 = null;
                    bVar4 = null;
                    iconColor3 = null;
                    str6 = null;
                    str4 = null;
                    z9 = false;
                    z10 = false;
                    zBooleanValue = false;
                    z11 = false;
                    z12 = false;
                    z13 = false;
                    z6 = false;
                    z = false;
                }
                if (j9 != 0) {
                    j2 |= z10 ? 128L : 64L;
                }
                if ((j2 & j8) != 0) {
                    j2 |= zBooleanValue ? 2048L : FileUtils.ONE_KB;
                }
                if ((j2 & j8) != 0) {
                    j2 |= z9 ? 512L : 256L;
                }
                textColor6 = z10 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                boolean z14 = !z13;
                boolean z15 = z9;
                MaterialCardView materialCardView = this.z;
                if (z15) {
                    resources = materialCardView.getResources();
                    i9 = in.swiggy.android.dls.h.spacing_x_large;
                } else {
                    resources = materialCardView.getResources();
                    i9 = in.swiggy.android.commonsui.ui.g.dimen_6dp;
                }
                dimension = resources.getDimension(i9);
                j2 = j2;
                iconColor2 = iconColor3;
                bVar3 = bVar4;
                gVar = gVar2;
                str2 = str8;
                z5 = z13;
                textColor = textColor8;
                textColor4 = textColor7;
                z4 = z12;
                z3 = z11;
                str3 = str7;
                z7 = zBooleanValue;
                z2 = z14;
            } else {
                j8 = 48;
                j4 = 56;
                j5 = 52;
                j6 = 49;
                j7 = 50;
                dimension = 0.0f;
                textColor2 = null;
                textColor6 = null;
                str3 = null;
                textColor4 = null;
                textColor = null;
                str2 = null;
                gVar = null;
                bVar3 = null;
                str6 = null;
                str4 = null;
                str = null;
                z2 = false;
                z7 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z = false;
                iconColor2 = null;
            }
            long j10 = j2;
            if ((j2 & j6) != 0) {
                ObservableInt observableInt4 = cVar != null ? cVar.x : null;
                i6 = 0;
                R(0, observableInt4);
                if (observableInt4 != null) {
                    i7 = observableInt4.b;
                }
                if ((j10 & j7) != 0) {
                    if (cVar != null) {
                        observableInt3 = cVar.y;
                    } else {
                        observableInt3 = null;
                    }
                    i2 = i7;
                    R(1, observableInt3);
                    i8 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j10 & j5) != 0) {
                        if (cVar != null) {
                            observableInt2 = cVar.t;
                        } else {
                            observableInt2 = null;
                        }
                        i5 = i8;
                        R(2, observableInt2);
                        i3 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j10 & j4) == 0) {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = 0;
                        } else {
                            if (cVar != null) {
                                observableInt = cVar.u;
                            } else {
                                observableInt = null;
                            }
                            R(3, observableInt);
                            if (observableInt != null) {
                                bVar = bVar3;
                                textColor3 = textColor6;
                                i4 = observableInt.b;
                            } else {
                                bVar = bVar3;
                                textColor3 = textColor6;
                                i4 = 0;
                            }
                        }
                        str5 = str6;
                        iconColor = iconColor2;
                        j3 = j10;
                    } else {
                        i5 = i8;
                    }
                    if ((j10 & j4) == 0) {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt = cVar.u;
                        } else {
                            observableInt = null;
                        }
                        R(3, observableInt);
                        if (observableInt != null) {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = observableInt.b;
                        } else {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = 0;
                        }
                    }
                    str5 = str6;
                    iconColor = iconColor2;
                    j3 = j10;
                } else {
                    i2 = i7;
                }
                if ((j10 & j5) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.t;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j4) == 0) {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt = cVar.u;
                        } else {
                            observableInt = null;
                        }
                        R(3, observableInt);
                        if (observableInt != null) {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = observableInt.b;
                        } else {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = 0;
                        }
                    }
                    str5 = str6;
                    iconColor = iconColor2;
                    j3 = j10;
                } else {
                    i5 = i8;
                }
                if ((j10 & j4) == 0) {
                    bVar = bVar3;
                    textColor3 = textColor6;
                    i4 = 0;
                } else {
                    if (cVar != null) {
                        observableInt = cVar.u;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = observableInt.b;
                    } else {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = 0;
                    }
                }
                str5 = str6;
                iconColor = iconColor2;
                j3 = j10;
            } else {
                i6 = 0;
            }
            i7 = i6;
            if ((j10 & j7) != 0) {
                if (cVar != null) {
                    observableInt3 = cVar.y;
                } else {
                    observableInt3 = null;
                }
                i2 = i7;
                R(1, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j10 & j5) != 0) {
                    if (cVar != null) {
                        observableInt2 = cVar.t;
                    } else {
                        observableInt2 = null;
                    }
                    i5 = i8;
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j10 & j4) == 0) {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = 0;
                    } else {
                        if (cVar != null) {
                            observableInt = cVar.u;
                        } else {
                            observableInt = null;
                        }
                        R(3, observableInt);
                        if (observableInt != null) {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = observableInt.b;
                        } else {
                            bVar = bVar3;
                            textColor3 = textColor6;
                            i4 = 0;
                        }
                    }
                    str5 = str6;
                    iconColor = iconColor2;
                    j3 = j10;
                } else {
                    i5 = i8;
                }
                if ((j10 & j4) == 0) {
                    bVar = bVar3;
                    textColor3 = textColor6;
                    i4 = 0;
                } else {
                    if (cVar != null) {
                        observableInt = cVar.u;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = observableInt.b;
                    } else {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = 0;
                    }
                }
                str5 = str6;
                iconColor = iconColor2;
                j3 = j10;
            } else {
                i2 = i7;
            }
            if ((j10 & j5) != 0) {
                if (cVar != null) {
                    observableInt2 = cVar.t;
                } else {
                    observableInt2 = null;
                }
                i5 = i8;
                R(2, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j10 & j4) == 0) {
                    bVar = bVar3;
                    textColor3 = textColor6;
                    i4 = 0;
                } else {
                    if (cVar != null) {
                        observableInt = cVar.u;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = observableInt.b;
                    } else {
                        bVar = bVar3;
                        textColor3 = textColor6;
                        i4 = 0;
                    }
                }
                str5 = str6;
                iconColor = iconColor2;
                j3 = j10;
            } else {
                i5 = i8;
            }
            if ((j10 & j4) == 0) {
                bVar = bVar3;
                textColor3 = textColor6;
                i4 = 0;
            } else {
                if (cVar != null) {
                    observableInt = cVar.u;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    bVar = bVar3;
                    textColor3 = textColor6;
                    i4 = observableInt.b;
                } else {
                    bVar = bVar3;
                    textColor3 = textColor6;
                    i4 = 0;
                }
            }
            str5 = str6;
            iconColor = iconColor2;
            j3 = j10;
        } else {
            j3 = j2;
            j8 = 48;
            j4 = 56;
            j5 = 52;
            j6 = 49;
            j7 = 50;
            dimension = 0.0f;
            str = null;
            textColor = null;
            str2 = null;
            textColor2 = null;
            gVar = null;
            str3 = null;
            textColor3 = null;
            bVar = null;
            iconColor = null;
            textColor4 = null;
            str4 = null;
            str5 = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        long j11 = j3 & j8;
        if (j11 != 0) {
            z8 = z7 ? z6 : false;
        } else {
            z8 = false;
        }
        if ((j3 & j7) != 0) {
            textColor5 = textColor;
            bVar2 = bVar;
            if (androidx.databinding.z.p >= 21) {
                this.w.setImageTintList(ColorStateList.valueOf(i5));
            }
        } else {
            textColor5 = textColor;
            bVar2 = bVar;
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.w, z5);
            com.facebook.appevents.c.z0(this.x, z2);
            com.bumptech.glide.d.y0(this.y, str2);
            com.facebook.appevents.c.z0(this.y, z);
            com.facebook.appevents.c.e0(this.y, textColor2);
            com.facebook.appevents.c.o0(this.z, gVar);
            kotlin.jvm.internal.m.e0(this.z, dimension);
            com.facebook.appevents.c.z0(this.A, z6);
            this.A.setTextColor(textColor3);
            com.facebook.appevents.c.z0(this.B, z3);
            this.B.setTextColor(textColor3);
            com.bumptech.glide.d.y0(this.C, str3);
            com.facebook.appevents.c.z0(this.C, z3);
            this.C.setTextColor(textColor3);
            com.bumptech.glide.d.y0(this.D, str);
            com.facebook.appevents.c.z0(this.D, z4);
            this.D.setTextColor(textColor3);
            this.E.setDataModel(bVar2);
            this.F.setTextColor(textColor5);
            com.bumptech.glide.d.y0(this.F, str5);
            com.bumptech.glide.d.y0(this.G, str4);
            com.facebook.appevents.c.z0(this.G, z6);
            com.facebook.appevents.c.e0(this.G, textColor4);
            com.facebook.appevents.c.d0(this.H, iconColor);
            com.facebook.appevents.c.z0(this.H, z8);
        }
        if ((j3 & j4) != 0) {
            this.z.setCardBackgroundColor(i4);
        }
        if ((j3 & j5) != 0) {
            this.z.setStrokeColor(i3);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.swiggylynx.utils.f.M(this.z, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 32L;
        }
        C();
    }
}
