package in.swiggy.android.mxn.feature.dineout.featureAds.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import androidx.databinding.q;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.foodcartcommons.services.c;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.u;
import in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d;
import in.swiggy.android.mxn.feature.dynamicwidget.e;
import in.swiggy.android.mxn.l;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.f;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lin/swiggy/android/mxn/feature/dineout/featureAds/ui/AnimatedFeaturedDineoutWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/mxn/feature/dineout/featureAds/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/mxn/feature/dineout/featureAds/model/a;", "model", "", "setDataModel", "(Lin/swiggy/android/mxn/feature/dineout/featureAds/model/a;)V", "Lin/swiggy/android/mxn/feature/dineout/featureAds/viewModel/d;", "vm", "setVm", "(Lin/swiggy/android/mxn/feature/dineout/featureAds/viewModel/d;)V", "Lin/swiggy/android/widget/commons/cardheader/g;", "setCardVm", "(Lin/swiggy/android/widget/commons/cardheader/g;)V", "data", "setupViewPager", "", "getAutoScrollDurationInMs", "()Ljava/lang/Long;", "getCurrentVisibleItem", "()Ljava/lang/Object;", "value", "a", "Lin/swiggy/android/mxn/feature/dineout/featureAds/model/a;", "setModel", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnimatedFeaturedDineoutWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f58573m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.android.mxn.feature.dineout.featureAds.model.a model;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f58575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f58576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Haptic f58577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f58578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f58579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f58580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f58581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f58582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.databinding.a f58583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.facebook.shimmer.a f58584l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedFeaturedDineoutWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Haptic haptic = Haptic.Strong;
        this.f58577e = haptic;
        this.f58583k = (in.swiggy.android.mxn.databinding.a) h.d(LayoutInflater.from(context), l.animated_featured_widget, this, true, null);
        this.f58577e = m.v(context, attributeSet, haptic);
    }

    private final Long getAutoScrollDurationInMs() {
        ContainerAnimation containerAnimation;
        Long duration;
        Integer num;
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = this.model;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (aVar != null && (num = aVar.f58567h) != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return Long.valueOf(timeUnit.toMillis(num.intValue()));
            }
        }
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar2 = this.model;
        if (aVar2 != null && (containerAnimation = aVar2.f58562c) != null && (duration = containerAnimation.getDuration()) != null) {
            if (duration.longValue() <= 0) {
                duration = null;
            }
            if (duration != null) {
                return Long.valueOf(timeUnit.toMillis(duration.longValue()));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCurrentVisibleItem() {
        q qVar;
        in.swiggy.android.mxn.databinding.a aVar = this.f58583k;
        int currentItem = aVar.y.getCurrentItem();
        v0 adapter = aVar.y.getAdapter();
        in.swiggy.android.commonsui.ui.binding.a aVar2 = adapter instanceof in.swiggy.android.commonsui.ui.binding.a ? (in.swiggy.android.commonsui.ui.binding.a) adapter : null;
        if (aVar2 == null || (qVar = aVar2.f32406i) == null) {
            return null;
        }
        int size = qVar.size();
        if (aVar2.f32403f) {
            currentItem %= size;
        }
        return CollectionsKt.W(currentItem, qVar);
    }

    public static final void n(AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget) {
        Context context = animatedFeaturedDineoutWidget.getContext();
        context.getClass();
        if (c.H(context) || animatedFeaturedDineoutWidget.b == null) {
            return;
        }
        ViewPager2 viewPager2 = animatedFeaturedDineoutWidget.f58583k.y;
        animatedFeaturedDineoutWidget.f58579g++;
        int currentItem = viewPager2.getCurrentItem() + 1;
        v0 adapter = viewPager2.getAdapter();
        viewPager2.i(currentItem % (adapter != null ? adapter.e() : 1), true);
    }

    public static void s(Object obj, boolean z, int i2) {
        if ((obj instanceof e) || (obj instanceof in.swiggy.android.widget.item.meals.c)) {
            ((u) obj).C1(z);
            ((g) obj).e(z ? 100 : 0);
        } else if (obj instanceof in.swiggy.android.mxn.feature.reels.b) {
            if (z) {
                ((in.swiggy.android.mxn.feature.reels.b) obj).w(i2);
            } else {
                ((in.swiggy.android.mxn.feature.reels.b) obj).v();
            }
        }
    }

    private final void setModel(in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar) {
        this.model = aVar;
        if (aVar != null) {
            setupViewPager(aVar);
            in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar2 = this.model;
            f fVar = aVar2 != null ? aVar2.b : null;
            int i2 = 0;
            in.swiggy.android.mxn.databinding.a aVar3 = this.f58583k;
            if (fVar == null) {
                aVar3.x.setVisibility(8);
            } else {
                aVar3.x.setVisibility(0);
                aVar3.x.postDelayed(new in.swiggy.android.imPdp.views.g(19, this, fVar), 300L);
            }
            ObservableBoolean observableBoolean = aVar.f58569j;
            if (observableBoolean != null) {
                observableBoolean.z(new a(aVar, this, i2));
            }
            a aVar4 = new a(this, aVar);
            this.f58576d = aVar4;
            aVar.f58571l.z(aVar4);
            View childAt = aVar3.y.getChildAt(0);
            RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
            if (recyclerView != null) {
                x0.o(recyclerView, new androidx.core.widget.f(6));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDotIndicator$lambda$0$0(AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget) {
        DotIndicator dotIndicator = animatedFeaturedDineoutWidget.f58583k.x;
        dotIndicator.getClass();
        int currentItem = animatedFeaturedDineoutWidget.f58583k.y.getCurrentItem();
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = animatedFeaturedDineoutWidget.model;
        dotIndicator.f(currentItem % (aVar != null ? aVar.f58561a : 1), false);
    }

    private final void setupViewPager(in.swiggy.android.mxn.feature.dineout.featureAds.model.a data) {
        int I;
        int I2;
        WidgetMargin margin;
        WidgetMargin margin2;
        in.swiggy.android.mxn.databinding.a aVar = this.f58583k;
        ViewPager2 viewPager2 = aVar.y;
        FrameLayout frameLayout = aVar.z;
        View view = aVar.f10142e;
        ViewPager2 viewPager3 = aVar.y;
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ContainerStyleV2 containerStyleV2 = data.f58565f;
        if (containerStyleV2 == null || (margin2 = containerStyleV2.getMargin()) == null) {
            I = 0;
        } else {
            int top = margin2.getTop();
            Resources resources = view.getResources();
            resources.getClass();
            I = (int) in.swiggy.android.menupage.fragment.g.I(top, resources);
        }
        marginLayoutParams.topMargin = I;
        ContainerStyleV2 containerStyleV3 = data.f58565f;
        if (containerStyleV3 == null || (margin = containerStyleV3.getMargin()) == null) {
            I2 = 0;
        } else {
            int bottom = margin.getBottom();
            Resources resources2 = view.getResources();
            resources2.getClass();
            I2 = (int) in.swiggy.android.menupage.fragment.g.I(bottom, resources2);
        }
        marginLayoutParams.bottomMargin = I2;
        viewPager3.setLayoutParams(marginLayoutParams);
        if (data.n) {
            int iJ = (int) in.swiggy.android.menupage.fragment.g.j(16.0f, getContext());
            frameLayout.setPadding(iJ, 0, iJ, 0);
            ViewGroup.LayoutParams layoutParams2 = viewPager3.getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.setMarginEnd(0);
            viewPager3.setLayoutParams(marginLayoutParams2);
            o(true);
        } else {
            frameLayout.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams3 = viewPager3.getLayoutParams();
            layoutParams3.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams3.setMarginEnd((int) in.swiggy.android.menupage.fragment.g.j(6.0f, getContext()));
            viewPager3.setLayoutParams(marginLayoutParams3);
            o(false);
        }
        viewPager3.post(new in.swiggy.android.imPdp.views.g(18, this, data));
    }

    public final void o(boolean z) {
        in.swiggy.android.mxn.databinding.a aVar = this.f58583k;
        aVar.z.setClipToPadding(z);
        aVar.z.setClipChildren(z);
        setClipChildren(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = this.model;
        if (aVar != null) {
            int i2 = aVar.f58561a;
            ViewPager2 viewPager2 = this.f58583k.y;
            b bVar = this.b;
            if (bVar != null) {
                viewPager2.k(bVar);
                this.b = null;
            }
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.f87427a = viewPager2.getCurrentItem();
            b bVar2 = new b(this, i2, ref$IntRef, viewPager2);
            this.b = bVar2;
            viewPager2.f(bVar2);
            in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar2 = this.model;
            if (aVar2 != null && aVar2.f58566g) {
                r();
                q(i2);
            }
        }
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar3 = this.model;
        if (aVar3 != null) {
            a aVar4 = new a(aVar3, this, 2);
            ObservableBoolean observableBoolean = aVar3.f58570k;
            if (observableBoolean != null) {
                observableBoolean.z(aVar4);
            }
            this.f58575c = aVar4;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ObservableBoolean observableBoolean;
        super.onDetachedFromWindow();
        d dVar = this.f58582j;
        if (dVar != null) {
            dVar.onRelease();
        }
        t();
        com.facebook.shimmer.a aVar = this.f58584l;
        in.swiggy.android.mxn.databinding.a aVar2 = this.f58583k;
        if (aVar != null) {
            aVar2.y.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
        }
        this.f58584l = null;
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar3 = this.model;
        if (aVar3 != null && (observableBoolean = aVar3.f58570k) != null) {
            a aVar4 = this.f58575c;
            if (aVar4 == null) {
                return;
            } else {
                observableBoolean.y3(aVar4);
            }
        }
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar5 = this.model;
        if (aVar5 != null) {
            ObservableBoolean observableBoolean2 = aVar5.f58571l;
            a aVar6 = this.f58576d;
            if (aVar6 == null) {
                return;
            } else {
                observableBoolean2.y3(aVar6);
            }
        }
        b bVar = this.b;
        if (bVar != null) {
            aVar2.y.k(bVar);
        }
        this.b = null;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar;
        ObservableBoolean observableBoolean;
        super.onWindowVisibilityChanged(i2);
        Object currentVisibleItem = getCurrentVisibleItem();
        if (i2 != 0) {
            if (currentVisibleItem instanceof in.swiggy.android.mxn.feature.reels.b) {
                ((in.swiggy.android.mxn.feature.reels.b) currentVisibleItem).v();
            }
            t();
            return;
        }
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar2 = this.model;
        if (aVar2 != null && (observableBoolean = aVar2.f58569j) != null && observableBoolean.b && (currentVisibleItem instanceof in.swiggy.android.mxn.feature.reels.b)) {
            ((in.swiggy.android.mxn.feature.reels.b) currentVisibleItem).w(this.f58583k.y.getCurrentItem());
        }
        if (this.f58578f != null || (aVar = this.model) == null || !aVar.f58566g || this.f58581i) {
            return;
        }
        q(aVar.f58561a);
    }

    public final int p(int i2) {
        ContainerAnimation containerAnimation;
        Integer frequencyCapping;
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = this.model;
        int iIntValue = (aVar == null || (containerAnimation = aVar.f58562c) == null || (frequencyCapping = containerAnimation.getFrequencyCapping()) == null) ? 0 : frequencyCapping.intValue();
        if (iIntValue <= 0 || i2 <= 0) {
            return Integer.MAX_VALUE;
        }
        return iIntValue * i2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public final void q(int i2) {
        Long lValueOf;
        ContainerAnimation containerAnimation;
        Long startDelay;
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = this.model;
        if (aVar == null || (containerAnimation = aVar.f58562c) == null || (startDelay = containerAnimation.getStartDelay()) == null) {
            lValueOf = null;
        } else {
            if (startDelay.longValue() <= 0) {
                startDelay = null;
            }
            if (startDelay != null) {
                lValueOf = Long.valueOf(TimeUnit.SECONDS.toMillis(startDelay.longValue()));
            } else {
                lValueOf = null;
            }
        }
        Long autoScrollDurationInMs = getAutoScrollDurationInMs();
        if (autoScrollDurationInMs != null) {
            long jLongValue = autoScrollDurationInMs.longValue();
            int iP = p(i2);
            if (this.f58580h && !this.f58581i && this.f58579g < iP && this.f58578f == null) {
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                this.f58578f = n.w(n.a(kotlinx.coroutines.internal.m.f88127a), null, null, new AnimatedFeaturedDineoutWidget$initializeAutoScroll$1(lValueOf, this, iP, jLongValue, null), 3);
            }
        }
    }

    public final void r() {
        com.facebook.shimmer.a aVar = this.f58584l;
        in.swiggy.android.mxn.databinding.a aVar2 = this.f58583k;
        if (aVar != null) {
            aVar2.y.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
        }
        this.f58584l = new com.facebook.shimmer.a(this, 4);
        aVar2.y.getViewTreeObserver().addOnGlobalLayoutListener(this.f58584l);
    }

    public final void setCardVm(@NotNull in.swiggy.android.widget.commons.cardheader.g vm) {
        vm.getClass();
        this.f58583k.Z(vm);
    }

    public void setDataModel(@NotNull in.swiggy.android.mxn.feature.dineout.featureAds.model.a model) {
        model.getClass();
        setModel(model);
    }

    public final void setVm(@NotNull d vm) {
        vm.getClass();
        this.f58583k.a0(vm);
        this.f58582j = vm;
    }

    public final void t() {
        u1 u1Var = this.f58578f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f58578f = null;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.mxn.feature.dineout.featureAds.model.a m309getDataModel() {
        return this.model;
    }
}
