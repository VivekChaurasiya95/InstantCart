package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.do_component_kit.databinding.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v3/DigitalMenuOfferItemV3;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setupPager", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/j;)V", "setupDotIndicator", "setupAutoScroller", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "setDataModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ViewConstructor"})
public final class DigitalMenuOfferItemV3 extends ConstraintLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f83127f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.j f83128a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f83129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f83130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.utils.g f83131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuOfferItemV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (p0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_layout_digital_menu_offer_item_v3, this, true, null);
    }

    private final void setupAutoScroller(in.swiggy.dls.do_component_kit.offerwidget.model.j model) {
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar;
        in.swiggy.dls.do_component_kit.utils.g gVar = this.f83131e;
        if (gVar != null) {
            gVar.a();
        }
        Context context = getContext();
        context.getClass();
        if (in.swiggy.android.widget.instamart.grid.di.a.p(context) || (aVar = model.f83013g) == null) {
            return;
        }
        ViewPager2 viewPager2 = this.b.x;
        viewPager2.getClass();
        this.f83131e = new in.swiggy.dls.do_component_kit.utils.g(viewPager2, aVar, true);
    }

    private final void setupDotIndicator(in.swiggy.dls.do_component_kit.offerwidget.model.j model) {
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.f fVar = model.f83012f;
        p0 p0Var = this.b;
        if (fVar == null || model.f83011e.size() <= 1) {
            p0Var.w.setVisibility(8);
        } else {
            p0Var.w.setVisibility(0);
            p0Var.w.setDataModel(fVar);
        }
    }

    private final void setupPager(in.swiggy.dls.do_component_kit.offerwidget.model.j model) {
        h0 h0Var = this.f83129c;
        p0 p0Var = this.b;
        if (h0Var != null) {
            p0Var.x.k(h0Var);
        }
        g0 g0Var = this.f83130d;
        if (g0Var != null) {
            p0Var.x.k(g0Var);
        }
        ViewPager2 viewPager2 = p0Var.x;
        ViewPager2 viewPager3 = p0Var.x;
        byte b = 0;
        viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(model.f83011e, new b(model, b), new in.swiggy.dls.do_component_kit.offerwidget.v2.c(b, 2)));
        DotIndicator dotIndicator = p0Var.w;
        dotIndicator.getClass();
        viewPager3.getClass();
        h0 h0Var2 = new h0(dotIndicator, viewPager3);
        this.f83129c = h0Var2;
        this.f83130d = new g0(2, new b(model, 1));
        viewPager3.f(h0Var2);
        g0 g0Var2 = this.f83130d;
        if (g0Var2 != null) {
            viewPager3.f(g0Var2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g0 g0Var = this.f83130d;
        p0 p0Var = this.b;
        if (g0Var != null) {
            p0Var.x.k(g0Var);
        }
        h0 h0Var = this.f83129c;
        if (h0Var != null) {
            p0Var.x.k(h0Var);
        }
        in.swiggy.dls.do_component_kit.utils.g gVar = this.f83131e;
        if (gVar != null) {
            gVar.a();
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.j model) {
        model.getClass();
        this.f83128a = model;
        setupDotIndicator(model);
        setupPager(model);
        setupAutoScroller(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.j m454getDataModel() {
        return this.f83128a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DigitalMenuOfferItemV3(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DigitalMenuOfferItemV3(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
