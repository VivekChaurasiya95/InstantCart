package in.swiggy.dls.componentkit.tabs;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import com.google.android.material.card.MaterialCardView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lin/swiggy/dls/componentkit/tabs/TabsComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/tabs/h;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "dataModel", "", "setupSlidingStrip", "(Lin/swiggy/dls/componentkit/tabs/h;)V", "setupRecyclerView", "getDataModel", "()Lin/swiggy/dls/componentkit/tabs/h;", "model", "setDataModel", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lin/swiggy/dls/componentkit/tabs/a;", "f", "Lkotlin/Lazy;", "getSmoothScroller", "()Lin/swiggy/dls/componentkit/tabs/a;", "smoothScroller", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TabsComponent extends ConstraintLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f82112j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f82113a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.e f82115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f82116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final Lazy smoothScroller;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f82118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f82119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f82120i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabsComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f82114c = -1;
        View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.dls.componentkit.i.dls_ck_component_tab, (ViewGroup) this, false);
        addView(viewInflate);
        int i2 = in.swiggy.dls.componentkit.g.overlay_gradient;
        View viewU = com.facebook.appevents.c.u(viewInflate, i2);
        if (viewU != null) {
            i2 = in.swiggy.dls.componentkit.g.recyclerview;
            RecyclerView recyclerView = (RecyclerView) com.facebook.appevents.c.u(viewInflate, i2);
            if (recyclerView != null) {
                i2 = in.swiggy.dls.componentkit.g.sliding_strip;
                MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewInflate, i2);
                if (materialCardView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                    this.f82115d = new in.swiggy.android.dls.databinding.e(constraintLayout, viewU, recyclerView, materialCardView, constraintLayout, 3);
                    this.f82116e = context.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_5dp);
                    this.smoothScroller = LazyKt.lazy(new in.swiggy.dls.componentkit.restaurantlist.datamodels.o(context, 1));
                    this.f82120i = 200L;
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        throw null;
    }

    private final a getSmoothScroller() {
        return (a) this.smoothScroller.getF87262a();
    }

    public static final void l(TabsComponent tabsComponent, View view, int i2) {
        k kVar;
        Function0 function0A;
        tabsComponent.b = view;
        in.swiggy.android.dls.databinding.e eVar = tabsComponent.f82115d;
        ((MaterialCardView) eVar.f44986e).setVisibility(4);
        View viewFindViewById = view.findViewById(in.swiggy.dls.componentkit.g.sliding_strip);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (!tabsComponent.f82119h) {
            tabsComponent.getSmoothScroller().f11538a = i2;
            d1 layoutManager = ((RecyclerView) eVar.f44985d).getLayoutManager();
            if (layoutManager != null) {
                layoutManager.O0(tabsComponent.getSmoothScroller());
            }
        }
        h hVar = tabsComponent.f82118g;
        if (hVar != null && (kVar = (k) hVar.f82138a.get(i2)) != null && (function0A = kVar.a()) != null) {
            function0A.invoke();
        }
        tabsComponent.f82114c = i2;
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
        this.f82114c = i2;
        in.swiggy.android.dls.databinding.e eVar = this.f82115d;
        RecyclerView recyclerView = (RecyclerView) eVar.f44985d;
        RecyclerView recyclerView2 = (RecyclerView) eVar.f44985d;
        v0 adapter = recyclerView.getAdapter();
        n nVar = adapter instanceof n ? (n) adapter : null;
        if (nVar != null) {
            nVar.f82166f = this.f82114c;
        }
        recyclerView2.l(new in.swiggy.android.discovery.pageviewmodels.j(3, this, dataModel));
        if (dataModel.f82138a.size() > 1) {
            recyclerView2.getViewTreeObserver().addOnGlobalLayoutListener(new com.afollestad.materialdialogs.utils.a(8, recyclerView2, this, dataModel));
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.width = -1;
                setLayoutParams(layoutParams);
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams2.width = -2;
                setLayoutParams(layoutParams2);
            }
        }
        recyclerView2.post(new in.swiggy.android.splashrevamped.helper.e(22, this, dataModel));
    }

    private final void setupSlidingStrip(h dataModel) {
        int dimensionPixelSize;
        Integer num;
        MaterialCardView materialCardView = (MaterialCardView) this.f82115d.f44986e;
        ArrayList arrayList = dataModel.f82138a;
        Object obj = null;
        if (CollectionsKt.U(arrayList) instanceof i) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
            i iVar = objFirstOrNull instanceof i ? (i) objFirstOrNull : null;
            dimensionPixelSize = (iVar == null || (num = iVar.f82146g) == null) ? materialCardView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_30dp) : num.intValue();
        } else {
            dimensionPixelSize = materialCardView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
        }
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = dimensionPixelSize;
        materialCardView.setLayoutParams(marginLayoutParams);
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
        Context context = materialCardView.getContext();
        context.getClass();
        materialCardView.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.h0(context, kVar.c().f82157a, 0)));
    }

    @NotNull
    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.f82115d.f44985d;
    }

    public final void m(RecyclerView recyclerView, h hVar) {
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        this.f82115d.f44984c.setVisibility(((LinearLayoutManager) layoutManager).c1() + 1 < hVar.f82138a.size() ? 0 : 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f82113a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f82113a = null;
        ((RecyclerView) this.f82115d.f44985d).p();
        super.onDetachedFromWindow();
    }

    public void setDataModel(@NotNull h model) {
        model.getClass();
        this.f82118g = model;
        ArrayList arrayList = model.f82138a;
        if (arrayList.isEmpty()) {
            return;
        }
        Integer num = model.f82139c;
        this.f82116e = num != null ? num.intValue() : getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_5dp);
        in.swiggy.android.dls.databinding.e eVar = this.f82115d;
        Drawable background = ((ConstraintLayout) eVar.f44987f).getBackground();
        Context context = getContext();
        context.getClass();
        TextColor textColor = model.b;
        Context context2 = getContext();
        Resources.Theme theme = getContext().getTheme();
        theme.getClass();
        background.setTint(in.swiggy.android.foodcartcommons.services.c.h0(context, textColor, context2.getColor(kotlin.jvm.internal.m.O(theme, in.swiggy.android.dls.f.colorBackgroundSecondary))));
        RecyclerView recyclerView = (RecyclerView) eVar.f44985d;
        recyclerView.setClipToOutline(true);
        recyclerView.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(16, recyclerView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_30dp), false));
        int i2 = this.f82116e;
        recyclerView.setPadding(i2, i2, i2, i2);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(new n(arrayList, new in.swiggy.android.dogallery.ui.gallery.tab.a(this, 24)));
        setupSlidingStrip(model);
        setupRecyclerView(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public h m414getDataModel() {
        return this.f82118g;
    }
}
