package in.swiggy.dls.componentkit.tabs;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.a1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.card.MaterialCardView;
import in.juspay.hyper.constants.LogCategory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.s;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lin/swiggy/dls/componentkit/tabs/TabsComponentV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/tabs/h;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataModel", "", "setupSlidingStrip", "(Lin/swiggy/dls/componentkit/tabs/h;)V", "setupRecyclerView", "getDataModel", "()Lin/swiggy/dls/componentkit/tabs/h;", "model", "setDataModel", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lin/swiggy/dls/componentkit/tabs/a;", "f", "Lkotlin/Lazy;", "getSmoothScroller", "()Lin/swiggy/dls/componentkit/tabs/a;", "smoothScroller", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabsComponentV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f82121k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f82122a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.databinding.j f82124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Lazy smoothScroller;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f82127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f82128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f82129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f82130j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabsComponentV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f82123c = -1;
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.dls.componentkit.i.dls_ck_component_tab_v2, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = in.swiggy.dls.componentkit.g.recyclerview;
        RecyclerView recyclerView = (RecyclerView) com.facebook.appevents.c.u(viewInflate, i2);
        if (recyclerView != null) {
            i2 = in.swiggy.dls.componentkit.g.sliding_strip;
            MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewInflate, i2);
            if (materialCardView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                i2 = in.swiggy.dls.componentkit.g.sliding_strip_shadow;
                View viewU = com.facebook.appevents.c.u(viewInflate, i2);
                if (viewU != null) {
                    i2 = in.swiggy.dls.componentkit.g.sliding_strip_wrapper;
                    FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i2);
                    if (frameLayout != null) {
                        this.f82124d = new in.swiggy.android.commonsui.ui.databinding.j(constraintLayout, recyclerView, materialCardView, constraintLayout, viewU, frameLayout);
                        this.f82125e = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp);
                        this.smoothScroller = LazyKt.lazy(new in.swiggy.dls.componentkit.restaurantlist.datamodels.o(context, 2));
                        this.f82128h = 200L;
                        this.f82129i = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp) * 2;
                        this.f82130j = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_0_5dp);
                        return;
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    private final a getSmoothScroller() {
        return (a) this.smoothScroller.getF87262a();
    }

    private final void setupRecyclerView(h dataModel) {
        Iterator it = dataModel.f82138a.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((k) it.next()).d()) {
                break;
            } else {
                i2++;
            }
        }
        this.f82123c = i2;
        in.swiggy.android.commonsui.ui.databinding.j jVar = this.f82124d;
        RecyclerView recyclerView = (RecyclerView) jVar.f32420c;
        RecyclerView recyclerView2 = (RecyclerView) jVar.f32420c;
        v0 adapter = recyclerView.getAdapter();
        n nVar = adapter instanceof n ? (n) adapter : null;
        if (nVar != null) {
            nVar.f82166f = this.f82123c;
        }
        recyclerView2.p();
        recyclerView2.post(new in.swiggy.android.widget.multisizemxn.item.e(this, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRecyclerView$lambda$1(TabsComponentV2 tabsComponentV2) {
        View view;
        in.swiggy.android.commonsui.ui.databinding.j jVar = tabsComponentV2.f82124d;
        h hVar = tabsComponentV2.f82127g;
        if (hVar == null || !hVar.f82141e) {
            w1 w1VarL = ((RecyclerView) jVar.f32420c).L(0);
            view = w1VarL != null ? w1VarL.f11577a : null;
        } else {
            a1 a1Var = new a1((RecyclerView) jVar.f32420c);
            int i2 = tabsComponentV2.f82123c;
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 < 0) {
                numValueOf = null;
            }
            view = (View) s.e(a1Var, numValueOf != null ? numValueOf.intValue() : 0);
        }
        if (view != null) {
            FrameLayout frameLayout = (FrameLayout) jVar.f32424g;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).width = (view.getWidth() + tabsComponentV2.f82129i) - (tabsComponentV2.f82125e * 2);
            frameLayout.setLayoutParams(eVar);
            frameLayout.setX(view.getX());
            tabsComponentV2.b = view;
            view.setX(view.getX());
            View viewFindViewById = view.findViewById(in.swiggy.dls.componentkit.g.sliding_strip);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        if (tabsComponentV2.f82123c != -1) {
            v0 adapter = ((RecyclerView) jVar.f32420c).getAdapter();
            n nVar = adapter instanceof n ? (n) adapter : null;
            if (nVar != null) {
                ((k) nVar.f82164d.get(tabsComponentV2.f82123c)).b().invoke();
            }
        }
    }

    private final void setupSlidingStrip(h dataModel) {
        int dimensionPixelSize;
        Integer num;
        ArrayList arrayList = dataModel.f82138a;
        Object obj = null;
        if (CollectionsKt.U(arrayList) instanceof i) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
            i iVar = objFirstOrNull instanceof i ? (i) objFirstOrNull : null;
            dimensionPixelSize = (iVar == null || (num = iVar.f82146g) == null) ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp) : num.intValue();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
        }
        in.swiggy.android.commonsui.ui.databinding.j jVar = this.f82124d;
        FrameLayout frameLayout = (FrameLayout) jVar.f32424g;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = dimensionPixelSize + this.f82129i;
        frameLayout.setLayoutParams(marginLayoutParams);
        for (Object obj2 : arrayList) {
            if (((k) obj2).d()) {
                obj = obj2;
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar == null) {
            kVar = (k) CollectionsKt.U(arrayList);
        }
        MaterialCardView materialCardView = (MaterialCardView) jVar.f32421d;
        Context context = getContext();
        context.getClass();
        materialCardView.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.h0(context, kVar.c().f82157a, 0)));
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.f82124d.f32420c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f82122a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f82122a = null;
        ((RecyclerView) this.f82124d.f32420c).p();
        super.onDetachedFromWindow();
    }

    public void setDataModel(@NotNull h model) {
        model.getClass();
        this.f82127g = model;
        ArrayList arrayList = model.f82138a;
        if (arrayList.isEmpty()) {
            return;
        }
        Integer num = model.f82139c;
        this.f82125e = num != null ? num.intValue() : getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_3dp);
        Integer num2 = model.f82140d;
        in.swiggy.android.commonsui.ui.databinding.j jVar = this.f82124d;
        if (num2 != null) {
            ((ConstraintLayout) jVar.f32423f).getBackground().setTint(num2.intValue());
        } else {
            ((ConstraintLayout) jVar.f32423f).getBackground().setTint(getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_tabs_v2_default));
        }
        RecyclerView recyclerView = (RecyclerView) jVar.f32420c;
        recyclerView.setClipToOutline(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(new n(arrayList, new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 25)));
        setupSlidingStrip(model);
        setupRecyclerView(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public h m415getDataModel() {
        return this.f82127g;
    }
}
