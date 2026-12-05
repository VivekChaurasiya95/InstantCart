package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b B;
    public final LinearLayout C;
    public long D;
    public final ShapeableImageView w;
    public final MaterialCardView x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.text_section, 6);
        sparseIntArray.put(in.swiggy.android.mxn.k.media_container, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, E);
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[4];
        ImageView imageView = (ImageView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = shapeableImageView;
        this.x = materialCardView;
        this.y = imageView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.D = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.C = linearLayout;
        linearLayout.setTag(null);
        shapeableImageView.setTag(null);
        materialCardView.setTag(null);
        imageView.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b) obj;
        synchronized (this) {
            this.D |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0169  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0201  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        long j6;
        int i2;
        String str;
        String str2;
        int i3;
        int i4;
        String str3;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        int i5;
        int i6;
        String str4;
        TextColor textColor;
        TextColor textColor2;
        int iF;
        float f7;
        float f8;
        float f9;
        String str5;
        TextStyleV2 textStyleV4;
        TextStyleV2 textStyleV5;
        String str6;
        float f10;
        TextColor textColor3;
        TextColor textColor4;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        float f11;
        float f12;
        int i7;
        String str7;
        TextStyleV2 textStyleV6;
        int i8;
        String str8;
        TextStyleV2 textStyleV7;
        boolean z;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b bVar = this.B;
        long j7 = 24;
        if ((31 & j2) != 0) {
            long j8 = j2 & 24;
            if (j8 != 0) {
                if (bVar != null) {
                    str4 = bVar.f58640g;
                    String str9 = bVar.r;
                    j3 = 28;
                    TextStyleV2 textStyleV8 = bVar.f58642i;
                    float f13 = bVar.f58646m;
                    j4 = 26;
                    float f14 = bVar.p;
                    float f15 = bVar.o;
                    j5 = 25;
                    str6 = bVar.f58645l;
                    i5 = bVar.f58636c;
                    z = bVar.q;
                    i6 = bVar.s;
                    int i9 = bVar.v;
                    float f16 = bVar.u;
                    TextStyleV2 textStyleV9 = bVar.f58641h;
                    float f17 = bVar.n;
                    int i10 = bVar.b;
                    str7 = bVar.f58639f;
                    i7 = i10;
                    f9 = f17;
                    f6 = f16;
                    f8 = f15;
                    f12 = f14;
                    f11 = f13;
                    textStyleV7 = textStyleV8;
                    str8 = str9;
                    i8 = i9;
                    textStyleV6 = textStyleV9;
                } else {
                    j3 = 28;
                    j4 = 26;
                    j5 = 25;
                    f11 = 0.0f;
                    f12 = 0.0f;
                    f8 = 0.0f;
                    f6 = 0.0f;
                    f9 = 0.0f;
                    i7 = 0;
                    str7 = null;
                    textStyleV6 = null;
                    i8 = 0;
                    str8 = null;
                    textStyleV7 = null;
                    str6 = null;
                    i5 = 0;
                    z = false;
                    i6 = 0;
                    str4 = null;
                }
                if (j8 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                int i11 = z ? 0 : 8;
                f7 = f11;
                str3 = str8;
                i3 = i8;
                str5 = str7;
                TextStyleV2 textStyleV10 = textStyleV6;
                i2 = i7;
                j2 = j2;
                f10 = f12;
                textStyleV5 = textStyleV7;
                i4 = i11;
                textStyleV4 = textStyleV10;
            } else {
                j7 = 24;
                j3 = 28;
                j4 = 26;
                j5 = 25;
                f7 = 0.0f;
                f8 = 0.0f;
                f6 = 0.0f;
                f9 = 0.0f;
                i2 = 0;
                str5 = null;
                textStyleV4 = null;
                i3 = 0;
                i4 = 0;
                str3 = null;
                textStyleV5 = null;
                str6 = null;
                i5 = 0;
                i6 = 0;
                f10 = 0.0f;
                str4 = null;
            }
            long j9 = j2;
            if ((j2 & j5) != 0) {
                ObservableField observableField3 = bVar != null ? bVar.f58643j : null;
                R(0, observableField3);
                textColor3 = observableField3 != null ? (TextColor) observableField3.e() : null;
                if ((j9 & j4) != 0) {
                    if (bVar != null) {
                        observableField2 = bVar.f58644k;
                    } else {
                        observableField2 = null;
                    }
                    textColor2 = textColor3;
                    R(1, observableField2);
                    textColor4 = observableField2 != null ? (TextColor) observableField2.e() : null;
                    if ((j9 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.t;
                        } else {
                            observableField = null;
                        }
                        R(2, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        TextStyleV2 textStyleV11 = textStyleV4;
                        str2 = str5;
                        str = str6;
                        textStyleV3 = textStyleV5;
                        textStyleV2 = textStyleV11;
                        textColor = textColor4;
                        f4 = f7;
                        f5 = f8;
                        f3 = f9;
                        iF = androidx.databinding.z.F(num);
                        f2 = f10;
                        j6 = j9;
                    } else {
                        TextStyleV2 textStyleV12 = textStyleV4;
                        str2 = str5;
                        str = str6;
                        textStyleV3 = textStyleV5;
                        textStyleV2 = textStyleV12;
                        textColor = textColor4;
                        f4 = f7;
                        f2 = f10;
                        f5 = f8;
                        f3 = f9;
                        j6 = j9;
                    }
                    if ((j6 & j7) != 0) {
                        kotlin.jvm.internal.m.k0(i2, this.C);
                        kotlin.jvm.internal.m.c0(i5, this.C);
                        androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
                        ShapeableImageView shapeableImageView = this.w;
                        int i12 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                        shapeableImageView.getClass();
                        com.google.android.material.shape.m mVarE = shapeableImageView.getShapeAppearanceModel().e();
                        mVarE.i(f4);
                        mVarE.k(f3);
                        mVarE.g(f5);
                        mVarE.e(f2);
                        shapeableImageView.setShapeAppearanceModel(mVarE.a());
                        kotlin.jvm.internal.m.d(this.x, i4);
                        in.swiggy.android.swiggylynx.utils.f.M(this.x, i3);
                        com.facebook.appevents.c.j0(this.x, i6);
                        androidx.compose.foundation.text.contextmenu.internal.z.M(this.x, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), null, null);
                        androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str3);
                        com.bumptech.glide.d.y0(this.z, str2);
                        in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
                        com.bumptech.glide.d.y0(this.A, str4);
                        in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV3);
                    }
                    if ((j6 & j3) != 0) {
                        this.x.setStrokeColor(iF);
                    }
                    if ((j6 & j5) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor2);
                    }
                    if ((j6 & j4) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.n(this.A, textColor);
                    }
                }
                textColor2 = textColor3;
                if ((j9 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.t;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    TextStyleV2 textStyleV13 = textStyleV4;
                    str2 = str5;
                    str = str6;
                    textStyleV3 = textStyleV5;
                    textStyleV2 = textStyleV13;
                    textColor = textColor4;
                    f4 = f7;
                    f5 = f8;
                    f3 = f9;
                    iF = androidx.databinding.z.F(num);
                    f2 = f10;
                    j6 = j9;
                } else {
                    TextStyleV2 textStyleV14 = textStyleV4;
                    str2 = str5;
                    str = str6;
                    textStyleV3 = textStyleV5;
                    textStyleV2 = textStyleV14;
                    textColor = textColor4;
                    f4 = f7;
                    f2 = f10;
                    f5 = f8;
                    f3 = f9;
                    j6 = j9;
                }
                if ((j6 & j7) != 0) {
                    kotlin.jvm.internal.m.k0(i2, this.C);
                    kotlin.jvm.internal.m.c0(i5, this.C);
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
                    ShapeableImageView shapeableImageView2 = this.w;
                    int i13 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    shapeableImageView2.getClass();
                    com.google.android.material.shape.m mVarE2 = shapeableImageView2.getShapeAppearanceModel().e();
                    mVarE2.i(f4);
                    mVarE2.k(f3);
                    mVarE2.g(f5);
                    mVarE2.e(f2);
                    shapeableImageView2.setShapeAppearanceModel(mVarE2.a());
                    kotlin.jvm.internal.m.d(this.x, i4);
                    in.swiggy.android.swiggylynx.utils.f.M(this.x, i3);
                    com.facebook.appevents.c.j0(this.x, i6);
                    androidx.compose.foundation.text.contextmenu.internal.z.M(this.x, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), null, null);
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str3);
                    com.bumptech.glide.d.y0(this.z, str2);
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
                    com.bumptech.glide.d.y0(this.A, str4);
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV3);
                }
                if ((j6 & j3) != 0) {
                    this.x.setStrokeColor(iF);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor2);
                }
                if ((j6 & j4) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.A, textColor);
                }
            }
            if ((j9 & j4) != 0) {
                if (bVar != null) {
                    observableField2 = bVar.f58644k;
                } else {
                    observableField2 = null;
                }
                textColor2 = textColor3;
                R(1, observableField2);
                if (observableField2 != null) {
                }
                if ((j9 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.t;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    TextStyleV2 textStyleV15 = textStyleV4;
                    str2 = str5;
                    str = str6;
                    textStyleV3 = textStyleV5;
                    textStyleV2 = textStyleV15;
                    textColor = textColor4;
                    f4 = f7;
                    f5 = f8;
                    f3 = f9;
                    iF = androidx.databinding.z.F(num);
                    f2 = f10;
                    j6 = j9;
                } else {
                    TextStyleV2 textStyleV16 = textStyleV4;
                    str2 = str5;
                    str = str6;
                    textStyleV3 = textStyleV5;
                    textStyleV2 = textStyleV16;
                    textColor = textColor4;
                    f4 = f7;
                    f2 = f10;
                    f5 = f8;
                    f3 = f9;
                    j6 = j9;
                }
                if ((j6 & j7) != 0) {
                    kotlin.jvm.internal.m.k0(i2, this.C);
                    kotlin.jvm.internal.m.c0(i5, this.C);
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
                    ShapeableImageView shapeableImageView3 = this.w;
                    int i14 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                    shapeableImageView3.getClass();
                    com.google.android.material.shape.m mVarE3 = shapeableImageView3.getShapeAppearanceModel().e();
                    mVarE3.i(f4);
                    mVarE3.k(f3);
                    mVarE3.g(f5);
                    mVarE3.e(f2);
                    shapeableImageView3.setShapeAppearanceModel(mVarE3.a());
                    kotlin.jvm.internal.m.d(this.x, i4);
                    in.swiggy.android.swiggylynx.utils.f.M(this.x, i3);
                    com.facebook.appevents.c.j0(this.x, i6);
                    androidx.compose.foundation.text.contextmenu.internal.z.M(this.x, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), null, null);
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str3);
                    com.bumptech.glide.d.y0(this.z, str2);
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
                    com.bumptech.glide.d.y0(this.A, str4);
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV3);
                }
                if ((j6 & j3) != 0) {
                    this.x.setStrokeColor(iF);
                }
                if ((j6 & j5) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor2);
                }
                if ((j6 & j4) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.A, textColor);
                }
            }
            textColor2 = textColor3;
            if ((j9 & j3) != 0) {
                if (bVar != null) {
                    observableField = bVar.t;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                TextStyleV2 textStyleV17 = textStyleV4;
                str2 = str5;
                str = str6;
                textStyleV3 = textStyleV5;
                textStyleV2 = textStyleV17;
                textColor = textColor4;
                f4 = f7;
                f5 = f8;
                f3 = f9;
                iF = androidx.databinding.z.F(num);
                f2 = f10;
                j6 = j9;
            } else {
                TextStyleV2 textStyleV18 = textStyleV4;
                str2 = str5;
                str = str6;
                textStyleV3 = textStyleV5;
                textStyleV2 = textStyleV18;
                textColor = textColor4;
                f4 = f7;
                f2 = f10;
                f5 = f8;
                f3 = f9;
                j6 = j9;
            }
            if ((j6 & j7) != 0) {
                kotlin.jvm.internal.m.k0(i2, this.C);
                kotlin.jvm.internal.m.c0(i5, this.C);
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
                ShapeableImageView shapeableImageView4 = this.w;
                int i15 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                shapeableImageView4.getClass();
                com.google.android.material.shape.m mVarE4 = shapeableImageView4.getShapeAppearanceModel().e();
                mVarE4.i(f4);
                mVarE4.k(f3);
                mVarE4.g(f5);
                mVarE4.e(f2);
                shapeableImageView4.setShapeAppearanceModel(mVarE4.a());
                kotlin.jvm.internal.m.d(this.x, i4);
                in.swiggy.android.swiggylynx.utils.f.M(this.x, i3);
                com.facebook.appevents.c.j0(this.x, i6);
                androidx.compose.foundation.text.contextmenu.internal.z.M(this.x, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), null, null);
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str3);
                com.bumptech.glide.d.y0(this.z, str2);
                in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
                com.bumptech.glide.d.y0(this.A, str4);
                in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV3);
            }
            if ((j6 & j3) != 0) {
                this.x.setStrokeColor(iF);
            }
            if ((j6 & j5) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor2);
            }
            if ((j6 & j4) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.n(this.A, textColor);
            }
        }
        j7 = 24;
        j3 = 28;
        j4 = 26;
        j5 = 25;
        f2 = 0.0f;
        f3 = 0.0f;
        f4 = 0.0f;
        f5 = 0.0f;
        f6 = 0.0f;
        j6 = j2;
        i2 = 0;
        str = null;
        str2 = null;
        i3 = 0;
        i4 = 0;
        str3 = null;
        textStyleV2 = null;
        textStyleV3 = null;
        i5 = 0;
        i6 = 0;
        str4 = null;
        textColor = null;
        textColor2 = null;
        iF = 0;
        if ((j6 & j7) != 0) {
            kotlin.jvm.internal.m.k0(i2, this.C);
            kotlin.jvm.internal.m.c0(i5, this.C);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
            ShapeableImageView shapeableImageView5 = this.w;
            int i16 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            shapeableImageView5.getClass();
            com.google.android.material.shape.m mVarE5 = shapeableImageView5.getShapeAppearanceModel().e();
            mVarE5.i(f4);
            mVarE5.k(f3);
            mVarE5.g(f5);
            mVarE5.e(f2);
            shapeableImageView5.setShapeAppearanceModel(mVarE5.a());
            kotlin.jvm.internal.m.d(this.x, i4);
            in.swiggy.android.swiggylynx.utils.f.M(this.x, i3);
            com.facebook.appevents.c.j0(this.x, i6);
            androidx.compose.foundation.text.contextmenu.internal.z.M(this.x, Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), Float.valueOf(f6), null, null);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str3);
            com.bumptech.glide.d.y0(this.z, str2);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
            com.bumptech.glide.d.y0(this.A, str4);
            in.swiggy.android.commonsui.bindingadapters.u.p(this.A, textStyleV3);
        }
        if ((j6 & j3) != 0) {
            this.x.setStrokeColor(iF);
        }
        if ((j6 & j5) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor2);
        }
        if ((j6 & j4) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.A, textColor);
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
            this.D = 16L;
        }
        C();
    }
}
