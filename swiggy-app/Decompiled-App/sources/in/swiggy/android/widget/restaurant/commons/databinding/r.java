package in.swiggy.android.widget.restaurant.commons.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends z {
    public final RestaurantRatingComponent A;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public in.swiggy.android.widget.restaurant.commons.commons.b E;
    public long F;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final LinearLayout y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[1];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[4];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = linearLayout;
        this.z = dlsTextView2;
        this.A = restaurantRatingComponent;
        this.B = dlsTextView3;
        this.C = dlsTextView4;
        this.D = dlsTextView5;
        this.F = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
        restaurantRatingComponent.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.commons.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.commons.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.F |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x011b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0128  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:47:0x013d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:52:0x015e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        int i2;
        int i3;
        int i4;
        TextStyleV2 textStyleV2;
        String str;
        String strA;
        String str2;
        String string;
        int i5;
        String str3;
        boolean z2;
        boolean z3;
        String str4;
        in.swiggy.dls.componentkit.rating.b bVar;
        boolean z4;
        TextColor textColor;
        TextColor textColor2;
        int i6;
        boolean z5;
        String string2;
        TextColor textColor3;
        ObservableInt observableInt;
        ObservableField observableField;
        boolean z6;
        String str5;
        boolean z7;
        boolean z8;
        Integer num;
        TextStyleV2 textStyleV3;
        String str6;
        boolean z9;
        int iIntValue;
        Integer num2;
        String str7;
        Integer num3;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.commons.b bVar2 = this.E;
        long j7 = 24;
        if ((31 & j2) != 0) {
            long j8 = j2 & 24;
            if (j8 != 0) {
                if (bVar2 != null) {
                    z8 = bVar2.y;
                    j4 = 28;
                    num = (Integer) bVar2.q.getF87262a();
                    textStyleV3 = bVar2.s;
                    j5 = 26;
                    z9 = bVar2.F;
                    iIntValue = ((Number) bVar2.z.getF87262a()).intValue();
                    j6 = 25;
                    num2 = (Integer) bVar2.p.getF87262a();
                    str7 = bVar2.u;
                    num3 = bVar2.t;
                    bVar = bVar2.H;
                    strA = bVar2.a();
                    str6 = bVar2.E;
                    z7 = bVar2.D;
                    z6 = bVar2.v;
                    str5 = bVar2.A;
                } else {
                    j4 = 28;
                    j5 = 26;
                    j6 = 25;
                    z6 = false;
                    str5 = null;
                    z7 = false;
                    z8 = false;
                    num = null;
                    textStyleV3 = null;
                    str6 = null;
                    z9 = false;
                    iIntValue = 0;
                    num2 = null;
                    str7 = null;
                    num3 = null;
                    bVar = null;
                    strA = null;
                }
                if (j8 != 0) {
                    j2 |= z8 ? 64L : 32L;
                }
                int iF = z.F(num);
                int iF2 = z.F(num2);
                z = z6;
                String str8 = str5;
                String string3 = this.z.getResources().getString(in.swiggy.android.widget.restaurant.commons.g.rating_content_description, str7);
                int iF3 = z.F(num3);
                str2 = string3;
                string2 = this.x.getResources().getString(in.swiggy.android.widget.restaurant.commons.g.cuisine_content_description, str6);
                z2 = z9;
                str4 = str7;
                textStyleV2 = textStyleV3;
                i5 = iIntValue;
                i2 = iF;
                str3 = str6;
                z3 = z7;
                i3 = iF2;
                string = this.D.getResources().getString(in.swiggy.android.widget.restaurant.commons.g.sla_content_description, str8);
                z4 = z8;
                i4 = iF3;
                j2 = j2;
            } else {
                j7 = 24;
                j4 = 28;
                j5 = 26;
                j6 = 25;
                string = null;
                i4 = 0;
                z3 = false;
                z4 = false;
                i2 = 0;
                i3 = 0;
                textStyleV2 = null;
                str3 = null;
                z2 = false;
                i5 = 0;
                str4 = null;
                bVar = null;
                strA = null;
                z = false;
                str2 = null;
                string2 = null;
            }
            if ((j2 & j6) != 0) {
                j3 = j2;
                ObservableField observableField2 = bVar2 != null ? bVar2.f77199j : null;
                R(0, observableField2);
                textColor3 = observableField2 != null ? (TextColor) observableField2.e() : null;
                if ((j3 & j5) != 0) {
                    if (bVar2 != null) {
                        observableField = bVar2.r;
                    } else {
                        observableField = null;
                    }
                    textColor = textColor3;
                    R(1, observableField);
                    textColor2 = observableField != null ? (TextColor) observableField.e() : null;
                    if ((j3 & j4) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar2 != null) {
                            observableInt = bVar2.f77200k;
                        } else {
                            observableInt = null;
                        }
                        R(2, observableInt);
                        if (observableInt != null) {
                            i6 = observableInt.b;
                        } else {
                            i6 = 0;
                        }
                    }
                    str = string2;
                } else {
                    textColor = textColor3;
                }
                if ((j3 & j4) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.f77200k;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                str = string2;
            } else {
                j3 = j2;
            }
            if ((j3 & j5) != 0) {
                if (bVar2 != null) {
                    observableField = bVar2.r;
                } else {
                    observableField = null;
                }
                textColor = textColor3;
                R(1, observableField);
                if (observableField != null) {
                }
                if ((j3 & j4) == 0) {
                    i6 = 0;
                } else {
                    if (bVar2 != null) {
                        observableInt = bVar2.f77200k;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i6 = observableInt.b;
                    } else {
                        i6 = 0;
                    }
                }
                str = string2;
            } else {
                textColor = textColor3;
            }
            if ((j3 & j4) == 0) {
                i6 = 0;
            } else {
                if (bVar2 != null) {
                    observableInt = bVar2.f77200k;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
            str = string2;
        } else {
            j3 = j2;
            j7 = 24;
            j4 = 28;
            j5 = 26;
            j6 = 25;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            textStyleV2 = null;
            str = null;
            strA = null;
            str2 = null;
            string = null;
            i5 = 0;
            str3 = null;
            z2 = false;
            z3 = false;
            str4 = null;
            bVar = null;
            z4 = false;
            textColor = null;
            textColor2 = null;
            i6 = 0;
        }
        long j9 = j3 & j7;
        if (j9 != 0) {
            z5 = z4 ? z : false;
        } else {
            z5 = false;
        }
        if (j9 != 0) {
            String str9 = str2;
            com.facebook.appevents.c.z0(this.w, z5);
            com.facebook.appevents.c.i0(this.w, i5);
            float f2 = i4;
            kotlin.jvm.internal.m.j0(this.x, f2);
            com.bumptech.glide.d.y0(this.x, str3);
            com.facebook.appevents.c.z0(this.x, z2);
            in.swiggy.android.dodineoutwidgets.di.a.P(this.x, textStyleV2);
            kotlin.jvm.internal.m.j0(this.z, f2);
            com.bumptech.glide.d.y0(this.z, str4);
            in.swiggy.android.dodineoutwidgets.di.a.P(this.z, textStyleV2);
            kotlin.jvm.internal.m.i0(this.A, i3);
            kotlin.jvm.internal.m.f0(this.A, i2);
            this.A.setDataModel(bVar);
            kotlin.jvm.internal.m.j0(this.B, f2);
            com.facebook.appevents.c.z0(this.B, z3);
            in.swiggy.android.dodineoutwidgets.di.a.P(this.B, textStyleV2);
            kotlin.jvm.internal.m.j0(this.C, f2);
            com.facebook.appevents.c.z0(this.C, z2);
            in.swiggy.android.dodineoutwidgets.di.a.P(this.C, textStyleV2);
            kotlin.jvm.internal.m.j0(this.D, f2);
            com.bumptech.glide.d.y0(this.D, strA);
            com.facebook.appevents.c.z0(this.D, z);
            in.swiggy.android.dodineoutwidgets.di.a.P(this.D, textStyleV2);
            if (z.p >= 4) {
                this.x.setContentDescription(str);
                this.z.setContentDescription(str9);
                this.D.setContentDescription(string);
            }
        }
        if ((j3 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.X(this.w, i6);
        }
        if ((j3 & j5) != 0) {
            TextColor textColor4 = textColor2;
            com.facebook.appevents.c.e0(this.x, textColor4);
            com.facebook.appevents.c.e0(this.z, textColor4);
        }
        if ((j3 & 16) != 0) {
            com.facebook.appevents.c.Q(this.y, true);
        }
        if ((j3 & j6) != 0) {
            com.facebook.appevents.c.e0(this.D, textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 16L;
        }
        C();
    }
}
