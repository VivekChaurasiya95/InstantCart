package in.swiggy.android.mxn.databinding;

import android.content.res.Resources;
import android.text.Spannable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;
import in.swiggy.dls.im.componentkit.items.shoppingList.ShoppingListItemSelectButton;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final View A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final MaterialCardView E;
    public final DlsTextView F;
    public in.swiggy.android.mxn.instamart.shoppingList.search.c G;
    public final DlsTextView H;
    public final CardView I;
    public final ImageCard J;
    public final DlsTextView K;
    public long L;
    public final ShoppingListItemSelectButton w;
    public final DlsStrikethroughTextView x;
    public final DlsTextView y;
    public final DiscountRibbon z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.image_layout, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, M);
        ShoppingListItemSelectButton shoppingListItemSelectButton = (ShoppingListItemSelectButton) objArrX[13];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[12];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        DiscountRibbon discountRibbon = (DiscountRibbon) objArrX[4];
        View view2 = (View) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[10];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[6];
        this.w = shoppingListItemSelectButton;
        this.x = dlsStrikethroughTextView;
        this.y = dlsTextView;
        this.z = discountRibbon;
        this.A = view2;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.D = dlsTextView4;
        this.E = materialCardView;
        this.F = dlsTextView5;
        this.L = -1L;
        shoppingListItemSelectButton.setTag(null);
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[1];
        this.H = dlsTextView6;
        dlsTextView6.setTag(null);
        CardView cardView = (CardView) objArrX[2];
        this.I = cardView;
        cardView.setTag(null);
        ImageCard imageCard = (ImageCard) objArrX[3];
        this.J = imageCard;
        imageCard.setTag(null);
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[5];
        this.K = dlsTextView7;
        dlsTextView7.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        dlsTextView.setTag(null);
        discountRibbon.setTag(null);
        view2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        materialCardView.setTag(null);
        dlsTextView5.setTag(null);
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
        this.G = (in.swiggy.android.mxn.instamart.shoppingList.search.c) obj;
        synchronized (this) {
            this.L |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01da  */
    /* JADX WARN: Code duplicated, block: B:118:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:129:0x021c  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0170  */
    /* JADX WARN: Code duplicated, block: B:81:0x0175  */
    /* JADX WARN: Code duplicated, block: B:84:0x017d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0184  */
    /* JADX WARN: Code duplicated, block: B:89:0x018d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x018f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a3  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        float dimension;
        float f2;
        float f3;
        String str;
        in.swiggy.dls.im.componentkit.items.shoppingList.c cVar;
        Spannable spannable;
        String str2;
        String str3;
        String str4;
        String str5;
        in.swiggy.android.dls.imageloading.h hVar;
        String str6;
        TextColor textColor;
        boolean z9;
        boolean z10;
        Resources resources;
        int i3;
        int i4;
        boolean z11;
        String str7;
        String str8;
        String str9;
        boolean z12;
        boolean z13;
        boolean z14;
        in.swiggy.dls.im.componentkit.items.shoppingList.c cVar2;
        in.swiggy.dls.im.componentkit.items.shoppingList.c cVar3;
        String str10;
        TextColor textColor2;
        String str11;
        Spannable spannable2;
        Spannable spannable3;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        boolean z15;
        boolean z16;
        String str12;
        String str13;
        String str14;
        boolean z17;
        boolean z18;
        in.swiggy.android.dls.imageloading.h hVar2;
        boolean z19;
        String str15;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.mxn.instamart.shoppingList.search.c cVar4 = this.G;
        long j9 = 511 & j2;
        float dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            long j10 = j2 & 384;
            if (j10 != 0) {
                if (cVar4 != null) {
                    z15 = cVar4.f59990m;
                    j3 = 448;
                    z16 = cVar4.q;
                    str12 = cVar4.f59987j;
                    j4 = 416;
                    str13 = cVar4.p;
                    str14 = cVar4.f59985h;
                    j5 = 400;
                    z17 = cVar4.f59986i;
                    z18 = cVar4.f59980c;
                    j6 = 392;
                    hVar2 = cVar4.f59981d;
                    z19 = cVar4.f59989l;
                    j7 = 388;
                    str15 = cVar4.f59988k;
                } else {
                    j3 = 448;
                    j4 = 416;
                    j5 = 400;
                    j6 = 392;
                    j7 = 388;
                    z15 = false;
                    z16 = false;
                    str12 = null;
                    str13 = null;
                    str14 = null;
                    z17 = false;
                    z18 = false;
                    hVar2 = null;
                    z19 = false;
                    str15 = null;
                }
                if (j10 != 0) {
                    j2 |= z15 ? 22020096L : 11010048L;
                }
                if ((j2 & 384) != 0) {
                    j2 |= z17 ? 262144L : 131072L;
                }
                if ((j2 & 384) != 0) {
                    j2 = z18 ? j2 | 65536 : j2 | 32768;
                }
                if ((j2 & 384) != 0) {
                    j2 |= z19 ? 17408L : 8704L;
                }
                CardView cardView = this.I;
                float dimension3 = z15 ? cardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp) : cardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                CardView cardView2 = this.I;
                dimension = z15 ? cardView2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_4dp) : cardView2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                int iN = androidx.databinding.z.n(this.E, z15 ? in.swiggy.android.imCart.j0.variant_item_save_save_blue : in.swiggy.dls.componentkit.d.white);
                View view = this.A;
                float dimension4 = z17 ? view.getResources().getDimension(in.swiggy.android.mxn.i.dimen_184dp) : view.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_196dp);
                f2 = dimension3;
                f3 = dimension4;
                boolean z20 = z15;
                i4 = iN;
                j2 = j2;
                str = str15;
                z14 = z19;
                hVar = hVar2;
                z13 = z18;
                z12 = z17;
                str9 = str14;
                str8 = str13;
                str7 = str12;
                z11 = z16;
                z3 = z20;
            } else {
                j3 = 448;
                j4 = 416;
                j5 = 400;
                j6 = 392;
                j7 = 388;
                f3 = 0.0f;
                f2 = 0.0f;
                dimension = 0.0f;
                i4 = 0;
                z3 = false;
                z11 = false;
                str7 = null;
                str8 = null;
                str9 = null;
                z12 = false;
                z13 = false;
                hVar = null;
                z14 = false;
                str = null;
            }
            long j11 = j2;
            if ((j2 & 385) != 0) {
                ObservableField observableField5 = cVar4 != null ? cVar4.v : null;
                R(0, observableField5);
                cVar2 = observableField5 != null ? (in.swiggy.dls.im.componentkit.items.shoppingList.c) observableField5.e() : null;
                if ((j11 & 386) != 0) {
                    if (cVar4 != null) {
                        observableField4 = cVar4.t;
                    } else {
                        observableField4 = null;
                    }
                    cVar3 = cVar2;
                    R(1, observableField4);
                    str10 = observableField4 != null ? (String) observableField4.e() : null;
                    if ((j11 & j7) != 0) {
                        if (cVar4 != null) {
                            observableField3 = cVar4.o;
                        } else {
                            observableField3 = null;
                        }
                        str5 = str10;
                        R(2, observableField3);
                        textColor2 = observableField3 != null ? (TextColor) observableField3.e() : null;
                        if ((j11 & j6) != 0) {
                            if (cVar4 != null) {
                                observableField2 = cVar4.s;
                            } else {
                                observableField2 = null;
                            }
                            textColor = textColor2;
                            R(3, observableField2);
                            str11 = observableField2 != null ? (String) observableField2.e() : null;
                            if ((j11 & j5) != 0) {
                                if (cVar4 != null) {
                                    observableField = cVar4.n;
                                } else {
                                    observableField = null;
                                }
                                str6 = str11;
                                R(4, observableField);
                                spannable2 = observableField != null ? (Spannable) observableField.e() : null;
                                if ((j11 & j4) != 0) {
                                    if (cVar4 != null) {
                                        observableBoolean2 = cVar4.u;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    spannable3 = spannable2;
                                    R(5, observableBoolean2);
                                    z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                                    if ((j11 & j3) == 0) {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    } else {
                                        if (cVar4 != null) {
                                            observableBoolean = cVar4.r;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        R(6, observableBoolean);
                                        if (observableBoolean != null) {
                                            i2 = i4;
                                            z8 = z14;
                                            z5 = observableBoolean.b;
                                            z = false;
                                        } else {
                                            i2 = i4;
                                            z8 = z14;
                                            z = false;
                                            z5 = false;
                                        }
                                    }
                                    String str16 = str8;
                                    z4 = z11;
                                    cVar = cVar3;
                                    j8 = j11;
                                    z6 = z12;
                                    z7 = z13;
                                    str3 = str16;
                                    str4 = str9;
                                    str2 = str7;
                                    spannable = spannable3;
                                } else {
                                    spannable3 = spannable2;
                                }
                                if ((j11 & j3) == 0) {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                } else {
                                    if (cVar4 != null) {
                                        observableBoolean = cVar4.r;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        i2 = i4;
                                        z8 = z14;
                                        z5 = observableBoolean.b;
                                        z = false;
                                    } else {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    }
                                }
                                String str17 = str8;
                                z4 = z11;
                                cVar = cVar3;
                                j8 = j11;
                                z6 = z12;
                                z7 = z13;
                                str3 = str17;
                                str4 = str9;
                                str2 = str7;
                                spannable = spannable3;
                            } else {
                                str6 = str11;
                            }
                            if ((j11 & j4) != 0) {
                                if (cVar4 != null) {
                                    observableBoolean2 = cVar4.u;
                                } else {
                                    observableBoolean2 = null;
                                }
                                spannable3 = spannable2;
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j11 & j3) == 0) {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                } else {
                                    if (cVar4 != null) {
                                        observableBoolean = cVar4.r;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        i2 = i4;
                                        z8 = z14;
                                        z5 = observableBoolean.b;
                                        z = false;
                                    } else {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    }
                                }
                                String str18 = str8;
                                z4 = z11;
                                cVar = cVar3;
                                j8 = j11;
                                z6 = z12;
                                z7 = z13;
                                str3 = str18;
                                str4 = str9;
                                str2 = str7;
                                spannable = spannable3;
                            } else {
                                spannable3 = spannable2;
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str19 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str19;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            textColor = textColor2;
                        }
                        if ((j11 & j5) != 0) {
                            if (cVar4 != null) {
                                observableField = cVar4.n;
                            } else {
                                observableField = null;
                            }
                            str6 = str11;
                            R(4, observableField);
                            if (observableField != null) {
                            }
                            if ((j11 & j4) != 0) {
                                if (cVar4 != null) {
                                    observableBoolean2 = cVar4.u;
                                } else {
                                    observableBoolean2 = null;
                                }
                                spannable3 = spannable2;
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j11 & j3) == 0) {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                } else {
                                    if (cVar4 != null) {
                                        observableBoolean = cVar4.r;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        i2 = i4;
                                        z8 = z14;
                                        z5 = observableBoolean.b;
                                        z = false;
                                    } else {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    }
                                }
                                String str110 = str8;
                                z4 = z11;
                                cVar = cVar3;
                                j8 = j11;
                                z6 = z12;
                                z7 = z13;
                                str3 = str110;
                                str4 = str9;
                                str2 = str7;
                                spannable = spannable3;
                            } else {
                                spannable3 = spannable2;
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str111 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str111;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            str6 = str11;
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str112 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str112;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str113 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str113;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str5 = str10;
                    }
                    if ((j11 & j6) != 0) {
                        if (cVar4 != null) {
                            observableField2 = cVar4.s;
                        } else {
                            observableField2 = null;
                        }
                        textColor = textColor2;
                        R(3, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j11 & j5) != 0) {
                            if (cVar4 != null) {
                                observableField = cVar4.n;
                            } else {
                                observableField = null;
                            }
                            str6 = str11;
                            R(4, observableField);
                            if (observableField != null) {
                            }
                            if ((j11 & j4) != 0) {
                                if (cVar4 != null) {
                                    observableBoolean2 = cVar4.u;
                                } else {
                                    observableBoolean2 = null;
                                }
                                spannable3 = spannable2;
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j11 & j3) == 0) {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                } else {
                                    if (cVar4 != null) {
                                        observableBoolean = cVar4.r;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        i2 = i4;
                                        z8 = z14;
                                        z5 = observableBoolean.b;
                                        z = false;
                                    } else {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    }
                                }
                                String str114 = str8;
                                z4 = z11;
                                cVar = cVar3;
                                j8 = j11;
                                z6 = z12;
                                z7 = z13;
                                str3 = str114;
                                str4 = str9;
                                str2 = str7;
                                spannable = spannable3;
                            } else {
                                spannable3 = spannable2;
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str115 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str115;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            str6 = str11;
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str116 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str116;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str117 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str117;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        textColor = textColor2;
                    }
                    if ((j11 & j5) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.n;
                        } else {
                            observableField = null;
                        }
                        str6 = str11;
                        R(4, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str118 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str118;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str119 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str119;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str6 = str11;
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1110 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1110;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str1111 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str1111;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    cVar3 = cVar2;
                }
                if ((j11 & j7) != 0) {
                    if (cVar4 != null) {
                        observableField3 = cVar4.o;
                    } else {
                        observableField3 = null;
                    }
                    str5 = str10;
                    R(2, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j11 & j6) != 0) {
                        if (cVar4 != null) {
                            observableField2 = cVar4.s;
                        } else {
                            observableField2 = null;
                        }
                        textColor = textColor2;
                        R(3, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j11 & j5) != 0) {
                            if (cVar4 != null) {
                                observableField = cVar4.n;
                            } else {
                                observableField = null;
                            }
                            str6 = str11;
                            R(4, observableField);
                            if (observableField != null) {
                            }
                            if ((j11 & j4) != 0) {
                                if (cVar4 != null) {
                                    observableBoolean2 = cVar4.u;
                                } else {
                                    observableBoolean2 = null;
                                }
                                spannable3 = spannable2;
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j11 & j3) == 0) {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                } else {
                                    if (cVar4 != null) {
                                        observableBoolean = cVar4.r;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        i2 = i4;
                                        z8 = z14;
                                        z5 = observableBoolean.b;
                                        z = false;
                                    } else {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    }
                                }
                                String str1112 = str8;
                                z4 = z11;
                                cVar = cVar3;
                                j8 = j11;
                                z6 = z12;
                                z7 = z13;
                                str3 = str1112;
                                str4 = str9;
                                str2 = str7;
                                spannable = spannable3;
                            } else {
                                spannable3 = spannable2;
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str1113 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str1113;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            str6 = str11;
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str1114 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str1114;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1115 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1115;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        textColor = textColor2;
                    }
                    if ((j11 & j5) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.n;
                        } else {
                            observableField = null;
                        }
                        str6 = str11;
                        R(4, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str1116 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str1116;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1117 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1117;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str6 = str11;
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1118 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1118;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str1119 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str1119;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    str5 = str10;
                }
                if ((j11 & j6) != 0) {
                    if (cVar4 != null) {
                        observableField2 = cVar4.s;
                    } else {
                        observableField2 = null;
                    }
                    textColor = textColor2;
                    R(3, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j11 & j5) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.n;
                        } else {
                            observableField = null;
                        }
                        str6 = str11;
                        R(4, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str11110 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str11110;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str11111 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str11111;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str6 = str11;
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str11112 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str11112;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11113 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11113;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    textColor = textColor2;
                }
                if ((j11 & j5) != 0) {
                    if (cVar4 != null) {
                        observableField = cVar4.n;
                    } else {
                        observableField = null;
                    }
                    str6 = str11;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str11114 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str11114;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11115 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11115;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    str6 = str11;
                }
                if ((j11 & j4) != 0) {
                    if (cVar4 != null) {
                        observableBoolean2 = cVar4.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    spannable3 = spannable2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11116 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11116;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    spannable3 = spannable2;
                }
                if ((j11 & j3) == 0) {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        i2 = i4;
                        z8 = z14;
                        z5 = observableBoolean.b;
                        z = false;
                    } else {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    }
                }
                String str11117 = str8;
                z4 = z11;
                cVar = cVar3;
                j8 = j11;
                z6 = z12;
                z7 = z13;
                str3 = str11117;
                str4 = str9;
                str2 = str7;
                spannable = spannable3;
            }
            if ((j11 & 386) != 0) {
                if (cVar4 != null) {
                    observableField4 = cVar4.t;
                } else {
                    observableField4 = null;
                }
                cVar3 = cVar2;
                R(1, observableField4);
                if (observableField4 != null) {
                }
                if ((j11 & j7) != 0) {
                    if (cVar4 != null) {
                        observableField3 = cVar4.o;
                    } else {
                        observableField3 = null;
                    }
                    str5 = str10;
                    R(2, observableField3);
                    if (observableField3 != null) {
                    }
                    if ((j11 & j6) != 0) {
                        if (cVar4 != null) {
                            observableField2 = cVar4.s;
                        } else {
                            observableField2 = null;
                        }
                        textColor = textColor2;
                        R(3, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j11 & j5) != 0) {
                            if (cVar4 != null) {
                                observableField = cVar4.n;
                            } else {
                                observableField = null;
                            }
                            str6 = str11;
                            R(4, observableField);
                            if (observableField != null) {
                            }
                            if ((j11 & j4) != 0) {
                                if (cVar4 != null) {
                                    observableBoolean2 = cVar4.u;
                                } else {
                                    observableBoolean2 = null;
                                }
                                spannable3 = spannable2;
                                R(5, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j11 & j3) == 0) {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                } else {
                                    if (cVar4 != null) {
                                        observableBoolean = cVar4.r;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(6, observableBoolean);
                                    if (observableBoolean != null) {
                                        i2 = i4;
                                        z8 = z14;
                                        z5 = observableBoolean.b;
                                        z = false;
                                    } else {
                                        i2 = i4;
                                        z8 = z14;
                                        z = false;
                                        z5 = false;
                                    }
                                }
                                String str11118 = str8;
                                z4 = z11;
                                cVar = cVar3;
                                j8 = j11;
                                z6 = z12;
                                z7 = z13;
                                str3 = str11118;
                                str4 = str9;
                                str2 = str7;
                                spannable = spannable3;
                            } else {
                                spannable3 = spannable2;
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str11119 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str11119;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            str6 = str11;
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str111110 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str111110;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str111111 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str111111;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        textColor = textColor2;
                    }
                    if ((j11 & j5) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.n;
                        } else {
                            observableField = null;
                        }
                        str6 = str11;
                        R(4, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str111112 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str111112;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str111113 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str111113;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str6 = str11;
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str111114 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str111114;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str111115 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str111115;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    str5 = str10;
                }
                if ((j11 & j6) != 0) {
                    if (cVar4 != null) {
                        observableField2 = cVar4.s;
                    } else {
                        observableField2 = null;
                    }
                    textColor = textColor2;
                    R(3, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j11 & j5) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.n;
                        } else {
                            observableField = null;
                        }
                        str6 = str11;
                        R(4, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str111116 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str111116;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str111117 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str111117;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str6 = str11;
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str111118 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str111118;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str111119 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str111119;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    textColor = textColor2;
                }
                if ((j11 & j5) != 0) {
                    if (cVar4 != null) {
                        observableField = cVar4.n;
                    } else {
                        observableField = null;
                    }
                    str6 = str11;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1111110 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1111110;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str1111111 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str1111111;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    str6 = str11;
                }
                if ((j11 & j4) != 0) {
                    if (cVar4 != null) {
                        observableBoolean2 = cVar4.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    spannable3 = spannable2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str1111112 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str1111112;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    spannable3 = spannable2;
                }
                if ((j11 & j3) == 0) {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        i2 = i4;
                        z8 = z14;
                        z5 = observableBoolean.b;
                        z = false;
                    } else {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    }
                }
                String str1111113 = str8;
                z4 = z11;
                cVar = cVar3;
                j8 = j11;
                z6 = z12;
                z7 = z13;
                str3 = str1111113;
                str4 = str9;
                str2 = str7;
                spannable = spannable3;
            } else {
                cVar3 = cVar2;
            }
            if ((j11 & j7) != 0) {
                if (cVar4 != null) {
                    observableField3 = cVar4.o;
                } else {
                    observableField3 = null;
                }
                str5 = str10;
                R(2, observableField3);
                if (observableField3 != null) {
                }
                if ((j11 & j6) != 0) {
                    if (cVar4 != null) {
                        observableField2 = cVar4.s;
                    } else {
                        observableField2 = null;
                    }
                    textColor = textColor2;
                    R(3, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j11 & j5) != 0) {
                        if (cVar4 != null) {
                            observableField = cVar4.n;
                        } else {
                            observableField = null;
                        }
                        str6 = str11;
                        R(4, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & j4) != 0) {
                            if (cVar4 != null) {
                                observableBoolean2 = cVar4.u;
                            } else {
                                observableBoolean2 = null;
                            }
                            spannable3 = spannable2;
                            R(5, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j11 & j3) == 0) {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            } else {
                                if (cVar4 != null) {
                                    observableBoolean = cVar4.r;
                                } else {
                                    observableBoolean = null;
                                }
                                R(6, observableBoolean);
                                if (observableBoolean != null) {
                                    i2 = i4;
                                    z8 = z14;
                                    z5 = observableBoolean.b;
                                    z = false;
                                } else {
                                    i2 = i4;
                                    z8 = z14;
                                    z = false;
                                    z5 = false;
                                }
                            }
                            String str1111114 = str8;
                            z4 = z11;
                            cVar = cVar3;
                            j8 = j11;
                            z6 = z12;
                            z7 = z13;
                            str3 = str1111114;
                            str4 = str9;
                            str2 = str7;
                            spannable = spannable3;
                        } else {
                            spannable3 = spannable2;
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1111115 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1111115;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        str6 = str11;
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1111116 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1111116;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str1111117 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str1111117;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    textColor = textColor2;
                }
                if ((j11 & j5) != 0) {
                    if (cVar4 != null) {
                        observableField = cVar4.n;
                    } else {
                        observableField = null;
                    }
                    str6 = str11;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str1111118 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str1111118;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str1111119 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str1111119;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    str6 = str11;
                }
                if ((j11 & j4) != 0) {
                    if (cVar4 != null) {
                        observableBoolean2 = cVar4.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    spannable3 = spannable2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11111110 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11111110;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    spannable3 = spannable2;
                }
                if ((j11 & j3) == 0) {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        i2 = i4;
                        z8 = z14;
                        z5 = observableBoolean.b;
                        z = false;
                    } else {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    }
                }
                String str11111111 = str8;
                z4 = z11;
                cVar = cVar3;
                j8 = j11;
                z6 = z12;
                z7 = z13;
                str3 = str11111111;
                str4 = str9;
                str2 = str7;
                spannable = spannable3;
            } else {
                str5 = str10;
            }
            if ((j11 & j6) != 0) {
                if (cVar4 != null) {
                    observableField2 = cVar4.s;
                } else {
                    observableField2 = null;
                }
                textColor = textColor2;
                R(3, observableField2);
                if (observableField2 != null) {
                }
                if ((j11 & j5) != 0) {
                    if (cVar4 != null) {
                        observableField = cVar4.n;
                    } else {
                        observableField = null;
                    }
                    str6 = str11;
                    R(4, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & j4) != 0) {
                        if (cVar4 != null) {
                            observableBoolean2 = cVar4.u;
                        } else {
                            observableBoolean2 = null;
                        }
                        spannable3 = spannable2;
                        R(5, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j11 & j3) == 0) {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        } else {
                            if (cVar4 != null) {
                                observableBoolean = cVar4.r;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                i2 = i4;
                                z8 = z14;
                                z5 = observableBoolean.b;
                                z = false;
                            } else {
                                i2 = i4;
                                z8 = z14;
                                z = false;
                                z5 = false;
                            }
                        }
                        String str11111112 = str8;
                        z4 = z11;
                        cVar = cVar3;
                        j8 = j11;
                        z6 = z12;
                        z7 = z13;
                        str3 = str11111112;
                        str4 = str9;
                        str2 = str7;
                        spannable = spannable3;
                    } else {
                        spannable3 = spannable2;
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11111113 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11111113;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    str6 = str11;
                }
                if ((j11 & j4) != 0) {
                    if (cVar4 != null) {
                        observableBoolean2 = cVar4.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    spannable3 = spannable2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11111114 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11111114;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    spannable3 = spannable2;
                }
                if ((j11 & j3) == 0) {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        i2 = i4;
                        z8 = z14;
                        z5 = observableBoolean.b;
                        z = false;
                    } else {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    }
                }
                String str11111115 = str8;
                z4 = z11;
                cVar = cVar3;
                j8 = j11;
                z6 = z12;
                z7 = z13;
                str3 = str11111115;
                str4 = str9;
                str2 = str7;
                spannable = spannable3;
            } else {
                textColor = textColor2;
            }
            if ((j11 & j5) != 0) {
                if (cVar4 != null) {
                    observableField = cVar4.n;
                } else {
                    observableField = null;
                }
                str6 = str11;
                R(4, observableField);
                if (observableField != null) {
                }
                if ((j11 & j4) != 0) {
                    if (cVar4 != null) {
                        observableBoolean2 = cVar4.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    spannable3 = spannable2;
                    R(5, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j11 & j3) == 0) {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    } else {
                        if (cVar4 != null) {
                            observableBoolean = cVar4.r;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            i2 = i4;
                            z8 = z14;
                            z5 = observableBoolean.b;
                            z = false;
                        } else {
                            i2 = i4;
                            z8 = z14;
                            z = false;
                            z5 = false;
                        }
                    }
                    String str11111116 = str8;
                    z4 = z11;
                    cVar = cVar3;
                    j8 = j11;
                    z6 = z12;
                    z7 = z13;
                    str3 = str11111116;
                    str4 = str9;
                    str2 = str7;
                    spannable = spannable3;
                } else {
                    spannable3 = spannable2;
                }
                if ((j11 & j3) == 0) {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        i2 = i4;
                        z8 = z14;
                        z5 = observableBoolean.b;
                        z = false;
                    } else {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    }
                }
                String str11111117 = str8;
                z4 = z11;
                cVar = cVar3;
                j8 = j11;
                z6 = z12;
                z7 = z13;
                str3 = str11111117;
                str4 = str9;
                str2 = str7;
                spannable = spannable3;
            } else {
                str6 = str11;
            }
            if ((j11 & j4) != 0) {
                if (cVar4 != null) {
                    observableBoolean2 = cVar4.u;
                } else {
                    observableBoolean2 = null;
                }
                spannable3 = spannable2;
                R(5, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j11 & j3) == 0) {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                } else {
                    if (cVar4 != null) {
                        observableBoolean = cVar4.r;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        i2 = i4;
                        z8 = z14;
                        z5 = observableBoolean.b;
                        z = false;
                    } else {
                        i2 = i4;
                        z8 = z14;
                        z = false;
                        z5 = false;
                    }
                }
                String str11111118 = str8;
                z4 = z11;
                cVar = cVar3;
                j8 = j11;
                z6 = z12;
                z7 = z13;
                str3 = str11111118;
                str4 = str9;
                str2 = str7;
                spannable = spannable3;
            } else {
                spannable3 = spannable2;
            }
            if ((j11 & j3) == 0) {
                i2 = i4;
                z8 = z14;
                z = false;
                z5 = false;
            } else {
                if (cVar4 != null) {
                    observableBoolean = cVar4.r;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    i2 = i4;
                    z8 = z14;
                    z5 = observableBoolean.b;
                    z = false;
                } else {
                    i2 = i4;
                    z8 = z14;
                    z = false;
                    z5 = false;
                }
            }
            String str11111119 = str8;
            z4 = z11;
            cVar = cVar3;
            j8 = j11;
            z6 = z12;
            z7 = z13;
            str3 = str11111119;
            str4 = str9;
            str2 = str7;
            spannable = spannable3;
        } else {
            z = false;
            j3 = 448;
            j4 = 416;
            j5 = 400;
            j6 = 392;
            j7 = 388;
            j8 = j2;
            z2 = false;
            z3 = false;
            i2 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            dimension = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            str = null;
            cVar = null;
            spannable = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            hVar = null;
            str6 = null;
            textColor = null;
        }
        boolean z21 = (j8 & 65536) != 0 ? !z3 : z;
        boolean z22 = (j8 & FileUtils.ONE_KB) != 0 ? !z6 : z;
        long j12 = j8 & 384;
        if (j12 != 0) {
            if (!z8) {
                z6 = z;
            }
            z9 = z6;
        } else {
            z9 = z;
        }
        if (j12 != 0) {
            if (!z8) {
                z22 = z;
            }
            if (z7) {
                z = z21;
            }
            if (j12 != 0) {
                j8 |= z ? 4096L : 2048L;
            }
            MaterialCardView materialCardView = this.E;
            if (z) {
                resources = materialCardView.getResources();
                i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp;
            } else {
                resources = materialCardView.getResources();
                i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp;
            }
            dimension2 = resources.getDimension(i3);
            z10 = z22;
        } else {
            str5 = str5;
            z10 = z;
        }
        float f4 = dimension2;
        if ((j8 & 385) != 0) {
            this.w.setDataModel(cVar);
        }
        if ((j8 & 384) != 0) {
            com.facebook.appevents.c.z0(this.H, z3);
            kotlin.jvm.internal.m.i0(this.I, dimension);
            kotlin.jvm.internal.m.f0(this.I, dimension);
            kotlin.jvm.internal.m.e0(this.I, dimension);
            kotlin.jvm.internal.m.j0(this.I, f2);
            in.swiggy.android.commonsui.bindingadapters.u.f(this.J, str4, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0(this.x, str3);
            com.facebook.appevents.c.z0(this.x, z4);
            kotlin.jvm.internal.m.f0(this.A, f3);
            com.bumptech.glide.d.y0(this.B, str);
            com.facebook.appevents.c.z0(this.B, z10);
            com.bumptech.glide.d.y0(this.C, str);
            com.facebook.appevents.c.z0(this.C, z9);
            kotlin.jvm.internal.m.i0(this.E, f4);
            kotlin.jvm.internal.m.f0(this.E, f4);
            this.E.setCardBackgroundColor(i2);
            com.bumptech.glide.d.y0(this.F, str2);
        }
        if ((j8 & 386) != 0) {
            com.bumptech.glide.d.y0(this.K, str5);
        }
        if ((j8 & j4) != 0) {
            boolean z23 = z2;
            com.facebook.appevents.c.z0(this.K, z23);
            com.facebook.appevents.c.z0(this.z, z23);
        }
        if ((j8 & j5) != 0) {
            com.bumptech.glide.d.y0(this.y, spannable);
        }
        if ((j8 & j7) != 0) {
            this.y.setTextColor(textColor);
        }
        if ((j8 & j6) != 0) {
            com.bumptech.glide.d.y0(this.D, str6);
        }
        if ((j8 & j3) != 0) {
            com.facebook.appevents.c.z0(this.D, z5);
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
