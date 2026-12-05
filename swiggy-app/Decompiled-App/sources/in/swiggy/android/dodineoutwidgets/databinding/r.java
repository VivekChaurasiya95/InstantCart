package in.swiggy.android.dodineoutwidgets.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.DineoutMediaContainerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends q implements in.swiggy.android.dodineoutwidgets.generated.callback.a {
    public static final SparseIntArray M;
    public final w0 K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.luxe_tile_content, 12);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.content_container, 13);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.iv_rating_star, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 15, null, M);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[0];
        View view2 = (View) objArrX[8];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[9];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[7];
        super(gVar, view, materialCardView, materialCardView2, view2, shapeableImageView, linearLayout, linearLayout2, (DineoutMediaContainerView) objArrX[2], (LinearLayout) objArrX[10], (LinearLayout) objArrX[3], (DlsTextView) objArrX[11], (LinearLayout) objArrX[6], (DlsTextView) objArrX[5]);
        this.L = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        K(view);
        this.K = new w0(this, 10);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o) obj);
        return true;
    }

    @Override // in.swiggy.android.dodineoutwidgets.databinding.q
    public final void Z(in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o oVar) {
        this.I = oVar;
        synchronized (this) {
            this.L |= 2;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.dodineoutwidgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o oVar = this.I;
        if (oVar == null) {
            return null;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.n nVar = oVar.f46964a;
        nVar.f46957g.invoke();
        nVar.f46955e.invoke(nVar.f46952a);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:156:0x0405  */
    /* JADX WARN: Code duplicated, block: B:207:0x0506  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r44v0, types: [androidx.databinding.z, in.swiggy.android.dodineoutwidgets.databinding.q, in.swiggy.android.dodineoutwidgets.databinding.r] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        ?? r2;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        boolean z3;
        CornerRadius cornerRadius;
        ArrayList arrayList;
        in.swiggy.android.dls.imageloading.e eVar;
        DoTextInfoV2 doTextInfoV2;
        String str;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar;
        TextColor textColor;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List list;
        String str2;
        in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar2;
        Integer num;
        boolean z4;
        int i8;
        DoTextInfoV2 doTextInfoV3;
        String str3;
        TextColor textColor2;
        int iIntValue;
        DoTextInfoV2 doTextInfoV4;
        int iG0;
        int iG1;
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.n nVar;
        ObservableBoolean observableBoolean;
        ?? r13;
        String str4;
        CornerRadius cornerRadius2;
        TextColor textColor3;
        int i9;
        int i10;
        boolean z5;
        List list2;
        boolean z6;
        boolean z7;
        synchronized (this) {
            j2 = this.L;
            j3 = 0;
            this.L = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o oVar = this.I;
        long j4 = 7;
        long j5 = 6;
        if ((j2 & 7) != 0) {
            long j6 = j2 & 6;
            if (j6 != 0) {
                if (oVar != null) {
                    z7 = oVar.f46973k;
                    jVar = oVar.f46970h;
                    arrayList = oVar.f46975m;
                    z6 = oVar.f46974l;
                    arrayList2 = oVar.b;
                    doTextInfoV2 = oVar.f46971i;
                    arrayList3 = oVar.f46972j;
                } else {
                    z6 = false;
                    z7 = false;
                    arrayList = null;
                    arrayList2 = null;
                    doTextInfoV2 = null;
                    arrayList3 = null;
                    jVar = null;
                }
                if (j6 != 0) {
                    j2 |= z7 ? 256L : 128L;
                }
                if ((j2 & j5) != j3) {
                    j2 |= z6 ? 16L : 8L;
                }
                i3 = z7 ? 0 : 8;
                i2 = z6 ? 0 : 8;
            } else {
                j3 = 0;
                j4 = 7;
                j5 = 6;
                i2 = 0;
                i3 = 0;
                arrayList = null;
                arrayList2 = null;
                doTextInfoV2 = null;
                arrayList3 = null;
                jVar = null;
            }
            if (oVar != null) {
                nVar = oVar.f46964a;
                observableBoolean = oVar.f46965c;
            } else {
                nVar = null;
                observableBoolean = null;
            }
            R(0, observableBoolean);
            long j7 = j2 & j5;
            if (j7 != j3) {
                if (nVar != null) {
                    list2 = nVar.t;
                    z = false;
                    z3 = nVar.o;
                    z5 = nVar.r;
                    String str5 = nVar.q;
                    i10 = nVar.f46960j;
                    str4 = str5;
                    i7 = nVar.f46963m;
                    eVar = nVar.f46954d;
                    cornerRadius2 = nVar.f46962l;
                    i5 = nVar.f46961k;
                    textColor3 = nVar.s;
                    str2 = nVar.p;
                    i9 = nVar.n;
                } else {
                    z = false;
                    i9 = 0;
                    i10 = 0;
                    z3 = false;
                    z5 = false;
                    i7 = 0;
                    i5 = 0;
                    list2 = null;
                    str4 = null;
                    eVar = null;
                    cornerRadius2 = null;
                    textColor3 = null;
                    str2 = null;
                }
                if (j7 != j3) {
                    j2 |= z5 ? 64L : 32L;
                }
                i6 = i9;
                List list3 = list2;
                i4 = i10;
                j2 = j2;
                list = list3;
                r13 = z5 ? z : 8;
            } else {
                z = false;
                i4 = 0;
                z3 = false;
                r13 = 0;
                i6 = 0;
                i7 = 0;
                i5 = 0;
                list = null;
                str4 = null;
                eVar = null;
                cornerRadius2 = null;
                textColor3 = null;
                str2 = null;
            }
            cVar = nVar != null ? nVar.y : null;
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
                cornerRadius = cornerRadius2;
                str = str4;
            } else {
                cornerRadius = cornerRadius2;
                str = str4;
                z2 = z;
            }
            textColor = textColor3;
            r2 = r13;
        } else {
            j3 = 0;
            j4 = 7;
            j5 = 6;
            z = false;
            j2 = j2;
            r2 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z2 = false;
            i6 = 0;
            i7 = 0;
            z3 = false;
            cornerRadius = null;
            arrayList = null;
            eVar = null;
            doTextInfoV2 = null;
            str = null;
            cVar = null;
            textColor = null;
            jVar = null;
            arrayList2 = null;
            arrayList3 = null;
            list = null;
            str2 = null;
        }
        if ((j2 & j5) != j3) {
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.h(this.w, cornerRadius);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.i(this.w, i4, i5);
            in.swiggy.android.dodineoutwidgets.bindingadapters.c.d(this.x, oVar);
            MaterialCardView materialCardView = this.x;
            materialCardView.getClass();
            if (jVar != null) {
                ArrayList arrayList4 = (ArrayList) jVar.b;
                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79016e) {
                    z4 = true;
                } else {
                    Context context = materialCardView.getContext();
                    context.getClass();
                    List list4 = (List) jVar.f4174c;
                    if (list4 == null) {
                        z4 = true;
                    } else {
                        z4 = true;
                        jVar.f4174c = null;
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79016e = true;
                        try {
                            kotlin.k kVar = Result.b;
                            jVar.f4173a = jVar.y(context, list4);
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            new Result.Failure(th);
                        }
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79016e = z;
                    }
                    if (arrayList4 != null && arrayList4.isEmpty()) {
                        f0.A(arrayList4, new in.swiggy.android.dls.compose.addbutton.u(25));
                        arrayList4.add(new WeakReference(materialCardView));
                        break;
                    }
                    Iterator it = arrayList4.iterator();
                    do {
                        if (!it.hasNext()) {
                            f0.A(arrayList4, new in.swiggy.android.dls.compose.addbutton.u(25));
                            arrayList4.add(new WeakReference(materialCardView));
                            break;
                        }
                    } while (((WeakReference) it.next()).get() != materialCardView);
                    int minimumHeight = materialCardView.getMinimumHeight();
                    int i11 = jVar.f4173a;
                    if (minimumHeight != i11) {
                        materialCardView.setMinimumHeight(i11);
                        materialCardView.requestLayout();
                    }
                    materialCardView.post(new in.swiggy.android.commonsui.bindingadapters.b(18, jVar, materialCardView));
                }
            } else {
                z4 = true;
            }
            kotlin.jvm.internal.m.d(this.y, i2);
            ShapeableImageView shapeableImageView = this.z;
            shapeableImageView.getClass();
            if (!z3 || eVar == null) {
                shapeableImageView.setVisibility(8);
                shapeableImageView.setImageDrawable(null);
            } else {
                int iIntValue2 = (int) (48.0f * shapeableImageView.getResources().getDisplayMetrics().density);
                Integer numValueOf = Integer.valueOf(i7);
                if (i7 <= 0) {
                    numValueOf = null;
                }
                int iIntValue3 = numValueOf != null ? numValueOf.intValue() : iIntValue2;
                Integer numValueOf2 = Integer.valueOf(i6);
                if (i6 <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                }
                ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = iIntValue3;
                    layoutParams.height = iIntValue2;
                    shapeableImageView.setLayoutParams(layoutParams);
                }
                shapeableImageView.setVisibility(z ? 1 : 0);
                shapeableImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                eVar.f45174c.a(eVar.b.b(iIntValue2, iIntValue3, eVar.f45173a), shapeableImageView, new in.swiggy.android.commonapp.navigator.d(9));
                float dimension = shapeableImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_9_6dp);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(-1);
                gradientDrawable.setCornerRadius(dimension);
                shapeableImageView.setBackground(gradientDrawable);
                shapeableImageView.setPadding(0, 0, 0, 0);
                com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                mVar.c(dimension);
                shapeableImageView.setShapeAppearanceModel(mVar.a());
                shapeableImageView.setClipToOutline(z4);
                shapeableImageView.setStrokeWidth(shapeableImageView.getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp));
                String str6 = str2 == null ? "" : str2;
                Context context2 = shapeableImageView.getContext();
                context2.getClass();
                Integer numT = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.T(context2, str6);
                if (numT != null) {
                    iG1 = numT.intValue();
                } else {
                    Context context3 = shapeableImageView.getContext();
                    context3.getClass();
                    iG1 = in.swiggy.android.feature.logout.a.g0(context3, in.swiggy.android.dls.f.colorBackgroundSecondary);
                }
                shapeableImageView.setStrokeColor(ColorStateList.valueOf(iG1));
            }
            ?? r0 = this.A;
            r0.getClass();
            r0.removeAllViews();
            Iterable iterable = arrayList2 == null ? EmptyList.f87280a : arrayList2;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : iterable) {
                in.swiggy.android.dodineoutwidgets.models.luxe.a aVar = (in.swiggy.android.dodineoutwidgets.models.luxe.a) obj;
                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.G(aVar.f46663e) || in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.G(aVar.f46664f)) {
                    arrayList5.add(obj);
                }
            }
            if (arrayList5.isEmpty()) {
                r0.setVisibility(8);
                i8 = 2;
            } else {
                r0.setVisibility(0);
                Context context4 = r0.getContext();
                Resources resources = r0.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
                i8 = 2;
                int dimensionPixelSize2 = resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
                Iterator it2 = arrayList5.iterator();
                int i12 = 0;
                r2 = r2;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodineoutwidgets.models.luxe.a aVar2 = (in.swiggy.android.dodineoutwidgets.models.luxe.a) next;
                    int i14 = dimensionPixelSize3;
                    LinearLayout linearLayout = new LinearLayout(context4);
                    Iterator it3 = it2;
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(48);
                    Context context5 = linearLayout.getContext();
                    int i15 = i12;
                    int i16 = aVar2.b;
                    in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar3 = cVar;
                    int i17 = aVar2.f46661c;
                    context5.getClass();
                    Integer numR = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.R(context5, i16);
                    if (numR != null) {
                        int iIntValue4 = numR.intValue();
                        Integer numR2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.R(context5, i17);
                        if (numR2 != null) {
                            doTextInfoV3 = doTextInfoV2;
                            int iIntValue5 = numR2.intValue();
                            textColor2 = textColor;
                            Integer numS = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.S(context5, aVar2.b);
                            if (numS != null) {
                                int iIntValue6 = numS.intValue();
                                Integer numS2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.S(context5, i17);
                                if (numS2 != null) {
                                    int iIntValue7 = numS2.intValue();
                                    str3 = str;
                                    in.swiggy.android.dls.imageloading.e eVar2 = aVar2.f46660a;
                                    if (eVar2 != null) {
                                        AppCompatImageView appCompatImageView = new AppCompatImageView(context5);
                                        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                        Integer numT2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.T(context5, aVar2.f46662d);
                                        if (numT2 != null) {
                                            appCompatImageView.setImageTintList(ColorStateList.valueOf(numT2.intValue()));
                                        }
                                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iIntValue6, iIntValue7);
                                        layoutParams2.setMarginEnd(dimensionPixelSize2);
                                        linearLayout.addView(appCompatImageView, layoutParams2);
                                        in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView, eVar2, iIntValue5, iIntValue4, 8);
                                    }
                                } else {
                                    str3 = str;
                                }
                            } else {
                                str3 = str;
                            }
                        } else {
                            doTextInfoV3 = doTextInfoV2;
                            str3 = str;
                            textColor2 = textColor;
                        }
                    } else {
                        doTextInfoV3 = doTextInfoV2;
                        str3 = str;
                        textColor2 = textColor;
                    }
                    LinearLayout linearLayout2 = new LinearLayout(context4);
                    linearLayout2.setOrientation(1);
                    DoTextInfoV2 doTextInfoV5 = aVar2.f46663e;
                    if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.G(doTextInfoV5)) {
                        doTextInfoV5 = null;
                    }
                    if (doTextInfoV5 != null) {
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.h(linearLayout2, doTextInfoV5, 0, 1);
                    }
                    DoTextInfoV2 doTextInfoV6 = aVar2.f46664f;
                    if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.G(doTextInfoV6)) {
                        doTextInfoV6 = null;
                    }
                    if (doTextInfoV6 != null) {
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.h(linearLayout2, doTextInfoV6, linearLayout2.getChildCount() == 0 ? 0 : i14, 2);
                    }
                    linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    if (i15 > 0) {
                        layoutParams3.topMargin = dimensionPixelSize;
                    }
                    r0.addView(linearLayout, layoutParams3);
                    dimensionPixelSize3 = i14;
                    i12 = i13;
                    it2 = it3;
                    cVar = cVar3;
                    textColor = textColor2;
                    doTextInfoV2 = doTextInfoV3;
                    str = str3;
                    arrayList = arrayList;
                    r2 = r2 == true ? 1 : 0;
                }
            }
            ?? r42 = r2;
            ArrayList arrayList6 = arrayList;
            DoTextInfoV2 doTextInfoV7 = doTextInfoV2;
            String str7 = str;
            cVar2 = cVar;
            TextColor textColor4 = textColor;
            kotlin.jvm.internal.m.d(this.B, i3);
            ?? r1 = this.B;
            r1.getClass();
            r1.removeAllViews();
            r1.setBackground(null);
            Iterable iterable2 = arrayList3 == null ? EmptyList.f87280a : arrayList3;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : iterable2) {
                in.swiggy.android.dodineoutwidgets.models.luxe.b bVar = (in.swiggy.android.dodineoutwidgets.models.luxe.b) obj2;
                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.G(bVar.f46665a) || bVar.f46668e != null || bVar.f46669f != null) {
                    arrayList7.add(obj2);
                }
            }
            if (arrayList7.isEmpty()) {
                r1.setVisibility(8);
            } else {
                r1.setVisibility(0);
                r1.setOrientation(0);
                int i18 = 16;
                r1.setGravity(16);
                Resources resources2 = r1.getResources();
                Object parent = r1.getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view != null) {
                    int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
                    Integer numValueOf3 = Integer.valueOf(width);
                    if (width <= 0) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        iIntValue = numValueOf3.intValue();
                    } else {
                        iIntValue = resources2.getDisplayMetrics().widthPixels;
                    }
                } else {
                    iIntValue = resources2.getDisplayMetrics().widthPixels;
                }
                ViewGroup.LayoutParams layoutParams4 = r1.getLayoutParams();
                if (layoutParams4 != null) {
                    arrayList7.size();
                    layoutParams4.width = -2;
                } else {
                    layoutParams4 = null;
                }
                r1.setLayoutParams(layoutParams4);
                if (arrayList7.size() > 1) {
                    in.swiggy.android.dodineoutwidgets.models.luxe.b bVar2 = (in.swiggy.android.dodineoutwidgets.models.luxe.b) CollectionsKt.U(arrayList7);
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.L(r1, bVar2.f46666c, bVar2.f46667d);
                }
                int i19 = 0;
                for (Object obj3 : arrayList7) {
                    int i20 = i19 + 1;
                    if (i19 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.dodineoutwidgets.models.luxe.b bVar3 = (in.swiggy.android.dodineoutwidgets.models.luxe.b) obj3;
                    if (i19 > 0 && (doTextInfoV4 = bVar3.f46665a) != null) {
                        Context context6 = r1.getContext();
                        context6.getClass();
                        DlsTextView dlsTextView = new DlsTextView(context6, null, i8, null);
                        dlsTextView.setIncludeFontPadding(false);
                        int iC = (int) androidx.compose.ui.contentcapture.b.c(4.0f, dlsTextView.getContext());
                        dlsTextView.setPadding(iC, 0, iC, 0);
                        androidx.compose.ui.contentcapture.b.j(dlsTextView, DoTextInfoV2.a(doTextInfoV4, "+", null, null, 14));
                        String str8 = bVar3.b;
                        Context context7 = dlsTextView.getContext();
                        context7.getClass();
                        Integer numT3 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.T(context7, str8);
                        if (numT3 != null) {
                            dlsTextView.setTextColor(numT3.intValue());
                        }
                        r1.addView(dlsTextView);
                    }
                    LinearLayout linearLayout3 = new LinearLayout(r1.getContext());
                    linearLayout3.setGravity(i18);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setMinimumHeight(resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp));
                    linearLayout3.setPadding(resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp));
                    if (arrayList7.size() == 1) {
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.L(linearLayout3, bVar3.f46666c, bVar3.f46667d);
                    }
                    for (in.swiggy.android.dls.imageloading.e eVar3 : kotlin.collections.x.v(new in.swiggy.android.dls.imageloading.e[]{bVar3.f46668e, bVar3.f46669f})) {
                        AppCompatImageView appCompatImageView2 = new AppCompatImageView(r1.getContext());
                        appCompatImageView2.setImportantForAccessibility(2);
                        appCompatImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp), resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                        if (linearLayout3.getChildCount() > 0) {
                            layoutParams5.setMarginStart(resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp));
                        }
                        linearLayout3.addView(appCompatImageView2, layoutParams5);
                        in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView2, eVar3, -1, -1, 8);
                    }
                    DoTextInfoV2 doTextInfoV8 = bVar3.f46665a;
                    if (doTextInfoV8 != null) {
                        Context context8 = r1.getContext();
                        context8.getClass();
                        DlsTextView dlsTextView2 = new DlsTextView(context8, null, 2, null);
                        dlsTextView2.setIncludeFontPadding(false);
                        dlsTextView2.setMaxLines(1);
                        dlsTextView2.setEllipsize(TextUtils.TruncateAt.END);
                        if (arrayList7.size() == 1) {
                            int dimensionPixelSize4 = resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
                            int dimensionPixelSize5 = resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
                            int dimensionPixelSize6 = resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp);
                            int paddingLeft = ((iIntValue - linearLayout3.getPaddingLeft()) - linearLayout3.getPaddingRight()) - (linearLayout3.getChildCount() * dimensionPixelSize4);
                            int childCount = linearLayout3.getChildCount() - 1;
                            if (childCount < 0) {
                                childCount = 0;
                            }
                            int i21 = paddingLeft - (childCount * dimensionPixelSize5);
                            if (linearLayout3.getChildCount() <= 0) {
                                dimensionPixelSize6 = 0;
                            }
                            int i22 = i21 - dimensionPixelSize6;
                            if (i22 < 1) {
                                i22 = 1;
                            }
                            dlsTextView2.setMaxWidth(i22);
                        }
                        androidx.compose.ui.contentcapture.b.j(dlsTextView2, doTextInfoV8);
                        String str9 = bVar3.b;
                        Context context9 = r1.getContext();
                        context9.getClass();
                        Integer numT4 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.T(context9, str9);
                        if (numT4 != null) {
                            dlsTextView2.setTextColor(numT4.intValue());
                        }
                        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                        if (linearLayout3.getChildCount() > 0) {
                            layoutParams6.setMarginStart(resources2.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp));
                        }
                        linearLayout3.addView(dlsTextView2, layoutParams6);
                    }
                    r1.addView(linearLayout3, new LinearLayout.LayoutParams(-2, -2));
                    i19 = i20;
                    i18 = 16;
                    i8 = 2;
                }
            }
            kotlin.jvm.internal.m.d(this.D, r42 == true ? 1 : 0);
            LinearLayout linearLayout4 = this.D;
            linearLayout4.getClass();
            if (str2 == null) {
                str2 = "";
            }
            Context context10 = linearLayout4.getContext();
            context10.getClass();
            Integer numT5 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.T(context10, str2);
            if (numT5 != null) {
                iG0 = numT5.intValue();
            } else {
                Context context11 = linearLayout4.getContext();
                context11.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context11, in.swiggy.android.dls.f.colorBackgroundSecondary);
            }
            Drawable background = linearLayout4.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            GradientDrawable gradientDrawable2 = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setStroke(linearLayout4.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), iG0);
                gradientDrawable2.setCornerRadius(linearLayout4.getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp));
            }
            org.slf4j.helpers.g.l(this.E, arrayList6);
            com.bumptech.glide.d.y0(this.F, str7);
            com.facebook.appevents.c.e0(this.F, textColor4);
            LinearLayout linearLayout5 = this.G;
            linearLayout5.getClass();
            linearLayout5.removeAllViews();
            if (list == null) {
                list = EmptyList.f87280a;
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj4 : list) {
                String title = ((TextInfoV2) obj4).getTitle();
                if (title != null && !StringsKt.T(title)) {
                    arrayList8.add(obj4);
                }
            }
            if (arrayList8.isEmpty()) {
                linearLayout5.setVisibility(8);
            } else {
                linearLayout5.setVisibility(0);
                int dimensionPixelSize7 = linearLayout5.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
                int i23 = 0;
                for (Object obj5 : arrayList8) {
                    int i24 = i23 + 1;
                    if (i23 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    Context context12 = linearLayout5.getContext();
                    context12.getClass();
                    DlsTextView dlsTextView3 = new DlsTextView(context12, null, 2, null);
                    dlsTextView3.setIncludeFontPadding(false);
                    androidx.compose.ui.contentcapture.b.j(dlsTextView3, g0.c((TextInfoV2) obj5));
                    dlsTextView3.setSingleLine(true);
                    dlsTextView3.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                    if (i23 > 0) {
                        layoutParams7.topMargin = dimensionPixelSize7;
                    }
                    linearLayout5.addView(dlsTextView3, layoutParams7);
                    i23 = i24;
                }
            }
            num = null;
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.o(this.H, doTextInfoV7);
        } else {
            cVar2 = cVar;
            num = null;
        }
        if ((j2 & 4) != j3) {
            com.facebook.appevents.c.o0(this.x, this.K);
        }
        if ((j2 & j4) != j3) {
            DineoutMediaContainerView dineoutMediaContainerView = this.C;
            dineoutMediaContainerView.getClass();
            if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.f79016e) {
                return;
            }
            dineoutMediaContainerView.setFavoriteIconInset(dineoutMediaContainerView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
            in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.c cVar4 = cVar2;
            if (dineoutMediaContainerView.m441getDataModel() != cVar4) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.n(dineoutMediaContainerView, cVar4, cVar4 != null ? cVar4.f82817e : num, cVar4 != null ? cVar4.f82818f : num);
            }
            dineoutMediaContainerView.setFavorite(z2);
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
            this.L = 4L;
        }
        C();
    }
}
