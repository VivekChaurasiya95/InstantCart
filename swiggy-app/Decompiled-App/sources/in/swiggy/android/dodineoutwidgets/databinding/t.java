package in.swiggy.android.dodineoutwidgets.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dodineoutwidgets.views.DineoutBookingSlotsView;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final ShapeableImageView A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final DLSLottieAnimationView D;
    public final DineoutMediaContainerView E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final DlsTextView H;
    public final LinearLayout I;
    public final DlsTextView J;
    public in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t K;
    public long L;
    public final AppCompatImageView w;
    public final DineoutBookingSlotsView x;
    public final MaterialCardView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.iv_rating_star, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, M);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[8];
        DineoutBookingSlotsView dineoutBookingSlotsView = (DineoutBookingSlotsView) objArrX[13];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[12];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[11];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[5];
        DineoutMediaContainerView dineoutMediaContainerView = (DineoutMediaContainerView) objArrX[2];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[6];
        LinearLayout linearLayout4 = (LinearLayout) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        LinearLayout linearLayout5 = (LinearLayout) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        this.w = appCompatImageView;
        this.x = dineoutBookingSlotsView;
        this.y = materialCardView;
        this.z = constraintLayout;
        this.A = shapeableImageView;
        this.B = linearLayout;
        this.C = linearLayout2;
        this.D = dLSLottieAnimationView;
        this.E = dineoutMediaContainerView;
        this.F = linearLayout3;
        this.G = linearLayout4;
        this.H = dlsTextView;
        this.I = linearLayout5;
        this.J = dlsTextView2;
        this.L = -1L;
        appCompatImageView.setTag(null);
        dineoutBookingSlotsView.setTag(null);
        materialCardView.setTag(null);
        constraintLayout.setTag(null);
        shapeableImageView.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        dineoutMediaContainerView.setTag(null);
        linearLayout3.setTag(null);
        linearLayout4.setTag(null);
        dlsTextView.setTag(null);
        linearLayout5.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t tVar) {
        this.K = tVar;
        synchronized (this) {
            this.L |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:196:0x044e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0461  */
    /* JADX WARN: Code duplicated, block: B:202:0x046f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0474  */
    /* JADX WARN: Code duplicated, block: B:214:0x048f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0497  */
    /* JADX WARN: Code duplicated, block: B:219:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:224:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:226:0x04f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:228:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:230:0x052a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x052c  */
    /* JADX WARN: Code duplicated, block: B:234:0x053e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0543  */
    /* JADX WARN: Code duplicated, block: B:237:0x0546  */
    /* JADX WARN: Code duplicated, block: B:243:0x0555  */
    /* JADX WARN: Code duplicated, block: B:247:0x0561  */
    /* JADX WARN: Code duplicated, block: B:249:0x0564  */
    /* JADX WARN: Code duplicated, block: B:250:0x0597  */
    /* JADX WARN: Code duplicated, block: B:253:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:263:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:266:0x0600  */
    /* JADX WARN: Code duplicated, block: B:267:0x0605  */
    /* JADX WARN: Code duplicated, block: B:270:0x060a  */
    /* JADX WARN: Code duplicated, block: B:271:0x060d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0612  */
    /* JADX WARN: Code duplicated, block: B:295:0x0667  */
    /* JADX WARN: Code duplicated, block: B:300:0x0677  */
    /* JADX WARN: Code duplicated, block: B:302:0x0686  */
    /* JADX WARN: Code duplicated, block: B:305:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:309:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:317:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:318:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:321:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:323:0x0701  */
    /* JADX WARN: Code duplicated, block: B:325:0x072e  */
    /* JADX WARN: Code duplicated, block: B:360:0x0735 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0730 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x05aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x05a4 A[SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float dimension;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar;
        CornerRadius cornerRadius;
        float f2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        in.swiggy.android.dls.imageloading.e eVar;
        in.swiggy.android.dodineoutwidgets.models.bookingslots.i iVar;
        String str;
        int i8;
        int i9;
        boolean z;
        int i10;
        String str2;
        ArrayList arrayList;
        TextColor textColor;
        String str3;
        List list;
        List list2;
        TextColor textColor2;
        float f3;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar2;
        Object failure;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        ArrayList arrayList2;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int i11;
        int i12;
        Integer num;
        in.swiggy.android.dls.imageloading.e eVar2;
        TextInfoV2 textInfoV2;
        LinearLayout linearLayout3;
        AppCompatImageView appCompatImageView;
        LinearLayout.LayoutParams layoutParams;
        String title;
        String color;
        int i13;
        LinearLayout.LayoutParams layoutParams2;
        String title2;
        LinearLayout linearLayout4;
        float f4;
        int iG0;
        Drawable background;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        LinearLayout linearLayout5;
        LinearLayout linearLayout6;
        ArrayList arrayList3;
        int i14;
        int i15;
        int i16;
        LinearLayout.LayoutParams layoutParams3;
        String title3;
        int i17;
        float f5;
        int i18;
        TextInfoV2 textInfoV3;
        String title4;
        Iterator it;
        int i19;
        int i20;
        List list3;
        in.swiggy.android.dodineoutwidgets.models.bookingslots.i iVar2;
        int i21;
        in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar3;
        CornerRadius cornerRadius2;
        boolean z2;
        in.swiggy.android.dls.imageloading.e eVar3;
        String str4;
        TextColor textColor3;
        int i22;
        boolean z3;
        TextColor textColor4;
        ArrayList arrayList4;
        boolean z4;
        String str5;
        int i23;
        String str6;
        boolean z5;
        boolean z6;
        Resources resources;
        int i24;
        synchronized (this) {
            j2 = this.L;
            j3 = 0;
            this.L = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t tVar = this.K;
        long j5 = 3;
        long j6 = j2 & 3;
        if (j6 != 0) {
            if (tVar != null) {
                i22 = tVar.v;
                z3 = tVar.B;
                iVar2 = tVar.P;
                i21 = tVar.t;
                dVar = tVar.f47007g;
                cVar3 = tVar.R;
                z2 = tVar.H;
                cornerRadius2 = tVar.u;
                textColor3 = tVar.C;
                str4 = tVar.y;
                eVar3 = tVar.f47008h;
                z = tVar.x;
                i10 = tVar.w;
                textColor4 = tVar.E;
                arrayList4 = tVar.S;
                z4 = tVar.D;
                str5 = tVar.A;
                i23 = tVar.s;
                str6 = tVar.J;
                z5 = tVar.K;
                z6 = tVar.T;
                list2 = tVar.F;
                list3 = tVar.f47010j;
            } else {
                list3 = null;
                iVar2 = null;
                i21 = 0;
                dVar = null;
                cVar3 = null;
                cornerRadius2 = null;
                z2 = false;
                eVar3 = null;
                str4 = null;
                textColor3 = null;
                i22 = 0;
                z3 = false;
                z = false;
                i10 = 0;
                textColor4 = null;
                arrayList4 = null;
                z4 = false;
                str5 = null;
                i23 = 0;
                str6 = null;
                z5 = false;
                z6 = false;
                list2 = null;
            }
            if (j6 != 0) {
                j2 |= z3 ? 128L : 64L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z2 ? 32768L : 16384L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z4 ? 32L : 16L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z5 ? 10240L : 5120L;
            }
            if ((j2 & j5) != j3) {
                j2 |= z6 ? 8L : 4L;
            }
            i8 = z3 ? 0 : 8;
            boolean z7 = dVar != null;
            int i25 = z2 ? 0 : 8;
            int i26 = z4 ? 0 : 8;
            List list4 = list3;
            AppCompatImageView appCompatImageView2 = this.w;
            if (z5) {
                resources = appCompatImageView2.getResources();
                i24 = in.swiggy.dls.do_component_kit.d.dls_ck_dimen_1dp;
            } else {
                resources = appCompatImageView2.getResources();
                i24 = in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp;
            }
            dimension = resources.getDimension(i24);
            float dimension2 = this.D.getResources().getDimension(z5 ? in.swiggy.dls.do_component_kit.d.dls_ck_dimen_1dp : in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp);
            int i27 = z6 ? 0 : 8;
            long j7 = (j2 & j5) != j3 ? j2 | (z7 ? 512L : 256L) : j2;
            int i28 = i21;
            i2 = i27;
            cornerRadius = cornerRadius2;
            i5 = z7 ? 0 : 8;
            i3 = i28;
            textColor2 = textColor4;
            in.swiggy.android.dodineoutwidgets.models.bookingslots.i iVar3 = iVar2;
            f2 = dimension2;
            cVar = cVar3;
            i4 = i26;
            i9 = i22;
            str = str6;
            str3 = str5;
            arrayList = arrayList4;
            j4 = j7;
            list = list4;
            str2 = str4;
            eVar = eVar3;
            i7 = i25;
            i6 = i23;
            textColor = textColor3;
            iVar = iVar3;
        } else {
            j3 = 0;
            j5 = 3;
            j4 = j2;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            cVar = null;
            cornerRadius = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            eVar = null;
            iVar = null;
            str = null;
            i8 = 0;
            i9 = 0;
            z = false;
            i10 = 0;
            str2 = null;
            arrayList = null;
            textColor = null;
            str3 = null;
            list = null;
            list2 = null;
            textColor2 = null;
        }
        String str7 = str;
        if ((j4 & j5) != j3) {
            int i29 = i8;
            if (androidx.databinding.z.p >= 11) {
                this.w.setTranslationY(dimension);
                this.D.setTranslationY(f2);
            }
            kotlin.jvm.internal.m.d(this.w, i4);
            this.x.setBookingSlots(iVar);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.h(this.y, cornerRadius);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.i(this.y, i6, i3);
            ConstraintLayout constraintLayout = this.z;
            constraintLayout.getClass();
            constraintLayout.setOnClickListener(new com.google.android.exoplayer2.ui.b0(tVar, 28));
            ShapeableImageView shapeableImageView = this.A;
            shapeableImageView.getClass();
            if (z) {
                shapeableImageView.setVisibility(0);
                if (eVar != null) {
                    float f6 = shapeableImageView.getResources().getDisplayMetrics().density;
                    int i30 = (int) (44.0f * f6);
                    int i31 = i9 > 0 ? i9 : i30;
                    if (i10 > 0) {
                        i30 = i10;
                    }
                    ViewGroup.LayoutParams layoutParams4 = shapeableImageView.getLayoutParams();
                    if (layoutParams4 != null && (layoutParams4.width != i31 || layoutParams4.height != i30)) {
                        layoutParams4.width = i31;
                        layoutParams4.height = i30;
                        shapeableImageView.setLayoutParams(layoutParams4);
                    }
                    eVar.f45174c.a(eVar.b.b(i30, i31, eVar.f45173a), shapeableImageView, new in.swiggy.android.commonapp.navigator.e(9));
                    com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
                    com.google.android.material.shape.l lVar2 = new com.google.android.material.shape.l();
                    com.google.android.material.shape.l lVar3 = new com.google.android.material.shape.l();
                    com.google.android.material.shape.l lVar4 = new com.google.android.material.shape.l();
                    com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
                    f3 = 2.0f;
                    com.google.android.material.shape.e eVar5 = new com.google.android.material.shape.e(0);
                    com.google.android.material.shape.e eVar6 = new com.google.android.material.shape.e(0);
                    com.google.android.material.shape.e eVar7 = new com.google.android.material.shape.e(0);
                    cVar2 = cVar;
                    com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(0.5f);
                    com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
                    oVar.f22339a = lVar;
                    oVar.b = lVar2;
                    oVar.f22340c = lVar3;
                    oVar.f22341d = lVar4;
                    oVar.f22342e = kVar;
                    oVar.f22343f = kVar;
                    oVar.f22344g = kVar;
                    oVar.f22345h = kVar;
                    oVar.f22346i = eVar4;
                    oVar.f22347j = eVar5;
                    oVar.f22348k = eVar6;
                    oVar.f22349l = eVar7;
                    shapeableImageView.setShapeAppearanceModel(oVar);
                    if (str7 == null || StringsKt.T(str7)) {
                        shapeableImageView.setStrokeWidth(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        shapeableImageView.setStrokeColor(null);
                        shapeableImageView.setPadding(0, 0, 0, 0);
                    } else {
                        float f7 = f6 * 2.0f;
                        shapeableImageView.setStrokeWidth(f7);
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = Integer.valueOf(Color.parseColor(str7));
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = 0;
                        }
                        shapeableImageView.setStrokeColor(ColorStateList.valueOf(((Number) failure).intValue()));
                        int i32 = (int) (f7 / 2.0f);
                        shapeableImageView.setPadding(i32, i32, i32, i32);
                    }
                }
                kotlin.jvm.internal.m.d(this.B, i2);
                linearLayout = this.B;
                linearLayout.getClass();
                linearLayout.removeAllViews();
                if (arrayList != null || arrayList.isEmpty()) {
                    linearLayout.setVisibility(8);
                } else {
                    linearLayout.setVisibility(0);
                    Context context = linearLayout.getContext();
                    int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
                    Iterator it2 = arrayList.iterator();
                    int i33 = 0;
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i34 = i33 + 1;
                        if (i33 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        in.swiggy.android.dodineoutwidgets.models.bigtile.c cVar4 = (in.swiggy.android.dodineoutwidgets.models.bigtile.c) next;
                        DoTextInfoV2 doTextInfoV2 = cVar4.f46623e;
                        Integer num2 = cVar4.b;
                        in.swiggy.android.dls.imageloading.e eVar8 = cVar4.f46620a;
                        if (!doTextInfoV2.f79603d) {
                            doTextInfoV2 = null;
                        }
                        if (doTextInfoV2 == null && eVar8 == null && num2 == null) {
                            it = it2;
                        } else {
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(0);
                            linearLayout7.setGravity(48);
                            if (eVar8 != null) {
                                boolean z8 = doTextInfoV2 != null;
                                AppCompatImageView appCompatImageView3 = new AppCompatImageView(linearLayout7.getContext());
                                appCompatImageView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                appCompatImageView3.setImportantForAccessibility(2);
                                Context context2 = linearLayout7.getContext();
                                context2.getClass();
                                it = it2;
                                i19 = i33;
                                int i35 = cVar4.f46621c;
                                Integer numValueOf = Integer.valueOf(i35);
                                if (i35 <= 0) {
                                    numValueOf = null;
                                }
                                int iD = numValueOf != null ? (int) androidx.compose.ui.contentcapture.b.d(context2, numValueOf.intValue()) : -2;
                                int i36 = cVar4.f46622d;
                                Integer numValueOf2 = Integer.valueOf(i36);
                                if (i36 <= 0) {
                                    numValueOf2 = null;
                                }
                                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iD, numValueOf2 != null ? (int) androidx.compose.ui.contentcapture.b.d(context2, numValueOf2.intValue()) : -2);
                                if (z8) {
                                    layoutParams5.setMarginEnd(dimensionPixelSize4);
                                }
                                linearLayout7.addView(appCompatImageView3, layoutParams5);
                                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView3, eVar8, -1, -1, 8);
                            } else {
                                it = it2;
                                i19 = i33;
                                if (num2 != null) {
                                    boolean z9 = doTextInfoV2 != null;
                                    int iIntValue = num2.intValue();
                                    AppCompatImageView appCompatImageView4 = new AppCompatImageView(linearLayout7.getContext());
                                    appCompatImageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    appCompatImageView4.setImportantForAccessibility(2);
                                    appCompatImageView4.setImageTintList(null);
                                    appCompatImageView4.setImageResource(iIntValue);
                                    Context context3 = linearLayout7.getContext();
                                    context3.getClass();
                                    int i37 = cVar4.f46621c;
                                    Integer numValueOf3 = Integer.valueOf(i37);
                                    if (i37 <= 0) {
                                        numValueOf3 = null;
                                    }
                                    int iD2 = numValueOf3 != null ? (int) androidx.compose.ui.contentcapture.b.d(context3, numValueOf3.intValue()) : -2;
                                    int i38 = cVar4.f46622d;
                                    Integer numValueOf4 = Integer.valueOf(i38);
                                    if (i38 <= 0) {
                                        numValueOf4 = null;
                                    }
                                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(iD2, numValueOf4 != null ? (int) androidx.compose.ui.contentcapture.b.d(context3, numValueOf4.intValue()) : -2);
                                    if (z9) {
                                        layoutParams6.setMarginEnd(dimensionPixelSize4);
                                    }
                                    linearLayout7.addView(appCompatImageView4, layoutParams6);
                                }
                            }
                            if (doTextInfoV2 != null) {
                                DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
                                dlsTextView.setIncludeFontPadding(false);
                                androidx.compose.ui.contentcapture.b.j(dlsTextView, doTextInfoV2);
                                i20 = -2;
                                linearLayout7.addView(dlsTextView, new LinearLayout.LayoutParams(0, -2, 1.0f));
                            } else {
                                i20 = -2;
                            }
                            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, i20);
                            if (i19 > 0) {
                                layoutParams7.topMargin = dimensionPixelSize4;
                            }
                            linearLayout.addView(linearLayout7, layoutParams7);
                        }
                        i33 = i34;
                        it2 = it;
                    }
                }
                kotlin.jvm.internal.m.d(this.C, i7);
                linearLayout2 = this.C;
                linearLayout2.getClass();
                linearLayout2.removeAllViews();
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                arrayList2 = new ArrayList();
                for (Object obj : list) {
                    in.swiggy.android.dodineoutwidgets.models.a aVar = (in.swiggy.android.dodineoutwidgets.models.a) obj;
                    aVar.getClass();
                    textInfoV3 = aVar.f46611a;
                    if (textInfoV3 != null) {
                        title4 = textInfoV3.getTitle();
                    } else {
                        title4 = null;
                    }
                    if ((title4 == null && !StringsKt.T(title4)) || aVar.b != null || aVar.f46612c != null) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    linearLayout2.setVisibility(8);
                } else {
                    linearLayout2.setVisibility(0);
                    Resources resources2 = linearLayout2.getResources();
                    dimensionPixelSize = resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
                    dimensionPixelSize2 = resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp);
                    dimensionPixelSize3 = resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
                    i11 = 0;
                    for (Object obj2 : arrayList2) {
                        i12 = i11 + 1;
                        if (i11 >= 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        in.swiggy.android.dodineoutwidgets.models.a aVar2 = (in.swiggy.android.dodineoutwidgets.models.a) obj2;
                        aVar2.getClass();
                        num = aVar2.f46612c;
                        eVar2 = aVar2.b;
                        textInfoV2 = aVar2.f46611a;
                        linearLayout3 = new LinearLayout(linearLayout2.getContext());
                        linearLayout3.setOrientation(0);
                        linearLayout3.setGravity(16);
                        if (eVar2 == null || num != null) {
                            appCompatImageView = new AppCompatImageView(linearLayout2.getContext());
                            appCompatImageView.setImportantForAccessibility(2);
                            if (eVar2 != null) {
                                if (textInfoV2 != null) {
                                    color = textInfoV2.getColor();
                                } else {
                                    color = null;
                                }
                                TextColor textColorC = in.swiggy.android.dlsutils.e.c(color, "color_positive");
                                Resources.Theme theme = appCompatImageView.getContext().getTheme();
                                theme.getClass();
                                appCompatImageView.setImageTintList(ColorStateList.valueOf(appCompatImageView.getContext().getColor(kotlin.jvm.internal.m.O(theme, textColorC.getColorAttr()))));
                                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar2, dimensionPixelSize, dimensionPixelSize, 8);
                            } else if (num != null) {
                                int iIntValue2 = num.intValue();
                                appCompatImageView.setImageTintList(null);
                                appCompatImageView.setImageResource(iIntValue2);
                            }
                            layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                            if (textInfoV2 != null) {
                                title = textInfoV2.getTitle();
                            } else {
                                title = null;
                            }
                            if (title != null && !StringsKt.T(title)) {
                                layoutParams.setMarginEnd(dimensionPixelSize2);
                            }
                            linearLayout3.addView(appCompatImageView, layoutParams);
                        }
                        if (textInfoV2 == null) {
                            i13 = -2;
                        } else {
                            title2 = textInfoV2.getTitle();
                            if (title2 != null || StringsKt.T(title2)) {
                                textInfoV2 = null;
                            }
                            if (textInfoV2 != null) {
                                Context context4 = linearLayout2.getContext();
                                context4.getClass();
                                DlsTextView dlsTextView2 = new DlsTextView(context4, null, 2, null);
                                androidx.compose.ui.contentcapture.b.j(dlsTextView2, g0.c(textInfoV2));
                                dlsTextView2.setIncludeFontPadding(false);
                                dlsTextView2.setGravity(16);
                                dlsTextView2.setMaxLines(1);
                                dlsTextView2.setEllipsize(TextUtils.TruncateAt.END);
                                i13 = -2;
                                linearLayout3.addView(dlsTextView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                            } else {
                                i13 = -2;
                            }
                        }
                        layoutParams2 = new LinearLayout.LayoutParams(-1, i13);
                        if (i11 > 0) {
                            layoutParams2.topMargin = dimensionPixelSize3;
                        }
                        linearLayout2.addView(linearLayout3, layoutParams2);
                        i11 = i12;
                    }
                }
                kotlin.jvm.internal.m.d(this.D, i5);
                in.swiggy.android.dodineoutwidgets.bindingadapters.c.g(this.D, tVar);
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.n(this.E, cVar2, null, null);
                kotlin.jvm.internal.m.d(this.F, i29);
                linearLayout4 = this.F;
                linearLayout4.getClass();
                f4 = linearLayout4.getResources().getDisplayMetrics().density;
                if (str7 != null || StringsKt.T(str7)) {
                    Context context5 = linearLayout4.getContext();
                    context5.getClass();
                    iG0 = in.swiggy.android.feature.logout.a.g0(context5, in.swiggy.android.dls.f.colorBackgroundPrimary);
                } else {
                    Context context6 = linearLayout4.getContext();
                    context6.getClass();
                    iG0 = org.slf4j.helpers.g.d0(context6, str7);
                }
                background = linearLayout4.getBackground();
                if (background != null) {
                    drawableMutate = background.mutate();
                } else {
                    drawableMutate = null;
                }
                if (drawableMutate instanceof GradientDrawable) {
                    gradientDrawable = (GradientDrawable) drawableMutate;
                } else {
                    gradientDrawable = null;
                }
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke((int) (f4 * f3), iG0);
                    gradientDrawable.setCornerRadius(f4 * 4.0f);
                }
                LinearLayout linearLayout8 = this.G;
                linearLayout8.getClass();
                linearLayout8.setOnClickListener(new com.google.android.exoplayer2.ui.b0(tVar, 28));
                linearLayout5 = this.G;
                linearLayout5.getClass();
                if (tVar == null && tVar.K) {
                    ViewGroup.LayoutParams layoutParams8 = linearLayout5.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams9 = layoutParams8 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams8 : null;
                    if (layoutParams9 != null) {
                        float f8 = linearLayout5.getResources().getDisplayMetrics().density;
                        if (tVar.D) {
                            f5 = 52.0f;
                        } else {
                            if (tVar.f47007g != null) {
                                f5 = 26.0f;
                            } else {
                                i17 = (int) (f3 * f8);
                            }
                            i18 = (int) ((tVar.f47008h != null ? 48.0f : 4.0f) * f8);
                            if (layoutParams9.getMarginStart() == i18 || layoutParams9.getMarginEnd() != i17) {
                                layoutParams9.setMarginStart(i18);
                                layoutParams9.setMarginEnd(i17);
                                linearLayout5.setLayoutParams(layoutParams9);
                            }
                            org.slf4j.helpers.g.l(linearLayout5, tVar.f47009i);
                        }
                        i17 = (int) (f5 * f8);
                        i18 = (int) ((tVar.f47008h != null ? 48.0f : 4.0f) * f8);
                        if (layoutParams9.getMarginStart() == i18) {
                            layoutParams9.setMarginStart(i18);
                            layoutParams9.setMarginEnd(i17);
                            linearLayout5.setLayoutParams(layoutParams9);
                        } else {
                            layoutParams9.setMarginStart(i18);
                            layoutParams9.setMarginEnd(i17);
                            linearLayout5.setLayoutParams(layoutParams9);
                        }
                        org.slf4j.helpers.g.l(linearLayout5, tVar.f47009i);
                    }
                } else {
                    linearLayout5.removeAllViews();
                    linearLayout5.setVisibility(8);
                }
                com.bumptech.glide.d.y0(this.H, str3);
                com.facebook.appevents.c.e0(this.H, textColor);
                linearLayout6 = this.I;
                linearLayout6.getClass();
                linearLayout6.removeAllViews();
                if (list2 == null) {
                    list2 = EmptyList.f87280a;
                }
                arrayList3 = new ArrayList();
                for (Object obj3 : list2) {
                    title3 = ((TextInfoV2) obj3).getTitle();
                    if (title3 == null && !StringsKt.T(title3)) {
                        arrayList3.add(obj3);
                    }
                }
                if (arrayList3.isEmpty()) {
                    linearLayout6.setVisibility(8);
                } else {
                    linearLayout6.setVisibility(0);
                    i14 = (int) (f3 * linearLayout6.getResources().getDisplayMetrics().density);
                    i15 = 0;
                    for (Object obj4 : arrayList3) {
                        i16 = i15 + 1;
                        if (i15 >= 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        Context context7 = linearLayout6.getContext();
                        context7.getClass();
                        DlsTextView dlsTextView3 = new DlsTextView(context7, null, 2, null);
                        dlsTextView3.setIncludeFontPadding(false);
                        androidx.compose.ui.contentcapture.b.j(dlsTextView3, g0.c((TextInfoV2) obj4));
                        dlsTextView3.setSingleLine(true);
                        dlsTextView3.setEllipsize(TextUtils.TruncateAt.END);
                        layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                        if (i15 > 0) {
                            layoutParams3.topMargin = i14;
                        }
                        linearLayout6.addView(dlsTextView3, layoutParams3);
                        i15 = i16;
                    }
                }
                com.bumptech.glide.d.y0(this.J, str2);
                com.facebook.appevents.c.e0(this.J, textColor2);
            } else {
                shapeableImageView.setVisibility(8);
                shapeableImageView.setImageDrawable(null);
                shapeableImageView.setForeground(null);
            }
            cVar2 = cVar;
            f3 = 2.0f;
            kotlin.jvm.internal.m.d(this.B, i2);
            linearLayout = this.B;
            linearLayout.getClass();
            linearLayout.removeAllViews();
            if (arrayList != null) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(8);
            }
            kotlin.jvm.internal.m.d(this.C, i7);
            linearLayout2 = this.C;
            linearLayout2.getClass();
            linearLayout2.removeAllViews();
            if (list == null) {
                list = EmptyList.f87280a;
            }
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                in.swiggy.android.dodineoutwidgets.models.a aVar3 = (in.swiggy.android.dodineoutwidgets.models.a) obj;
                aVar3.getClass();
                textInfoV3 = aVar3.f46611a;
                if (textInfoV3 != null) {
                    title4 = textInfoV3.getTitle();
                } else {
                    title4 = null;
                }
                if (title4 == null) {
                }
            }
            if (arrayList2.isEmpty()) {
                linearLayout2.setVisibility(8);
            } else {
                linearLayout2.setVisibility(0);
                Resources resources3 = linearLayout2.getResources();
                dimensionPixelSize = resources3.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
                dimensionPixelSize2 = resources3.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp);
                dimensionPixelSize3 = resources3.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp);
                i11 = 0;
                while (r2.hasNext()) {
                    i12 = i11 + 1;
                    if (i11 >= 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodineoutwidgets.models.a aVar4 = (in.swiggy.android.dodineoutwidgets.models.a) obj2;
                    aVar4.getClass();
                    num = aVar4.f46612c;
                    eVar2 = aVar4.b;
                    textInfoV2 = aVar4.f46611a;
                    linearLayout3 = new LinearLayout(linearLayout2.getContext());
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(16);
                    if (eVar2 == null) {
                        appCompatImageView = new AppCompatImageView(linearLayout2.getContext());
                        appCompatImageView.setImportantForAccessibility(2);
                        if (eVar2 != null) {
                            if (textInfoV2 != null) {
                                color = textInfoV2.getColor();
                            } else {
                                color = null;
                            }
                            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(color, "color_positive");
                            Resources.Theme theme2 = appCompatImageView.getContext().getTheme();
                            theme2.getClass();
                            appCompatImageView.setImageTintList(ColorStateList.valueOf(appCompatImageView.getContext().getColor(kotlin.jvm.internal.m.O(theme2, textColorC2.getColorAttr()))));
                            in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar2, dimensionPixelSize, dimensionPixelSize, 8);
                        } else if (num != null) {
                            int iIntValue3 = num.intValue();
                            appCompatImageView.setImageTintList(null);
                            appCompatImageView.setImageResource(iIntValue3);
                        }
                        layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                        if (textInfoV2 != null) {
                            title = textInfoV2.getTitle();
                        } else {
                            title = null;
                        }
                        if (title != null) {
                            layoutParams.setMarginEnd(dimensionPixelSize2);
                        }
                        linearLayout3.addView(appCompatImageView, layoutParams);
                    } else {
                        appCompatImageView = new AppCompatImageView(linearLayout2.getContext());
                        appCompatImageView.setImportantForAccessibility(2);
                        if (eVar2 != null) {
                            if (textInfoV2 != null) {
                                color = textInfoV2.getColor();
                            } else {
                                color = null;
                            }
                            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(color, "color_positive");
                            Resources.Theme theme3 = appCompatImageView.getContext().getTheme();
                            theme3.getClass();
                            appCompatImageView.setImageTintList(ColorStateList.valueOf(appCompatImageView.getContext().getColor(kotlin.jvm.internal.m.O(theme3, textColorC3.getColorAttr()))));
                            in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar2, dimensionPixelSize, dimensionPixelSize, 8);
                        } else if (num != null) {
                            int iIntValue4 = num.intValue();
                            appCompatImageView.setImageTintList(null);
                            appCompatImageView.setImageResource(iIntValue4);
                        }
                        layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                        if (textInfoV2 != null) {
                            title = textInfoV2.getTitle();
                        } else {
                            title = null;
                        }
                        if (title != null) {
                            layoutParams.setMarginEnd(dimensionPixelSize2);
                        }
                        linearLayout3.addView(appCompatImageView, layoutParams);
                    }
                    if (textInfoV2 == null) {
                        i13 = -2;
                    } else {
                        title2 = textInfoV2.getTitle();
                        if (title2 != null) {
                            textInfoV2 = null;
                        } else {
                            textInfoV2 = null;
                        }
                        if (textInfoV2 != null) {
                            Context context8 = linearLayout2.getContext();
                            context8.getClass();
                            DlsTextView dlsTextView4 = new DlsTextView(context8, null, 2, null);
                            androidx.compose.ui.contentcapture.b.j(dlsTextView4, g0.c(textInfoV2));
                            dlsTextView4.setIncludeFontPadding(false);
                            dlsTextView4.setGravity(16);
                            dlsTextView4.setMaxLines(1);
                            dlsTextView4.setEllipsize(TextUtils.TruncateAt.END);
                            i13 = -2;
                            linearLayout3.addView(dlsTextView4, new LinearLayout.LayoutParams(0, -2, 1.0f));
                        } else {
                            i13 = -2;
                        }
                    }
                    layoutParams2 = new LinearLayout.LayoutParams(-1, i13);
                    if (i11 > 0) {
                        layoutParams2.topMargin = dimensionPixelSize3;
                    }
                    linearLayout2.addView(linearLayout3, layoutParams2);
                    i11 = i12;
                }
            }
            kotlin.jvm.internal.m.d(this.D, i5);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.g(this.D, tVar);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.n(this.E, cVar2, null, null);
            kotlin.jvm.internal.m.d(this.F, i29);
            linearLayout4 = this.F;
            linearLayout4.getClass();
            f4 = linearLayout4.getResources().getDisplayMetrics().density;
            if (str7 != null) {
                Context context9 = linearLayout4.getContext();
                context9.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context9, in.swiggy.android.dls.f.colorBackgroundPrimary);
            } else {
                Context context10 = linearLayout4.getContext();
                context10.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context10, in.swiggy.android.dls.f.colorBackgroundPrimary);
            }
            background = linearLayout4.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if (drawableMutate instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) drawableMutate;
            } else {
                gradientDrawable = null;
            }
            if (gradientDrawable != null) {
                gradientDrawable.setStroke((int) (f4 * f3), iG0);
                gradientDrawable.setCornerRadius(f4 * 4.0f);
            }
            LinearLayout linearLayout9 = this.G;
            linearLayout9.getClass();
            linearLayout9.setOnClickListener(new com.google.android.exoplayer2.ui.b0(tVar, 28));
            linearLayout5 = this.G;
            linearLayout5.getClass();
            if (tVar == null) {
                linearLayout5.removeAllViews();
                linearLayout5.setVisibility(8);
            } else {
                linearLayout5.removeAllViews();
                linearLayout5.setVisibility(8);
            }
            com.bumptech.glide.d.y0(this.H, str3);
            com.facebook.appevents.c.e0(this.H, textColor);
            linearLayout6 = this.I;
            linearLayout6.getClass();
            linearLayout6.removeAllViews();
            if (list2 == null) {
                list2 = EmptyList.f87280a;
            }
            arrayList3 = new ArrayList();
            while (r3.hasNext()) {
                title3 = ((TextInfoV2) obj3).getTitle();
                if (title3 == null) {
                }
            }
            if (arrayList3.isEmpty()) {
                linearLayout6.setVisibility(8);
            } else {
                linearLayout6.setVisibility(0);
                i14 = (int) (f3 * linearLayout6.getResources().getDisplayMetrics().density);
                i15 = 0;
                while (r2.hasNext()) {
                    i16 = i15 + 1;
                    if (i15 >= 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    Context context11 = linearLayout6.getContext();
                    context11.getClass();
                    DlsTextView dlsTextView5 = new DlsTextView(context11, null, 2, null);
                    dlsTextView5.setIncludeFontPadding(false);
                    androidx.compose.ui.contentcapture.b.j(dlsTextView5, g0.c((TextInfoV2) obj4));
                    dlsTextView5.setSingleLine(true);
                    dlsTextView5.setEllipsize(TextUtils.TruncateAt.END);
                    layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    if (i15 > 0) {
                        layoutParams3.topMargin = i14;
                    }
                    linearLayout6.addView(dlsTextView5, layoutParams3);
                    i15 = i16;
                }
            }
            com.bumptech.glide.d.y0(this.J, str2);
            com.facebook.appevents.c.e0(this.J, textColor2);
        }
        if ((j4 & 2) != j3) {
            this.x.setMaxVisibleSlots(2);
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
            this.L = 2L;
        }
        C();
    }
}
