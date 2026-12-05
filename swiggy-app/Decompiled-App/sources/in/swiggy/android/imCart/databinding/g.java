package in.swiggy.android.imCart.databinding;

import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.CommonImageView;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.bottomhalfcards.TopRoundedCardView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.halfcard.flashSale.HalfCardType;
import in.swiggy.android.imCart.m0;
import in.swiggy.android.imCart.p0;
import in.swiggy.android.instamart_base.product.ViewStyling;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public in.swiggy.android.imCart.halfcard.flashSale.d B;
    public w0 C;
    public long D;
    public final NormalButton w;
    public final CommonImageView x;
    public final CommonImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(m0.half_card_image_bottom_barrier, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, E);
        NormalButton normalButton = (NormalButton) objArrX[5];
        TopRoundedCardView topRoundedCardView = (TopRoundedCardView) objArrX[0];
        CommonImageView commonImageView = (CommonImageView) objArrX[2];
        CommonImageView commonImageView2 = (CommonImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = normalButton;
        this.x = commonImageView;
        this.y = commonImageView2;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.D = -1L;
        normalButton.setTag(null);
        topRoundedCardView.setTag(null);
        commonImageView.setTag(null);
        commonImageView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.imCart.halfcard.flashSale.d) obj;
        synchronized (this) {
            this.D |= 32;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0111  */
    /* JADX WARN: Code duplicated, block: B:80:0x0119  */
    /* JADX WARN: Code duplicated, block: B:81:0x0120  */
    /* JADX WARN: Code duplicated, block: B:83:0x0123  */
    /* JADX WARN: Code duplicated, block: B:84:0x0126  */
    /* JADX WARN: Code duplicated, block: B:86:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:91:0x013b  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String string;
        boolean z;
        int i2;
        ViewStyling viewStyling;
        Spanned spanned;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        int i3;
        String str;
        w0 w0Var;
        Drawable drawable;
        String string2;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        Spanned spanned2;
        ViewStyling viewStyling2;
        in.swiggy.android.dls.imageloading.g gVar2;
        in.swiggy.android.dls.imageloading.h hVar2;
        long j5;
        w0 w0Var2;
        Drawable drawable2;
        int i4;
        long j6;
        String str2;
        long j7;
        ObservableField observableField;
        long j8;
        ObservableField observableField2;
        long j9;
        boolean z3;
        long j10;
        ObservableField observableField3;
        ObservableField observableField4;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.imCart.halfcard.flashSale.d dVar = this.B;
        long j11 = 96;
        long j12 = 97;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                spanned2 = null;
            } else {
                ObservableField observableField5 = dVar != null ? dVar.f52358l : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    spanned2 = (Spanned) observableField5.e();
                } else {
                    spanned2 = null;
                }
            }
            if ((j2 & 106) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.p;
                    j3 = 112;
                    gVar2 = (in.swiggy.android.dls.imageloading.g) dVar.f52356j.getF87262a();
                    hVar2 = (in.swiggy.android.dls.imageloading.h) dVar.f52355i.getF87262a();
                    j4 = 100;
                    observableField4 = dVar.o;
                } else {
                    j3 = 112;
                    j4 = 100;
                    observableField3 = null;
                    gVar2 = null;
                    hVar2 = null;
                    observableField4 = null;
                }
                R(1, observableField3);
                R(3, observableField4);
                viewStyling2 = observableField3 != null ? (ViewStyling) observableField3.e() : null;
                String str3 = observableField4 != null ? (String) observableField4.e() : null;
                j5 = j2 & 96;
                if (j5 != 0) {
                    if (dVar != null) {
                        if (dVar.S3() == HalfCardType.KYC_POPUP) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        w0Var2 = this.C;
                        if (w0Var2 == null) {
                            w0Var2 = new w0(19);
                            this.C = w0Var2;
                        }
                        w0Var2.b = dVar;
                        drawable2 = (Drawable) dVar.n.getF87262a();
                    } else {
                        z3 = false;
                        w0Var2 = null;
                        drawable2 = null;
                    }
                    if (j5 != 0) {
                        if (z3) {
                            j10 = 5120;
                        } else {
                            j10 = 2560;
                        }
                        j2 |= j10;
                    }
                    i3 = 8;
                    if (z3) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    if (z3) {
                        i3 = 0;
                    }
                } else {
                    j11 = 96;
                    i3 = 0;
                    w0Var2 = null;
                    drawable2 = null;
                    i4 = 0;
                }
                j6 = j2 & j4;
                if (j6 != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.q;
                    } else {
                        observableField2 = null;
                    }
                    R(2, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j9 = 256;
                        } else {
                            j9 = 128;
                        }
                        j2 |= j9;
                    }
                } else {
                    str2 = null;
                    z = false;
                }
                j7 = j2 & j3;
                if (j7 != 0) {
                    if (dVar != null) {
                        observableField = dVar.f52359m;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        string = (String) observableField.e();
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j7 != 0) {
                        if (z2) {
                            j8 = 16384;
                        } else {
                            j8 = 8192;
                        }
                        j2 |= j8;
                    }
                } else {
                    string = null;
                    z2 = false;
                }
                string2 = str2;
                drawable = drawable2;
                w0Var = w0Var2;
                str = str3;
                hVar = hVar2;
                gVar = gVar2;
                spanned = spanned2;
                viewStyling = viewStyling2;
                i2 = i4;
            } else {
                j3 = 112;
                j4 = 100;
                viewStyling2 = null;
                gVar2 = null;
                hVar2 = null;
            }
            j5 = j2 & 96;
            if (j5 != 0) {
                if (dVar != null) {
                    if (dVar.S3() == HalfCardType.KYC_POPUP) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    w0Var2 = this.C;
                    if (w0Var2 == null) {
                        w0Var2 = new w0(19);
                        this.C = w0Var2;
                    }
                    w0Var2.b = dVar;
                    drawable2 = (Drawable) dVar.n.getF87262a();
                } else {
                    z3 = false;
                    w0Var2 = null;
                    drawable2 = null;
                }
                if (j5 != 0) {
                    if (z3) {
                        j10 = 5120;
                    } else {
                        j10 = 2560;
                    }
                    j2 |= j10;
                }
                i3 = 8;
                if (z3) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                if (z3) {
                    i3 = 0;
                }
            } else {
                j11 = 96;
                i3 = 0;
                w0Var2 = null;
                drawable2 = null;
                i4 = 0;
            }
            j6 = j2 & j4;
            if (j6 != 0) {
                if (dVar != null) {
                    observableField2 = dVar.q;
                } else {
                    observableField2 = null;
                }
                R(2, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (j6 != 0) {
                    if (z) {
                        j9 = 256;
                    } else {
                        j9 = 128;
                    }
                    j2 |= j9;
                }
            } else {
                str2 = null;
                z = false;
            }
            j7 = j2 & j3;
            if (j7 != 0) {
                if (dVar != null) {
                    observableField = dVar.f52359m;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    string = (String) observableField.e();
                } else {
                    string = null;
                }
                if (string == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (j7 != 0) {
                    if (z2) {
                        j8 = 16384;
                    } else {
                        j8 = 8192;
                    }
                    j2 |= j8;
                }
            } else {
                string = null;
                z2 = false;
            }
            string2 = str2;
            drawable = drawable2;
            w0Var = w0Var2;
            str = str3;
            hVar = hVar2;
            gVar = gVar2;
            spanned = spanned2;
            viewStyling = viewStyling2;
            i2 = i4;
        } else {
            j11 = 96;
            j12 = 97;
            j3 = 112;
            j4 = 100;
            string = null;
            z = false;
            i2 = 0;
            viewStyling = null;
            spanned = null;
            gVar = null;
            hVar = null;
            i3 = 0;
            str = null;
            w0Var = null;
            drawable = null;
            string2 = null;
            z2 = false;
        }
        long j13 = j2 & j4;
        if (j13 == 0) {
            string2 = null;
        } else if (z) {
            string2 = this.w.getResources().getString(p0.proceed);
        }
        long j14 = j2 & j3;
        if (j14 == 0) {
            string = null;
        } else if (z2) {
            string = this.A.getResources().getString(p0.title_flash_sale_redemption_limit_exceed);
        }
        if ((j2 & j11) != 0) {
            com.facebook.appevents.c.o0(this.w, w0Var);
            m.d(this.x, i3);
            m.d(this.y, i2);
            this.y.setImageDrawable(drawable);
        }
        if (j13 != 0) {
            com.bumptech.glide.d.y0(this.w, string2);
        }
        if ((j2 & 64) != 0) {
            this.w.setButtonSize(NormalButtonSize.Large);
            this.w.setButtonType(ButtonType.Primary);
        }
        if ((j2 & 106) != 0) {
            CommonImageView commonImageView = this.x;
            commonImageView.getClass();
            if (commonImageView.getVisibility() == 0 && str != null && !StringsKt.T(str) && hVar != null && gVar != null) {
                if (viewStyling != null && viewStyling.getWidth() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && viewStyling.getHeight() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (layoutParams = commonImageView.getLayoutParams()) != null) {
                    float f2 = commonImageView.getResources().getDisplayMetrics().density;
                    layoutParams.width = kotlin.math.c.b(viewStyling.getWidth() * f2);
                    layoutParams.height = kotlin.math.c.b(viewStyling.getHeight() * f2);
                    commonImageView.setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = commonImageView.getLayoutParams();
                gVar.a(hVar.b(layoutParams2.height, layoutParams2.width, str), commonImageView, new com.google.android.material.snackbar.e(commonImageView, 21));
            }
        }
        if ((j2 & j12) != 0) {
            com.bumptech.glide.d.y0(this.z, spanned);
        }
        if (j14 != 0) {
            com.bumptech.glide.d.y0(this.A, string);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 64L;
        }
        C();
    }
}
