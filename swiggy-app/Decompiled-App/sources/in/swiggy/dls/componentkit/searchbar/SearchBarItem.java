package in.swiggy.dls.componentkit.searchbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.dls.componentkit.databinding.g2;
import in.swiggy.dls.componentkit.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0014\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lin/swiggy/dls/componentkit/searchbar/SearchBarItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/searchbar/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isGourmet", "", "setGourmetDarkMode", "(Z)V", "getDataModel", "()Lin/swiggy/dls/componentkit/searchbar/a;", "visibility", "setToggleWishlist", "(Ljava/lang/Boolean;)V", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/searchbar/a;)V", "", "getSearchBarYAxis", "()I", "", "h", "Lkotlin/Lazy;", "getStrokeWidth", "()F", "strokeWidth", "i", "getSearchBarHeight", "searchBarHeight", "Landroidx/constraintlayout/widget/Group;", "getEndActionVisibility", "()Landroidx/constraintlayout/widget/Group;", "endActionVisibility", "Lin/swiggy/android/dls/icon/DlsIcon;", "getVoiceSearchIv", "()Lin/swiggy/android/dls/icon/DlsIcon;", "voiceSearchIv", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchBarItem extends ConstraintLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f81979j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2 f81980a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f81981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f81982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f81983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f81984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f81985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy strokeWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Lazy searchBarHeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, SearchBarItem$binding$1.b);
        aVarO.getClass();
        g2 g2Var = (g2) aVarO;
        this.f81980a = g2Var;
        this.f81985g = m.T(context, in.swiggy.android.dls.f.cornerRadiusS);
        final int i2 = 0;
        this.strokeWidth = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.componentkit.searchbar.b
            public final /* synthetic */ SearchBarItem b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float dimensionPixelSize;
                int i3 = i2;
                SearchBarItem searchBarItem = this.b;
                switch (i3) {
                    case 0:
                        int i4 = SearchBarItem.f81979j;
                        dimensionPixelSize = searchBarItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_search_bar_stroke_width);
                        break;
                    default:
                        int i5 = SearchBarItem.f81979j;
                        dimensionPixelSize = searchBarItem.getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_search_bar_height);
                        break;
                }
                return Float.valueOf(dimensionPixelSize);
            }
        });
        final int i3 = 1;
        this.searchBarHeight = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.dls.componentkit.searchbar.b
            public final /* synthetic */ SearchBarItem b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float dimensionPixelSize;
                int i4 = i3;
                SearchBarItem searchBarItem = this.b;
                switch (i4) {
                    case 0:
                        int i5 = SearchBarItem.f81979j;
                        dimensionPixelSize = searchBarItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_search_bar_stroke_width);
                        break;
                    default:
                        int i6 = SearchBarItem.f81979j;
                        dimensionPixelSize = searchBarItem.getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_search_bar_height);
                        break;
                }
                return Float.valueOf(dimensionPixelSize);
            }
        });
        g2Var.f80489a.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.searchbar.c
            public final /* synthetic */ SearchBarItem b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                SearchBarItem searchBarItem = this.b;
                switch (i4) {
                    case 0:
                        SearchBarItem.l(searchBarItem);
                        break;
                    default:
                        int i5 = SearchBarItem.f81979j;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(searchBarItem, Haptic.Weak);
                        Function0 function0 = searchBarItem.f81984f;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                }
            }
        });
        g2Var.b.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.searchbar.c
            public final /* synthetic */ SearchBarItem b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                SearchBarItem searchBarItem = this.b;
                switch (i4) {
                    case 0:
                        SearchBarItem.l(searchBarItem);
                        break;
                    default:
                        int i5 = SearchBarItem.f81979j;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(searchBarItem, Haptic.Weak);
                        Function0 function0 = searchBarItem.f81984f;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                }
            }
        });
        setWillNotDraw(false);
    }

    private final Group getEndActionVisibility() {
        return this.f81980a.f80496i;
    }

    private final float getSearchBarHeight() {
        return ((Number) this.searchBarHeight.getF87262a()).floatValue();
    }

    private final int getSearchBarYAxis() {
        int[] iArr = new int[2];
        this.f81980a.f80489a.getLocationOnScreen(iArr);
        return iArr[1];
    }

    private final float getStrokeWidth() {
        return ((Number) this.strokeWidth.getF87262a()).floatValue();
    }

    private final DlsIcon getVoiceSearchIv() {
        return this.f81980a.f80495h;
    }

    public static void l(SearchBarItem searchBarItem) {
        in.swiggy.android.widget.grid.meals.view.di.a.C(searchBarItem, Haptic.Strong);
        Function1 function1 = searchBarItem.f81983e;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(searchBarItem.getSearchBarYAxis()));
        }
        Function0 function0 = searchBarItem.f81982d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static Unit m(SearchBarItem searchBarItem) {
        searchBarItem.p(false);
        searchBarItem.getVoiceSearchIv().setIcon(Icon.GENERIC_BOLT_20_DP);
        searchBarItem.getVoiceSearchIv().setIconTint(IconColor.TEXT_COLOR_LOW_EMPHASIS);
        return Unit.f87273a;
    }

    public final void n(int i2, int i3, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(this.f81985g);
        if (z) {
            gradientDrawable.setStroke((int) getStrokeWidth(), i3);
        }
        setBackground(gradientDrawable);
    }

    public final void o(boolean z) {
        g2 g2Var = this.f81980a;
        if (z) {
            g2Var.f80491d.setVisibility(0);
            g2Var.f80490c.setVisibility(8);
        } else {
            g2Var.f80491d.setVisibility(8);
            g2Var.f80490c.setVisibility(0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        a aVar;
        super.onMeasure(i2, i3);
        if (getLayoutParams().height == 0) {
            getLayoutParams().height = (int) getSearchBarHeight();
            return;
        }
        a aVar2 = this.b;
        if ((aVar2 == null || aVar2.e() != 0) && (aVar = this.b) != null) {
            getLayoutParams().height = getResources().getDimensionPixelSize(aVar.e());
        }
    }

    public final void p(boolean z) {
        g2 g2Var = this.f81980a;
        g2Var.f80494g.setVisibility(z ? 0 : 8);
        g2Var.f80495h.setVisibility(z ? 8 : 0);
    }

    public final void q(boolean z) {
        int color;
        boolean z2 = true;
        if (z) {
            Context context = getContext();
            context.getClass();
            int iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBackgroundPrimary);
            Context context2 = getContext();
            context2.getClass();
            int iG1 = in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorBorderSecondary);
            a aVar = this.b;
            n(iG0, iG1, aVar != null ? aVar.j() : true);
            return;
        }
        a aVar2 = this.b;
        boolean zE = Intrinsics.e(aVar2 != null ? aVar2.b() : null, "Dineout");
        if (zE) {
            Context context3 = getContext();
            context3.getClass();
            color = in.swiggy.android.feature.logout.a.g0(context3, in.swiggy.android.dls.f.colorBorderTertiary);
        } else {
            color = getContext().getColor(in.swiggy.dls.componentkit.d.dls_ck_transparent);
        }
        Context context4 = getContext();
        context4.getClass();
        int iG2 = in.swiggy.android.feature.logout.a.g0(context4, in.swiggy.android.dls.f.colorBackgroundSecondary);
        a aVar3 = this.b;
        if (!(aVar3 != null ? aVar3.j() : true) && !zE) {
            z2 = false;
        }
        n(iG2, color, z2);
    }

    public void setDataModel(@NotNull a model) {
        Function0 function0Z;
        model.getClass();
        this.b = model;
        Context context = getContext();
        context.getClass();
        int iG0 = in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorBackgroundPrimary);
        Context context2 = getContext();
        context2.getClass();
        n(iG0, in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorBorderSecondary), model.j());
        in.swiggy.android.discovery.b bVarK = model.k();
        setPadding(getResources().getDimensionPixelSize(h.spacing_medium), 0, (bVarK instanceof g ? (g) bVarK : null) != null ? 0 : getResources().getDimensionPixelSize(h.spacing_x_small), 0);
        a aVar = this.b;
        String str = aVar != null ? aVar.c().f43904a : null;
        a aVar2 = this.b;
        in.swiggy.android.discovery.b.O(this, aVar2 != null ? aVar2.c().b : null, null, null, str, Button.class.getName(), 30);
        a aVar3 = this.b;
        in.swiggy.android.discovery.b bVarK2 = aVar3 != null ? aVar3.k() : null;
        g gVar = bVarK2 instanceof g ? (g) bVarK2 : null;
        g2 g2Var = this.f81980a;
        if (gVar != null) {
            in.swiggy.android.dls.a aVarA0 = gVar.a0();
            in.swiggy.android.discovery.b.O(g2Var.f80495h, aVarA0.b, null, null, aVarA0.f43904a, Button.class.getName(), 30);
        }
        g2Var.f80492e.setDataModel(model.g());
        in.swiggy.android.discovery.b bVarK3 = model.k();
        boolean z = bVarK3 instanceof g;
        getEndActionVisibility().setVisibility(z ? 0 : 8);
        g gVar2 = z ? (g) bVarK3 : null;
        if (gVar2 != null && (function0Z = gVar2.Z()) != null) {
            this.f81984f = function0Z;
        }
        this.f81982d = model.d();
        this.f81983e = model.f();
        in.swiggy.android.feature.fingerprint.e eVarH = model.h();
        if (eVarH instanceof e) {
            p(true);
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
            in.swiggy.android.dodineoutwidgets.di.a.F(g2Var.f80494g, ((e) eVarH).z0(), dimensionPixelSize, dimensionPixelSize, new in.swiggy.android.widget_item_textbanner.c(this, 9));
        } else {
            p(false);
        }
        if (Intrinsics.e(model.b(), "Dineout")) {
            g2Var.f80492e.setContentDescription(getContext().getString(l.dls_ck_search_bar_dineout_content_desc));
        } else {
            g2Var.f80492e.setContentDescription(getContext().getString(l.dls_ck_search_bar_content_desc));
        }
        if (this.f81981c) {
            getVoiceSearchIv().setImageTintList(ColorStateList.valueOf(Color.parseColor("#FDD06D")));
        }
    }

    public final void setGourmetDarkMode(boolean isGourmet) {
        this.f81981c = isGourmet;
        if (isGourmet) {
            getVoiceSearchIv().setImageTintList(ColorStateList.valueOf(Color.parseColor("#FDD06D")));
        }
    }

    public final void setToggleWishlist(Boolean visibility) {
        int i2 = 0;
        boolean zBooleanValue = visibility != null ? visibility.booleanValue() : false;
        a aVar = this.b;
        if (Intrinsics.e(aVar != null ? aVar.b() : null, "Instamart")) {
            Group endActionVisibility = getEndActionVisibility();
            a aVar2 = this.b;
            if ((aVar2 == null || aVar2.i()) && zBooleanValue) {
                i2 = 8;
            }
            endActionVisibility.setVisibility(i2);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m408getDataModel() {
        return this.b;
    }
}
