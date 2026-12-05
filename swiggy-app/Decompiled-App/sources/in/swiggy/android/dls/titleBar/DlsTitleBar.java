package in.swiggy.android.dls.titleBar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.animation.keyframe.d;
import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.databinding.m;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.delegate.b;
import in.swiggy.android.dls.titleBar.delegate.c;
import in.swiggy.android.dls.titleBar.delegate.f;
import in.swiggy.android.dls.titleBar.state.TextAlignment;
import in.swiggy.android.dls.titleBar.state.g;
import in.swiggy.android.dls.titleBar.state.j;
import in.swiggy.android.dls.titleBar.state.n;
import in.swiggy.android.dls.titleBar.state.p;
import in.swiggy.android.dls.titleBar.state.q;
import in.swiggy.android.dls.titleBar.state.r;
import in.swiggy.android.dls.titleBar.state.t;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DlsTitleBar extends ConstraintLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f45270k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f45271a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f45272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f45273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f45274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f45275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f45276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f45277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f45278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f45279j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsTitleBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f45272c = new d();
        this.f45273d = new f();
        this.f45274e = new in.swiggy.android.commonapp.navigator.d(8);
        this.f45275f = LazyKt.lazy(new l(22, this, context));
        final int i3 = 0;
        this.f45276g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.titleBar.a
            public final /* synthetic */ DlsTitleBar b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                DlsTitleBar dlsTitleBar = this.b;
                switch (i4) {
                    case 0:
                        return DlsTitleBar.o(dlsTitleBar);
                    case 1:
                        return DlsTitleBar.n(dlsTitleBar);
                    case 2:
                        return DlsTitleBar.m(dlsTitleBar);
                    default:
                        return DlsTitleBar.l(dlsTitleBar);
                }
            }
        });
        final int i4 = 1;
        this.f45277h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.titleBar.a
            public final /* synthetic */ DlsTitleBar b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                DlsTitleBar dlsTitleBar = this.b;
                switch (i5) {
                    case 0:
                        return DlsTitleBar.o(dlsTitleBar);
                    case 1:
                        return DlsTitleBar.n(dlsTitleBar);
                    case 2:
                        return DlsTitleBar.m(dlsTitleBar);
                    default:
                        return DlsTitleBar.l(dlsTitleBar);
                }
            }
        });
        final int i5 = 2;
        this.f45278i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.titleBar.a
            public final /* synthetic */ DlsTitleBar b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                DlsTitleBar dlsTitleBar = this.b;
                switch (i6) {
                    case 0:
                        return DlsTitleBar.o(dlsTitleBar);
                    case 1:
                        return DlsTitleBar.n(dlsTitleBar);
                    case 2:
                        return DlsTitleBar.m(dlsTitleBar);
                    default:
                        return DlsTitleBar.l(dlsTitleBar);
                }
            }
        });
        final int i6 = 3;
        this.f45279j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.titleBar.a
            public final /* synthetic */ DlsTitleBar b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                DlsTitleBar dlsTitleBar = this.b;
                switch (i7) {
                    case 0:
                        return DlsTitleBar.o(dlsTitleBar);
                    case 1:
                        return DlsTitleBar.n(dlsTitleBar);
                    case 2:
                        return DlsTitleBar.m(dlsTitleBar);
                    default:
                        return DlsTitleBar.l(dlsTitleBar);
                }
            }
        });
        setMinimumHeight(getResources().getDimensionPixelSize(h.title_bar_min_height));
        setClipChildren(false);
        setClipToPadding(false);
    }

    private final b getBackgroundDelegate() {
        return (b) this.f45278i.getF87262a();
    }

    private final m getBinding() {
        return (m) this.f45275f.getF87262a();
    }

    private final in.swiggy.android.dls.titleBar.delegate.a getButtonDelegate() {
        return (in.swiggy.android.dls.titleBar.delegate.a) this.f45279j.getF87262a();
    }

    private final c getIconDelegate() {
        return (c) this.f45276g.getF87262a();
    }

    private final in.swiggy.android.dls.titleBar.delegate.h getTextDelegate() {
        return (in.swiggy.android.dls.titleBar.delegate.h) this.f45277h.getF87262a();
    }

    public static in.swiggy.android.dls.titleBar.delegate.a l(DlsTitleBar dlsTitleBar) {
        return new in.swiggy.android.dls.titleBar.delegate.a(dlsTitleBar.getBinding().f45011d, dlsTitleBar.getBinding().f45012e, dlsTitleBar.getBinding().f45013f);
    }

    public static b m(DlsTitleBar dlsTitleBar) {
        return new b(dlsTitleBar, dlsTitleBar.getBinding().f45016i);
    }

    public static in.swiggy.android.dls.titleBar.delegate.h n(DlsTitleBar dlsTitleBar) {
        return new in.swiggy.android.dls.titleBar.delegate.h(dlsTitleBar.getBinding().f45017j, dlsTitleBar.getBinding().f45015h, dlsTitleBar.getIconDelegate());
    }

    public static c o(DlsTitleBar dlsTitleBar) {
        Context context = dlsTitleBar.getContext();
        context.getClass();
        return new c(context, new in.swiggy.android.dls.titleBar.delegate.d((FrameLayout) dlsTitleBar.getBinding().f45014g.b, (DlsIcon) dlsTitleBar.getBinding().f45014g.f31141c, (ImageView) dlsTitleBar.getBinding().f45014g.f31142d), new in.swiggy.android.dls.titleBar.delegate.d((FrameLayout) dlsTitleBar.getBinding().b.b, (DlsIcon) dlsTitleBar.getBinding().b.f31141c, (ImageView) dlsTitleBar.getBinding().b.f31142d), new in.swiggy.android.dls.titleBar.delegate.d((FrameLayout) dlsTitleBar.getBinding().f45010c.b, (DlsIcon) dlsTitleBar.getBinding().f45010c.f31141c, (ImageView) dlsTitleBar.getBinding().f45010c.f31142d));
    }

    public final t getTitleBarState() {
        t tVar = this.f45271a;
        if (tVar == null) {
            return null;
        }
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.l("titleBarState");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f45271a != null) {
            c iconDelegate = getIconDelegate();
            iconDelegate.b.a();
            iconDelegate.f45285c.a();
            iconDelegate.f45286d.a();
        }
        this.b = null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (getMeasuredHeight() < getSuggestedMinimumHeight()) {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getSuggestedMinimumHeight(), 1073741824));
        }
    }

    public final void p(t tVar) {
        Iterable<Pair> iterableC;
        Object failure;
        in.swiggy.android.dls.titleBar.delegate.d dVar;
        in.swiggy.android.dls.titleBar.state.h hVar = in.swiggy.android.dls.titleBar.state.h.f45300c;
        in.swiggy.android.dls.titleBar.delegate.h textDelegate = getTextDelegate();
        ThemeType themeType = tVar.f45323e;
        textDelegate.getClass();
        themeType.getClass();
        textDelegate.f45296d = themeType;
        c iconDelegate = getIconDelegate();
        ThemeType themeType2 = tVar.f45323e;
        iconDelegate.getClass();
        themeType2.getClass();
        iconDelegate.f45287e = themeType2;
        iconDelegate.f45288f = u.k0(themeType2, iconDelegate.f45284a);
        b backgroundDelegate = getBackgroundDelegate();
        backgroundDelegate.getClass();
        Context context = backgroundDelegate.f45282a.getContext();
        context.getClass();
        backgroundDelegate.f45283c = u.k0(themeType2, context);
        getButtonDelegate().getClass();
        in.swiggy.android.dls.titleBar.delegate.h textDelegate2 = getTextDelegate();
        r rVar = tVar.f45320a;
        r rVar2 = tVar.b;
        textDelegate2.getClass();
        textDelegate2.a(textDelegate2.f45294a, rVar);
        textDelegate2.a(textDelegate2.b, rVar2);
        c iconDelegate2 = getIconDelegate();
        g gVar = tVar.f45321c;
        in.swiggy.android.widget.instamart.grid.di.a aVar = gVar.f45298a;
        in.swiggy.android.discovery.b bVar = gVar.b;
        in.swiggy.android.dls.titleBar.delegate.d dVar2 = iconDelegate2.b;
        aVar.getClass();
        if (aVar instanceof p) {
            iconDelegate2.a(dVar2, ((p) aVar).f45309a);
        } else {
            if (!aVar.equals(q.f45310a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            dVar2.b();
        }
        c iconDelegate3 = getIconDelegate();
        bVar.getClass();
        if (bVar instanceof in.swiggy.android.dls.titleBar.state.d) {
            iterableC = z.c(new Pair(((in.swiggy.android.dls.titleBar.state.d) bVar).b, hVar));
        } else {
            if (!bVar.equals(in.swiggy.android.dls.titleBar.state.c.b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            iterableC = EmptyList.f87280a;
        }
        iconDelegate3.getClass();
        iterableC.getClass();
        in.swiggy.android.dls.titleBar.delegate.d dVar3 = iconDelegate3.f45285c;
        dVar3.b();
        in.swiggy.android.dls.titleBar.delegate.d dVar4 = iconDelegate3.f45286d;
        dVar4.b();
        for (Pair pair : iterableC) {
            j jVar = (j) pair.f87263a;
            in.swiggy.android.dls.titleBar.state.h hVar2 = (in.swiggy.android.dls.titleBar.state.h) pair.b;
            if (Intrinsics.e(hVar2, in.swiggy.android.dls.titleBar.state.h.b)) {
                dVar = dVar4;
            } else if (Intrinsics.e(hVar2, hVar)) {
                dVar = dVar3;
            } else if (!Intrinsics.e(hVar2, in.swiggy.android.dls.titleBar.state.h.f45299a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            iconDelegate3.a(dVar, jVar);
        }
        b backgroundDelegate2 = getBackgroundDelegate();
        in.swiggy.android.widget.clustercard.di.a aVar2 = tVar.f45322d;
        View view = backgroundDelegate2.b;
        DlsTitleBar dlsTitleBar = backgroundDelegate2.f45282a;
        aVar2.getClass();
        try {
            k kVar = Result.b;
            if (aVar2 instanceof in.swiggy.android.dls.titleBar.state.b) {
                dlsTitleBar.setBackgroundColor(0);
                in.swiggy.android.widget.instamart.item.kit.marker.c.E(view, false);
            } else {
                if (!(aVar2 instanceof in.swiggy.android.dls.titleBar.state.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Context context2 = dlsTitleBar.getContext();
                context2.getClass();
                dlsTitleBar.setBackgroundColor(kotlin.jvm.internal.m.R(((in.swiggy.android.dls.titleBar.state.a) aVar2).b.getColorAttr(), context2, backgroundDelegate2.f45283c));
                in.swiggy.android.widget.instamart.item.kit.marker.c.E(backgroundDelegate2.b, ((in.swiggy.android.dls.titleBar.state.a) aVar2).f45297c.f45308a);
            }
            failure = Unit.f87273a;
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            dlsTitleBar.setBackgroundColor(0);
            in.swiggy.android.widget.instamart.item.kit.marker.c.E(view, false);
        }
        in.swiggy.android.dls.titleBar.delegate.a buttonDelegate = getButtonDelegate();
        bVar.getClass();
        in.swiggy.android.widget.instamart.item.kit.marker.c.E(buttonDelegate.f45281a, false);
        in.swiggy.android.dls.titleBar.state.k kVar3 = tVar.f45325g;
        FrameLayout frameLayout = (FrameLayout) getBinding().f45014g.b;
        int dimensionPixelSize = frameLayout.getContext().getResources().getDimensionPixelSize(kVar3.f45306a.getSpacingRes());
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.getMarginStart() != dimensionPixelSize) {
            marginLayoutParams.setMarginStart(dimensionPixelSize);
        }
        frameLayout.setLayoutParams(marginLayoutParams);
        FrameLayout frameLayout2 = (FrameLayout) getBinding().b.b;
        int dimensionPixelSize2 = frameLayout2.getContext().getResources().getDimensionPixelSize(kVar3.b.getSpacingRes());
        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (marginLayoutParams2.getMarginEnd() != dimensionPixelSize2) {
            marginLayoutParams2.setMarginEnd(dimensionPixelSize2);
        }
        frameLayout2.setLayoutParams(marginLayoutParams2);
        c iconDelegate4 = getIconDelegate();
        in.swiggy.android.widget.instamart.grid.di.a aVar3 = gVar.f45298a;
        TextAlignment textAlignment = rVar != null ? rVar.f45318i : null;
        in.swiggy.android.dls.titleBar.delegate.d dVar5 = iconDelegate4.b;
        in.swiggy.android.dls.titleBar.delegate.d dVar6 = iconDelegate4.f45285c;
        aVar3.getClass();
        bVar.getClass();
        if (textAlignment != TextAlignment.CENTER) {
            return;
        }
        boolean z = aVar3 instanceof p;
        if (z && (bVar instanceof in.swiggy.android.dls.titleBar.state.c)) {
            iconDelegate4.a(dVar6, ((p) aVar3).f45309a);
            dVar6.c();
        } else {
            if (z || !(bVar instanceof in.swiggy.android.dls.titleBar.state.d)) {
                return;
            }
            iconDelegate4.a(dVar5, ((in.swiggy.android.dls.titleBar.state.d) bVar).b);
            dVar5.c();
        }
    }

    public final void q(t tVar) {
        int iC;
        int iS;
        b0 b0Var = tVar.f45326h;
        in.swiggy.android.widget.clustercard.di.a aVar = tVar.f45322d;
        if (b0Var instanceof in.swiggy.android.dls.titleBar.state.l) {
            p(tVar);
            return;
        }
        d dVar = this.f45272c;
        float interpolation = ((androidx.interpolator.view.animation.b) dVar.b).getInterpolation(kotlin.ranges.r.c(dVar.f14077a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
        if (b0Var instanceof in.swiggy.android.dls.titleBar.state.m) {
            float interpolation2 = ((androidx.interpolator.view.animation.b) dVar.b).getInterpolation(kotlin.ranges.r.c(dVar.f14077a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            r rVarA = d.a(tVar.f45320a, interpolation2);
            r rVarA2 = d.a(tVar.b, interpolation2);
            g gVar = tVar.f45321c;
            ThemeType themeType = tVar.f45323e;
            in.swiggy.android.dls.a aVar2 = tVar.f45324f;
            in.swiggy.android.dls.titleBar.state.k kVar = tVar.f45325g;
            gVar.getClass();
            aVar.getClass();
            themeType.getClass();
            kVar.getClass();
            tVar = new t(rVarA, rVarA2, gVar, aVar, themeType, aVar2, kVar, b0Var);
        } else if (!(b0Var instanceof n) && !(b0Var instanceof in.swiggy.android.dls.titleBar.state.l)) {
            androidx.work.impl.model.p.j();
            return;
        }
        p(tVar);
        b0Var.getClass();
        boolean z = b0Var instanceof in.swiggy.android.dls.titleBar.state.m;
        if (z) {
            iC = (int) (kotlin.ranges.r.c(interpolation, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * 255.0f);
        } else {
            if (!(b0Var instanceof n) && !(b0Var instanceof in.swiggy.android.dls.titleBar.state.l)) {
                androidx.work.impl.model.p.j();
                return;
            }
            iC = 255;
        }
        Drawable background = getBackground();
        if (background != null) {
            background.setAlpha(iC);
        }
        Context context = getContext();
        context.getClass();
        aVar.getClass();
        if (aVar instanceof in.swiggy.android.dls.titleBar.state.b) {
            iS = 0;
        } else {
            if (!(aVar instanceof in.swiggy.android.dls.titleBar.state.a)) {
                androidx.work.impl.model.p.j();
                return;
            }
            iS = kotlin.jvm.internal.m.S(context, ((in.swiggy.android.dls.titleBar.state.a) aVar).b.getColorAttr());
        }
        if (z) {
            iS = androidx.core.graphics.b.e(iS, iC);
        } else if (!(b0Var instanceof n) && !(b0Var instanceof in.swiggy.android.dls.titleBar.state.l)) {
            androidx.work.impl.model.p.j();
            return;
        }
        Function1 function1 = this.b;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(iS));
        }
    }

    public final void setOnBackgroundColorChangedListener(Function1<? super Integer, Unit> function1) {
        this.b = function1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    public final void setTitleBarState(@NotNull t tVar) {
        StringBuilder sb;
        String str;
        CharSequence charSequence;
        String str2;
        String str3;
        String str4;
        tVar.getClass();
        this.f45271a = tVar;
        q(tVar);
        this.f45274e.getClass();
        in.swiggy.android.dls.a aVar = tVar.f45324f;
        r rVar = tVar.b;
        r rVar2 = tVar.f45320a;
        if (aVar == null || (charSequence = aVar.f43904a) == null) {
            sb = new StringBuilder();
            if (rVar2 != null && (str4 = rVar2.f45311a) != null) {
                sb.append(str4);
            }
            if (rVar2 != null) {
                str = rVar2.f45311a;
            } else {
                str = null;
            }
            if (str != null) {
                if (rVar != null) {
                    str3 = rVar.f45311a;
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    sb.append(", ");
                }
            }
            if (rVar != null && (str2 = rVar.f45311a) != null) {
                sb.append(str2);
            }
            String string = sb.toString();
            charSequence = string.length() > 0 ? string : null;
        } else {
            if (StringsKt.T(charSequence)) {
                charSequence = null;
            }
            if (charSequence == null) {
                sb = new StringBuilder();
                if (rVar2 != null) {
                    sb.append(str4);
                }
                if (rVar2 != null) {
                    str = rVar2.f45311a;
                } else {
                    str = null;
                }
                if (str != null) {
                    if (rVar != null) {
                        str3 = rVar.f45311a;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        sb.append(", ");
                    }
                }
                if (rVar != null) {
                    sb.append(str2);
                }
                String string2 = sb.toString();
                charSequence = string2.length() > 0 ? string2 : null;
            }
        }
        setContentDescription(charSequence);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ DlsTitleBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsTitleBar(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
