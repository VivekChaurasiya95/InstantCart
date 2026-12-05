package in.swiggy.dls.componentkit.overlay.v2;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.SpannableTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.o;
import in.swiggy.android.dls.textview.p;
import in.swiggy.android.dls.textview.q;
import in.swiggy.android.dls.textview.y;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.databinding.p0;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lin/swiggy/dls/componentkit/overlay/v2/OverlayV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/overlay/v2/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setUpGradient", "(Lin/swiggy/dls/componentkit/overlay/v2/d;)V", "Lin/swiggy/dls/componentkit/overlay/v2/a;", "offerConfig", "setUpOffer", "(Lin/swiggy/dls/componentkit/overlay/v2/a;)V", "", "drawableId", "setRegularAngularBG", "(I)V", "setUpAdView", "Lin/swiggy/dls/componentkit/overlay/v2/e;", "overlaySizeHelper", "setOverlaySizeHelper", "(Lin/swiggy/dls/componentkit/overlay/v2/e;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/overlay/v2/d;", "setDataModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OverlayV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f81490a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f81491c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OverlayV2$binding$1.b);
        aVarO.getClass();
        this.b = (p0) aVarO;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public static void n(SpannableTextView spannableTextView, q qVar) {
        List list;
        p pVar;
        List list2;
        spannableTextView.setVisibility((qVar == null || (list2 = qVar.f45221a) == null) ? false : list2.isEmpty() ^ true ? 0 : 8);
        if (qVar != null) {
            spannableTextView.setDataModel(qVar);
        }
        if (spannableTextView.getVisibility() == 0) {
            List list3 = qVar != null ? qVar.f45221a : null;
            if (list3 == null) {
                list3 = EmptyList.f87280a;
            }
            if (list3.isEmpty() || qVar == null || (list = qVar.f45221a) == null || (pVar = (p) CollectionsKt.c0(list)) == null || !(pVar instanceof o)) {
                return;
            }
            y yVar = ((o) pVar).b;
            TextStyleV2 textStyleV2 = yVar != null ? yVar.f45227a : null;
            if (textStyleV2 != null) {
                spannableTextView.setTextStyleV2(textStyleV2);
            }
        }
    }

    private final void setRegularAngularBG(int drawableId) {
        if (drawableId != 0) {
            setBackground(getContext().getDrawable(drawableId));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setUpAdView(d model) {
        int dimensionPixelSize;
        e eVar = this.f81490a;
        boolean zK = eVar != null ? eVar.k(model) : false;
        p0 p0Var = this.b;
        AppCompatImageView appCompatImageView = p0Var.b;
        AppCompatImageView appCompatImageView2 = p0Var.b;
        appCompatImageView.setVisibility(zK ? 0 : 8);
        e eVar2 = this.f81490a;
        if (eVar2 != null) {
            appCompatImageView2.setImageResource(eVar2.c());
        }
        model.getClass();
        e eVar3 = this.f81490a;
        Resources resources = getResources();
        if (eVar3 != null) {
            resources.getClass();
            dimensionPixelSize = eVar3.a(resources);
        } else {
            dimensionPixelSize = resources.getDimensionPixelSize(h.spacing_x_small);
        }
        ViewGroup.LayoutParams layoutParams = appCompatImageView2.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (zK || model.f81503h) {
            marginLayoutParams.setMargins(0, 0, 0, dimensionPixelSize);
        } else {
            marginLayoutParams.setMargins(0, 0, 0, 0);
        }
        appCompatImageView2.setLayoutParams(marginLayoutParams);
    }

    private final void setUpGradient(d model) {
        OverlayGradient overlayGradient = model.f81501f;
        if (overlayGradient == null) {
            e eVar = this.f81490a;
            setRegularAngularBG(eVar != null ? eVar.e() : 0);
        } else {
            Context context = getContext();
            context.getClass();
            setBackground(h0.m(overlayGradient, context));
        }
    }

    private final void setUpOffer(a offerConfig) {
        p0 p0Var = this.b;
        SpannableTextView spannableTextView = p0Var.f80617g;
        View view = p0Var.f80615e;
        spannableTextView.setVisibility(offerConfig != null ? 0 : 8);
        view.setVisibility(offerConfig != null ? 0 : 8);
        if (offerConfig != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            d dVar = this.f81491c;
            if (dVar == null || !dVar.f81504i) {
                marginLayoutParams.setMargins(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), 0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_5dp));
            } else {
                marginLayoutParams.setMargins(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), 0, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp));
            }
            view.setLayoutParams(marginLayoutParams);
        }
        if (offerConfig != null) {
            q qVar = offerConfig.f81492a;
            int i2 = offerConfig.b;
            if (i2 != -1) {
                view.setBackgroundResource(i2);
            }
            n(spannableTextView, qVar);
            spannableTextView.setAllCaps(true);
        }
        p0Var.f80613c.setGuidelineEnd(offerConfig != null ? getResources().getDimensionPixelSize(h.spacing_xxx_small) + getResources().getDimensionPixelSize(offerConfig.f81494d) : 0);
    }

    public final boolean l() {
        return this.b.b.getVisibility() == 0;
    }

    public final boolean m() {
        p0 p0Var = this.b;
        return p0Var.f80617g.getVisibility() == 0 || p0Var.f80620j.getVisibility() == 0 || p0Var.f80614d.getVisibility() == 0 || p0Var.f80618h.getVisibility() == 0;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        d dVar = this.f81491c;
        if (dVar == null) {
            super.onMeasure(i2, i3);
            return;
        }
        e eVar = this.f81490a;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(eVar != null ? eVar.f(dVar) : in.swiggy.dls.componentkit.e.dls_ck_dimen_0dp), 1073741824);
        if (dVar.f81503h) {
            super.onMeasure(i2, i3);
        } else {
            super.onMeasure(i2, iMakeMeasureSpec);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setDataModel(@NotNull d model) {
        int iM;
        l lVar;
        l lVar2;
        model.getClass();
        j jVar = model.f81500e;
        this.f81491c = model;
        p0 p0Var = this.b;
        SpannableTextView spannableTextView = p0Var.f80618h;
        q qVar = model.f81497a;
        boolean z = model.f81503h;
        a aVar = model.f81499d;
        n(spannableTextView, qVar);
        SpannableTextView spannableTextView2 = p0Var.f80620j;
        n(spannableTextView2, model.b);
        SpannableTextView spannableTextView3 = p0Var.f80614d;
        n(spannableTextView3, model.f81498c);
        spannableTextView2.setMaxLines(2);
        e eVar = this.f81490a;
        spannableTextView3.setMaxLines(eVar != null ? eVar.b() : 1);
        setUpOffer(aVar);
        setUpAdView(model);
        setUpGradient(model);
        boolean z2 = aVar != null;
        if (spannableTextView2.getVisibility() == 0) {
            e eVar2 = this.f81490a;
            if (eVar2 != null) {
                lVar2 = eVar2.f81506a;
                Resources resources = spannableTextView2.getResources();
                resources.getClass();
                boolean z3 = spannableTextView3.getVisibility() == 0;
                boolean z4 = model.f81505j;
                spannableTextView2.setMaxLines(2);
                int iD = eVar2.d(resources, jVar, z2);
                int i2 = eVar2.i(resources, jVar);
                if (!z) {
                    spannableTextView2.setTranslationY(resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
                    int dimensionPixelSize = resources.getDimensionPixelSize(h.spacing_x_small);
                    if (!z4) {
                        lVar2 = l.a(lVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimensionPixelSize, 7);
                    }
                } else if (!z3) {
                    spannableTextView2.setTranslationY(resources.getDimensionPixelSize(h.spacing_xxx_small));
                    lVar2 = l.a(lVar2, i2 == 0 ? 0 : i2 - ((int) spannableTextView2.getTranslationY()), iD, 5);
                } else if ((jVar instanceof in.swiggy.dls.componentkit.overlay.h) && ((in.swiggy.dls.componentkit.overlay.h) jVar).f81477c) {
                    spannableTextView2.setTranslationY(resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
                    lVar2 = l.a(lVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), 7);
                } else {
                    spannableTextView2.setTranslationY(resources.getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_spacing_6));
                    lVar2 = l.a(lVar2, i2 == 0 ? 0 : i2 - ((int) spannableTextView2.getTranslationY()), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                }
            } else {
                lVar2 = new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15);
            }
            ViewGroup.LayoutParams layoutParams = spannableTextView2.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, (int) lVar2.b, 0, (int) lVar2.f79673d);
                spannableTextView2.setLayoutParams(marginLayoutParams);
            }
        }
        if (spannableTextView3.getVisibility() == 0) {
            e eVar3 = this.f81490a;
            if (eVar3 != null) {
                Resources resources2 = spannableTextView3.getResources();
                resources2.getClass();
                lVar = eVar3.g(resources2, spannableTextView3.getVisibility() == 0, model.f81503h, jVar, z2);
            } else {
                lVar = new l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15);
            }
            ViewGroup.LayoutParams layoutParams2 = spannableTextView3.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            iM = 0;
            marginLayoutParams2.setMargins(0, (int) lVar.b, 0, (int) lVar.f79673d);
            spannableTextView3.setLayoutParams(marginLayoutParams2);
        } else {
            iM = 0;
        }
        if (spannableTextView3.getVisibility() != 0 && z) {
            spannableTextView.setTranslationY(getResources().getDimensionPixelSize(h.spacing_xxx_small));
        } else {
            spannableTextView.setTranslationY(getResources().getDimensionPixelSize(h.spacing_x_small));
        }
        e eVar4 = this.f81490a;
        int iL = eVar4 != null ? eVar4.l() : iM;
        e eVar5 = this.f81490a;
        if (eVar5 != null) {
            iM = eVar5.m();
        }
        int dimensionPixelSize2 = iL != 0 ? getResources().getDimensionPixelSize(iL) : getPaddingLeft();
        int dimensionPixelSize3 = iM != 0 ? getResources().getDimensionPixelSize(iM) : getPaddingRight();
        p0Var.f80619i.setGuidelineBegin(dimensionPixelSize2);
        p0Var.f80616f.setGuidelineEnd(dimensionPixelSize3);
    }

    public final void setOverlaySizeHelper(@NotNull e overlaySizeHelper) {
        overlaySizeHelper.getClass();
        this.f81490a = overlaySizeHelper;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public d m392getDataModel() {
        return this.f81491c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OverlayV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ OverlayV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
