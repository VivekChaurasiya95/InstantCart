package in.swiggy.android.blpathways.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class VerticalBlPathwaysView extends i {
    public static final DecelerateInterpolator q = new DecelerateInterpolator();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f30680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30681m;
    public AdaptiveBlPathwaysTabRow n;
    public final Lazy o;
    public final Lazy p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalBlPathwaysView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1, 1, in.swiggy.android.blpathways.h.bl_pathways_vertical_top_spacing);
        context.getClass();
        this.o = LazyKt.lazy(new t(0, this));
        this.p = LazyKt.lazy(new t(1, this));
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, VerticalBlPathwaysView$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.blpathways.databinding.i iVar = (in.swiggy.android.blpathways.databinding.i) aVarO;
        this.f30695a = new h(iVar.b, iVar.f30566c, iVar.f30567d, null, null);
        in.swiggy.android.blpathways.datamodel.g gVar = this.b;
        if (gVar != null) {
            i(gVar);
        }
    }

    private final int getFullTitleSpacingPx() {
        return ((Number) this.p.getF87262a()).intValue();
    }

    private final int getLayoutUpdateStepPx() {
        return ((Number) this.o.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.blpathways.view.i
    public final void b(in.swiggy.android.blpathways.datamodel.a aVar, h hVar) {
        aVar.getClass();
        hVar.getClass();
        View view = hVar.b;
        int i2 = aVar.f30569c;
        int i3 = aVar.f30570d;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, getFullTitleSpacingPx() + i3);
        layoutParams.gravity = 1;
        view.setLayoutParams(layoutParams);
        AppCompatImageView appCompatImageView = hVar.f30690a;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i3);
        layoutParams2.gravity = 49;
        appCompatImageView.setLayoutParams(layoutParams2);
        appCompatImageView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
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
    @Override // in.swiggy.android.blpathways.view.i
    public final void c(in.swiggy.android.blpathways.datamodel.e eVar, h hVar) {
        hVar.getClass();
        j();
        this.f30680l = null;
        MaterialTextView materialTextView = hVar.f30691c;
        materialTextView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = 0;
        materialTextView.setLayoutParams(layoutParams);
        materialTextView.setPaddingRelative(0, materialTextView.getPaddingTop(), materialTextView.getPaddingEnd(), materialTextView.getPaddingBottom());
        materialTextView.setGravity(1);
    }

    @Override // in.swiggy.android.blpathways.view.i
    public final void d(in.swiggy.android.blpathways.datamodel.g gVar, h hVar) {
        gVar.getClass();
        hVar.getClass();
        MaterialTextView materialTextView = hVar.f30691c;
        in.swiggy.android.blpathways.datamodel.c cVar = gVar.f30590a;
        in.swiggy.android.blpathways.datamodel.a aVar = cVar instanceof in.swiggy.android.blpathways.datamodel.a ? (in.swiggy.android.blpathways.datamodel.a) cVar : null;
        materialTextView.setMinimumWidth(aVar != null ? aVar.f30569c : 0);
        l(cVar);
    }

    @Override // in.swiggy.android.blpathways.view.i
    public final void e() {
        j();
    }

    @Override // in.swiggy.android.blpathways.view.i
    public final LinearLayout.LayoutParams h(int i2, int i3, int i4) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i3);
        layoutParams.gravity = 1;
        layoutParams.topMargin = i4;
        return layoutParams;
    }

    public final void j() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        h contentBinding = getContentBinding();
        if (contentBinding == null || (viewPropertyAnimatorAnimate = contentBinding.f30691c.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.cancel();
    }

    public final boolean k(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (this.f30681m == i2) {
            in.swiggy.android.blpathways.datamodel.g dataModel = getDataModel();
            return l(dataModel != null ? dataModel.f30590a : null);
        }
        this.f30681m = i2;
        in.swiggy.android.blpathways.datamodel.g dataModel2 = getDataModel();
        return l(dataModel2 != null ? dataModel2.f30590a : null);
    }

    public final boolean l(in.swiggy.android.blpathways.datamodel.c cVar) {
        int layoutUpdateStepPx;
        boolean z;
        h contentBinding = getContentBinding();
        if (contentBinding != null) {
            MaterialTextView materialTextView = contentBinding.f30691c;
            View view = contentBinding.b;
            AppCompatImageView appCompatImageView = contentBinding.f30690a;
            if (cVar instanceof in.swiggy.android.blpathways.datamodel.a) {
                int i2 = this.f30681m;
                in.swiggy.android.blpathways.datamodel.a aVar = (in.swiggy.android.blpathways.datamodel.a) cVar;
                int i3 = aVar.f30570d;
                if (i2 > i3) {
                    i2 = i3;
                }
                int fullTitleSpacingPx = getFullTitleSpacingPx() + i3;
                int i4 = this.f30681m;
                if (i4 > fullTitleSpacingPx) {
                    i4 = fullTitleSpacingPx;
                }
                if (i4 <= 0) {
                    layoutUpdateStepPx = 0;
                } else {
                    layoutUpdateStepPx = i4 >= fullTitleSpacingPx ? fullTitleSpacingPx : (i4 / getLayoutUpdateStepPx()) * getLayoutUpdateStepPx();
                }
                int i5 = fullTitleSpacingPx - layoutUpdateStepPx;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams.height != i5) {
                    layoutParams.height = i5;
                    view.setLayoutParams(layoutParams);
                    z = true;
                } else {
                    z = false;
                }
                appCompatImageView.setTranslationY(-i2);
                float alpha = appCompatImageView.getAlpha();
                float f2 = aVar.f30571e;
                if (alpha != f2) {
                    appCompatImageView.setAlpha(f2);
                }
                boolean z2 = i2 == i3;
                in.swiggy.android.blpathways.datamodel.g dataModel = getDataModel();
                if (dataModel != null) {
                    in.swiggy.android.blpathways.datamodel.e eVar = dataModel.b;
                    if (!Intrinsics.e(this.f30680l, Boolean.valueOf(z2))) {
                        boolean z3 = this.f30680l != null;
                        this.f30680l = Boolean.valueOf(z2);
                        String str = eVar.b;
                        String str2 = eVar.f30581a;
                        float f3 = eVar.f30585f;
                        if (str == null) {
                            str = "";
                        }
                        if (str.length() == 0) {
                            str = str2;
                        }
                        if (z2) {
                            str2 = str;
                        }
                        j();
                        if (!z3) {
                            m(str2, contentBinding);
                            materialTextView.setAlpha(f3);
                            return z;
                        }
                        boolean zE = Intrinsics.e(materialTextView.getText(), str2);
                        DecelerateInterpolator decelerateInterpolator = q;
                        if (zE) {
                            materialTextView.animate().alpha(f3).setInterpolator(decelerateInterpolator).setDuration(150L).start();
                            return z;
                        }
                        materialTextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        m(str2, contentBinding);
                        materialTextView.animate().alpha(f3).setInterpolator(decelerateInterpolator).setDuration(150L).start();
                    }
                }
                return z;
            }
        }
        return false;
    }

    public final void m(String str, h hVar) {
        MaterialTextView materialTextView = hVar.f30691c;
        if (Intrinsics.e(materialTextView.getText(), str)) {
            return;
        }
        materialTextView.setText(str);
        for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
            if (parent instanceof r) {
                n nVar = ((r) parent).f30739l;
                if (nVar != null) {
                    nVar.c();
                    return;
                }
                return;
            }
        }
    }

    @Override // in.swiggy.android.blpathways.view.i, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow;
        super.onAttachedToWindow();
        Object parent = getParent();
        while (true) {
            if (!(parent instanceof View)) {
                adaptiveBlPathwaysTabRow = null;
                break;
            } else {
                if (parent instanceof AdaptiveBlPathwaysTabRow) {
                    adaptiveBlPathwaysTabRow = (AdaptiveBlPathwaysTabRow) parent;
                    break;
                }
                parent = ((View) parent).getParent();
            }
        }
        this.n = adaptiveBlPathwaysTabRow;
        if (adaptiveBlPathwaysTabRow == null || !adaptiveBlPathwaysTabRow.f30659k.add(this)) {
            return;
        }
        k(adaptiveBlPathwaysTabRow.f30660l);
    }

    @Override // in.swiggy.android.blpathways.view.i, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = this.n;
        if (adaptiveBlPathwaysTabRow != null) {
            adaptiveBlPathwaysTabRow.f30659k.remove(this);
        }
        this.n = null;
        super.onDetachedFromWindow();
    }
}
