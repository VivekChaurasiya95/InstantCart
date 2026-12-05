package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class ig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f35070a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f35071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f35072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dagger.g9 f35073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f35075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart_tooltip_kit.e1 f35076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f35077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f35078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f35079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f35080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35081m;
    public boolean n;
    public String o;
    public long p;
    public volatile boolean q;
    public in.swiggy.android.widget.compose.kit.c r;
    public Long s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final dg y;
    public final Lazy z;

    /* JADX WARN: Type inference failed for: r1v4, types: [in.swiggy.android.compose.screen.host.dg] */
    public ig(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.dagger.g9 g9Var, boolean z, Function1 function1) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        jVar.getClass();
        g9Var.getClass();
        this.f35070a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f35071c = kVar;
        this.f35072d = jVar;
        this.f35073e = g9Var;
        this.f35074f = z;
        this.f35075g = function1;
        this.f35076h = new in.swiggy.android.instamart_tooltip_kit.e1(sharedPreferences, iFeatureFlags);
        this.f35077i = new LinkedHashMap();
        this.f35078j = new LinkedHashMap();
        this.f35079k = new LinkedHashMap();
        this.y = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: in.swiggy.android.compose.screen.host.dg
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z2) {
                ig igVar;
                View view;
                if (!z2 || (view = (igVar = this.f34833a).f35080l) == null) {
                    return;
                }
                view.post(new cg(igVar, 1));
            }
        };
        this.z = LazyKt.lazy(new i2(this, 8));
    }

    public static void a(ig igVar) {
        in.swiggy.android.widget.compose.kit.c cVar;
        LabelViewAttributes labelViewAttributesC;
        SharedPreferences sharedPreferences = igVar.f35070a;
        IFeatureFlags iFeatureFlags = igVar.b;
        View view = igVar.f35080l;
        if (view == null || (cVar = igVar.r) == null || !igVar.x || igVar.u || !view.isShown() || !view.hasWindowFocus() || igVar.f35081m || !igVar.v || igVar.w) {
            return;
        }
        Long l2 = igVar.s;
        long j2 = igVar.p;
        if (l2 != null && l2.longValue() == j2) {
            if (!igVar.t) {
                in.swiggy.dls.im.componentkit.utils.f.a(sharedPreferences);
                igVar.t = true;
            }
            Boolean bool = in.swiggy.android.instamart_tooltip_kit.o1.f54402a;
            ToolTipType toolTipType = ToolTipType.MENU_CART_FTUE;
            if (in.swiggy.android.instamart_tooltip_kit.o1.f(igVar.f35070a, iFeatureFlags, toolTipType, null) && (labelViewAttributesC = igVar.c(cVar)) != null) {
                String value = iFeatureFlags.getValue("android_menu_cart_ftue_asset_id");
                if (value == null) {
                    value = "";
                }
                if (StringsKt.T(value)) {
                    value = "MRO/Tooltip5.png";
                }
                Resources resources = view.getResources();
                resources.getClass();
                ImageTooltipConfig imageTooltipConfigN = new androidx.constraintlayout.core.motion.utils.f(value, resources, igVar.f35072d).n(toolTipType);
                if (imageTooltipConfigN == null) {
                    return;
                }
                ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, "menu_cart_ftue_tooltip_manager", "", imageTooltipConfigN, new lc(11, igVar, labelViewAttributesC), null, new AnalyticsData("menu", "", "{}", "impression-cart-compare-ftue", null, 9999, null, null, 208, null), null, false, 416);
                toolTipTargetData.e(view);
                if (igVar.f35073e.a(toolTipTargetData, new MenuTooltipCoordinator$showCartFtueIfEligible$1(0, igVar, ig.class, "onTooltipDismissed", "onTooltipDismissed()V", 0))) {
                    igVar.f35081m = true;
                    igVar.n = true;
                    igVar.u = true;
                    igVar.f35075g.invoke(Boolean.TRUE);
                    in.swiggy.android.instamart_tooltip_kit.o1.d(toolTipType, sharedPreferences, null);
                }
            }
        }
    }

    public static final void b(ig igVar) {
        boolean z = igVar.n;
        igVar.f35081m = false;
        igVar.n = false;
        igVar.o = null;
        if (z) {
            igVar.f35075g.invoke(Boolean.FALSE);
        }
    }

    public final LabelViewAttributes c(in.swiggy.android.widget.compose.kit.c cVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        View view = this.f35080l;
        if (view == null || cVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int width = view.getWidth() + iArr[0];
        int height = view.getHeight() + iArr[1];
        int i7 = cVar.f69856c;
        if (i7 <= 0 || (i2 = cVar.f69857d) <= 0 || (i3 = cVar.f69855a) < (i4 = iArr[0]) || (i5 = cVar.b) < (i6 = iArr[1]) || i3 + i7 > width || i5 + i2 > height) {
            return null;
        }
        return new LabelViewAttributes((i3 + iArr2[0]) - i4, (i5 + iArr2[1]) - i6, i7, i2);
    }

    public final LabelViewAttributes d(String str) {
        char c2;
        LabelViewAttributes labelViewAttributes;
        Object objInvoke;
        int i2;
        int i3;
        View view = this.f35080l;
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        char c3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int width = view.getWidth() + i4;
        int height = view.getHeight() + i5;
        kotlin.sequences.u uVarL = kotlin.sequences.s.l(new kotlin.sequences.g(kotlin.sequences.s.f(kotlin.collections.r0.t(this.f35077i), new s3(str, 16)), new e4(2)), new le(7));
        Iterator it = uVarL.f87531a.iterator();
        while (true) {
            if (!it.hasNext()) {
                c2 = c3;
                labelViewAttributes = null;
                objInvoke = null;
                break;
            }
            objInvoke = uVarL.b.invoke(it.next());
            in.swiggy.android.widget.menu.filter.badge.compose.kit.a aVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.a) objInvoke;
            int i6 = aVar.f75246c;
            if (i6 > 0 && (i2 = aVar.f75247d) > 0) {
                labelViewAttributes = null;
                int i7 = aVar.f75245a;
                if (i7 >= i4 && (i3 = aVar.b) >= i5) {
                    c2 = c3;
                    if (i7 + i6 <= width && i3 + i2 <= height && g(i7, i3, i6, i2)) {
                        break;
                    }
                } else {
                    c2 = c3;
                }
            } else {
                c2 = c3;
            }
            c3 = c2;
        }
        in.swiggy.android.widget.menu.filter.badge.compose.kit.a aVar2 = (in.swiggy.android.widget.menu.filter.badge.compose.kit.a) objInvoke;
        return aVar2 == null ? labelViewAttributes : new LabelViewAttributes((aVar2.f75245a + iArr2[c2]) - iArr[c2], (aVar2.b + iArr2[1]) - iArr[1], aVar2.f75246c, aVar2.f75247d);
    }

    public final LabelViewAttributes e(String str) {
        in.swiggy.android.widget.compose.kit.c cVar;
        in.swiggy.android.widget.dish.compose.kit.s0 s0Var = (in.swiggy.android.widget.dish.compose.kit.s0) this.f35078j.get(str);
        if (s0Var == null || (cVar = s0Var.f70955c) == null) {
            return null;
        }
        int i2 = cVar.f69855a;
        int i3 = cVar.b;
        int i4 = cVar.f69856c;
        int i5 = cVar.f69857d;
        View view = this.f35080l;
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i6 = iArr[0];
        int i7 = iArr[1];
        int width = view.getWidth() + i6;
        int height = view.getHeight() + i7;
        if (i4 <= 0 || i5 <= 0 || i2 < i6 || i3 < i7 || i2 + i4 > width || i3 + i5 > height || !g(i2, i3, i4, i5)) {
            return null;
        }
        return new LabelViewAttributes((i2 + iArr2[0]) - iArr[0], (i3 + iArr2[1]) - iArr[1], i4, i5);
    }

    public final void f() {
        if (this.f35081m) {
            boolean z = this.n;
            this.f35081m = false;
            this.n = false;
            this.o = null;
            if (z) {
                this.f35075g.invoke(Boolean.FALSE);
            }
            Fragment fragmentFindFragmentByTag = this.f35073e.f39679a.getSupportFragmentManager().findFragmentByTag(TooltipHighlightFragment.C0);
            TooltipHighlightFragment tooltipHighlightFragment = fragmentFindFragmentByTag instanceof TooltipHighlightFragment ? (TooltipHighlightFragment) fragmentFindFragmentByTag : null;
            if (tooltipHighlightFragment != null) {
                tooltipHighlightFragment.dismissAllowingStateLoss();
            }
        }
    }

    public final boolean g(int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = i4 + i2;
        int i8 = i5 + i3;
        Collection<in.swiggy.android.widget.compose.kit.c> collectionValues = this.f35079k.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return true;
        }
        for (in.swiggy.android.widget.compose.kit.c cVar : collectionValues) {
            int i9 = cVar.f69856c;
            if (i9 > 0 && (i6 = cVar.f69857d) > 0) {
                int i10 = cVar.f69855a;
                if (i2 < i9 + i10 && i7 > i10) {
                    int i11 = cVar.b;
                    if (i3 < i6 + i11 && i8 > i11) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
