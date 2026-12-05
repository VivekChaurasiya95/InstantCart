package in.swiggy.android.menupage.widgetviewmodel;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart_tooltip_kit.g0;
import in.swiggy.android.instamart_tooltip_kit.h0;
import in.swiggy.android.instamart_tooltip_kit.l0;
import in.swiggy.android.instamart_tooltip_kit.o1;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.widgetviewmodel.MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1", f = "MenuFilterBadgeViewModelV5.kt", l = {171}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56967a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f56968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f56969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1(kotlin.coroutines.d dVar, k kVar) {
        super(2, dVar);
        this.f56968c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1 menuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1 = new MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1(dVar, this.f56968c);
        menuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1.b = obj;
        return menuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFilterBadgeViewModelV5$checkForMenuSearchTooltip$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        ImageTooltipConfig imageTooltipConfig;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56967a;
        ToolTipTargetData toolTipTargetData = null;
        k kVar = this.f56968c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String value = kVar.Z3().getValue("android_menu_search_tooltip_asset_id");
            if (value == null) {
                value = "";
            }
            if (StringsKt.T(value)) {
                value = "menu/search/finalandroidpp";
            }
            String strB = in.swiggy.android.commonsui.utils.dls.j.b(kVar.X3(), false, null, null, false, false, 511).b(0, 0, value);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            Set<String> stringSet = kVar.e4().getStringSet("prefetched_menu_search_tooltip_asset_urls", null);
            if (stringSet == null) {
                stringSet = EmptySet.f87282a;
            }
            boolean zContains = CollectionsKt.E0(stringSet).contains(strB);
            if (u.b(CKToolTipType.MENU_SEARCH) && !u.f54445e) {
                SharedPreferences sharedPreferencesE4 = kVar.e4();
                IFeatureFlags iFeatureFlagsZ3 = kVar.Z3();
                List listC = z.c(ToolTipType.MENU_SEARCH);
                Boolean bool = o1.f54402a;
                if (o1.b(listC, sharedPreferencesE4, iFeatureFlagsZ3, null) != null && zContains) {
                    this.b = null;
                    this.f56969d = value;
                    this.f56967a = 1;
                    if (kotlinx.coroutines.n.l(200L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str = value;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str2 = this.f56969d;
        kotlin.l.b(obj);
        str = str2;
        WeakReference weakReference = kVar.U;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && !u.f54446f) {
            l0 l0Var = (l0) kVar.W.getF87262a();
            List<in.swiggy.dls.im.componentkit.items.tooltip.e> listC2 = z.c(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MENU_SEARCH, new j(view, 0)));
            List list = l0Var.f54379h;
            listC2.getClass();
            str.getClass();
            in.swiggy.android.mvvm.services.k kVar2 = l0Var.b;
            SharedPreferences sharedPreferences = l0Var.f54375d;
            in.swiggy.android.instamart_tooltip_kit.z zVar = new in.swiggy.android.instamart_tooltip_kit.z(str, kVar2, sharedPreferences, l0Var.f54376e, 1);
            for (in.swiggy.dls.im.componentkit.items.tooltip.e eVar : listC2) {
                CKToolTipType cKToolTipType = eVar.f84155a;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
                if (u.b(cKToolTipType)) {
                    ToolTipType toolTipTypeC = in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType);
                    AnalyticsData analyticsData = new AnalyticsData(l0Var.f54373a, "-", "-", "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null);
                    CKToolTipType cKToolTipType2 = eVar.f84155a;
                    cKToolTipType2.getClass();
                    if (g0.f54355a[cKToolTipType2.ordinal()] == 1) {
                        float fFloatValue = ((Number) zVar.b.getF87262a()).floatValue();
                        float fFloatValue2 = ((Number) zVar.f54472c.getF87262a()).floatValue();
                        float fS = zVar.f54471a.s(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                        imageTooltipConfig = new ImageTooltipConfig(fFloatValue, fFloatValue2, zVar.f54473d, true, new CornerRadius(Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS)), null, Integer.valueOf(Color.parseColor("#E8DDF4")), Integer.valueOf(Color.parseColor("#02060C26")), 32);
                    } else {
                        imageTooltipConfig = null;
                    }
                    ToolTipTargetData toolTipTargetData2 = new ToolTipTargetData(toolTipTypeC, "menuSearchId", "", imageTooltipConfig, null, null, analyticsData, null, false, 304);
                    toolTipTargetData2.e((View) eVar.f84157d.invoke());
                    list.add(toolTipTargetData2);
                }
            }
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = u.f54442a;
            ToolTipTargetData toolTipTargetDataM = u.m(list, sharedPreferences, l0Var.f54374c);
            if (toolTipTargetDataM != null) {
                View viewA = toolTipTargetDataM.a();
                if (viewA != null) {
                    u.a(viewA);
                }
                ((MenuFilterBadgeViewModelV5$menuSearchTooltipDelegate$2$1) l0Var.f54377f).invoke(new h0(toolTipTargetDataM));
                toolTipTargetData = toolTipTargetDataM;
            }
            l0Var.f54380i = toolTipTargetData;
        }
        return Unit.f87273a;
    }
}
