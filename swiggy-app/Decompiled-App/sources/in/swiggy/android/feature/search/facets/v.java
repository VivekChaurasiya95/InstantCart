package in.swiggy.android.feature.search.facets;

import android.content.SharedPreferences;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamart_tooltip_kit.o1;
import in.swiggy.android.instamart_tooltip_kit.t0;
import in.swiggy.android.instamart_tooltip_kit.x0;
import in.swiggy.android.instamart_tooltip_kit.z;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f50382a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f50383c;

    public v(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.j jVar) {
        iFeatureFlags.getClass();
        this.f50382a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f50383c = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:97:0x0215  */
    public final Object a(List list, int i2, x0 x0Var, Function2 function2, ContinuationImpl continuationImpl) {
        SearchFilterTooltipUseCase$tryShowTooltip$1 searchFilterTooltipUseCase$tryShowTooltip$1;
        int i3;
        int i4;
        x0 x0Var2;
        Function2 function3;
        int i5;
        in.swiggy.android.tejas.feature.listing.facets.model.g gVar;
        boolean z;
        int i6;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        int i7;
        in.swiggy.android.tejas.feature.listing.facets.model.j jVarB;
        String strD;
        x0 x0Var3;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar2;
        View view;
        String strJ;
        ArrayList arrayList;
        z zVar;
        ToolTipTargetData toolTipTargetDataM;
        View viewA;
        CKToolTipType cKToolTipType;
        AnalyticsData analyticsData;
        String value;
        String strC;
        if (continuationImpl instanceof SearchFilterTooltipUseCase$tryShowTooltip$1) {
            searchFilterTooltipUseCase$tryShowTooltip$1 = (SearchFilterTooltipUseCase$tryShowTooltip$1) continuationImpl;
            int i8 = searchFilterTooltipUseCase$tryShowTooltip$1.f50283k;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                searchFilterTooltipUseCase$tryShowTooltip$1.f50283k = i8 - Integer.MIN_VALUE;
            } else {
                searchFilterTooltipUseCase$tryShowTooltip$1 = new SearchFilterTooltipUseCase$tryShowTooltip$1(this, continuationImpl);
            }
        } else {
            searchFilterTooltipUseCase$tryShowTooltip$1 = new SearchFilterTooltipUseCase$tryShowTooltip$1(this, continuationImpl);
        }
        Object objInvoke = searchFilterTooltipUseCase$tryShowTooltip$1.f50281i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = searchFilterTooltipUseCase$tryShowTooltip$1.f50283k;
        String str = "";
        ToolTipTargetData toolTipTargetData = null;
        if (i9 != 0) {
            if (i9 == 1) {
                int i10 = searchFilterTooltipUseCase$tryShowTooltip$1.f50279g;
                int i11 = searchFilterTooltipUseCase$tryShowTooltip$1.f50278f;
                z = searchFilterTooltipUseCase$tryShowTooltip$1.f50280h;
                i6 = searchFilterTooltipUseCase$tryShowTooltip$1.f50277e;
                in.swiggy.android.tejas.feature.listing.facets.model.g gVar2 = searchFilterTooltipUseCase$tryShowTooltip$1.f50276d;
                eVar = searchFilterTooltipUseCase$tryShowTooltip$1.f50275c;
                function3 = (Function2) searchFilterTooltipUseCase$tryShowTooltip$1.b;
                x0 x0Var4 = searchFilterTooltipUseCase$tryShowTooltip$1.f50274a;
                kotlin.l.b(objInvoke);
                i7 = i11;
                i5 = i10;
                gVar = gVar2;
                x0Var2 = x0Var4;
            } else {
                if (i9 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gVar = searchFilterTooltipUseCase$tryShowTooltip$1.f50276d;
                eVar2 = searchFilterTooltipUseCase$tryShowTooltip$1.f50275c;
                x0Var3 = searchFilterTooltipUseCase$tryShowTooltip$1.f50274a;
                kotlin.l.b(objInvoke);
            }
            view = (View) objInvoke;
            if (view != null && !in.swiggy.android.instamart_tooltip_kit.u.f54446f) {
                List<in.swiggy.dls.im.componentkit.items.tooltip.e> listC = kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.SRP_FILTER, new j(view, 2)));
                strJ = eVar2.j();
                if (gVar != null && (strC = gVar.c()) != null) {
                    str = strC;
                }
                arrayList = x0Var3.f54466i;
                listC.getClass();
                strJ.getClass();
                in.swiggy.android.mvvm.services.k kVar = x0Var3.b;
                SharedPreferences sharedPreferences = x0Var3.f54461d;
                zVar = new z(str, kVar, sharedPreferences, x0Var3.f54462e, 0);
                for (in.swiggy.dls.im.componentkit.items.tooltip.e eVar3 : listC) {
                    cKToolTipType = eVar3.f84155a;
                    arrayList.clear();
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    if (in.swiggy.android.instamart_tooltip_kit.u.b(cKToolTipType)) {
                        ToolTipType toolTipTypeC = in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType);
                        String str2 = x0Var3.f54459a;
                        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                        Map mapB = o0.b(new Pair("filter_id", o6.o(strJ)));
                        rVar.getClass();
                        z1 z1Var = z1.f88597a;
                        String strD2 = rVar.d(new r0(z1Var, z1Var), mapB);
                        analyticsData = x0Var3.f54463f;
                        if (analyticsData != null || (value = analyticsData.getValue()) == null) {
                            value = "-";
                        }
                        ToolTipTargetData toolTipTargetData2 = new ToolTipTargetData(toolTipTypeC, strJ, "", zVar.a(eVar3.f84155a), null, null, new AnalyticsData(str2, value, strD2, "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null), null, false, 304);
                        toolTipTargetData2.e((View) eVar3.f84157d.invoke());
                        arrayList.add(toolTipTargetData2);
                    }
                }
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                toolTipTargetDataM = in.swiggy.android.instamart_tooltip_kit.u.m(arrayList, sharedPreferences, x0Var3.f54460c);
                if (toolTipTargetDataM != null) {
                    viewA = toolTipTargetDataM.a();
                    if (viewA != null) {
                        in.swiggy.android.instamart_tooltip_kit.u.a(viewA);
                    }
                    ((CardFacetViewModel$filterDelegateViewModel$2$1) x0Var3.f54464g).invoke(new t0(toolTipTargetDataM));
                    toolTipTargetData = toolTipTargetDataM;
                }
                x0Var3.f54467j = toolTipTargetData;
            }
            return Unit.f87273a;
        }
        kotlin.l.b(objInvoke);
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.e) CollectionsKt.W(i2, list);
        if (eVar4 == null) {
            return Unit.f87273a;
        }
        if (i2 == -1) {
            return Unit.f87273a;
        }
        in.swiggy.android.tejas.feature.listing.facets.model.g gVarG = eVar4.g();
        String strJ2 = eVar4.j();
        int i12 = (gVarG == null || (strD = gVarG.d()) == null) ? 0 : Integer.parseInt(strD);
        String strK = w.k("srp_filter_tooltip_frequency_threshold_", strJ2);
        SharedPreferences sharedPreferences2 = this.f50382a;
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        editorEdit.putInt(strK, i12);
        editorEdit.apply();
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.f50383c, false, null, null, false, false, 511);
        String strC2 = gVarG != null ? gVarG.c() : null;
        if (strC2 == null) {
            strC2 = "";
        }
        String strB = aVarB.b(0, 0, strC2);
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        Set<String> stringSet = sharedPreferences2.getStringSet("prefetched_search_tooltip_asset_urls", null);
        if (stringSet == null) {
            stringSet = EmptySet.f87282a;
        }
        boolean zContains = CollectionsKt.E0(stringSet).contains(strB);
        if (!com.google.android.play.core.appupdate.b.v0(gVarG != null ? gVarG.c() : null)) {
            i3 = 0;
        } else if (Intrinsics.e((gVarG == null || (jVarB = gVarG.b()) == null) ? null : jVarB.a(), Boolean.TRUE)) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (!in.swiggy.android.instamart_tooltip_kit.u.b(CKToolTipType.SRP_FILTER) || in.swiggy.android.instamart_tooltip_kit.u.f54445e) {
            i4 = 0;
        } else {
            String strJ3 = eVar4.j();
            IFeatureFlags iFeatureFlags = this.b;
            iFeatureFlags.getClass();
            strJ3.getClass();
            List listC2 = kotlin.collections.z.c(ToolTipType.SRP_FILTER);
            Boolean bool = o1.f54402a;
            if (o1.b(listC2, sharedPreferences2, iFeatureFlags, strJ3) != null) {
                i4 = 1;
            } else {
                i4 = 0;
            }
        }
        if (i3 == 0 || i4 == 0 || !zContains || in.swiggy.android.instamart_tooltip_kit.u.f54448h) {
            return Unit.f87273a;
        }
        x0Var2 = x0Var;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50274a = x0Var2;
        function3 = function2;
        searchFilterTooltipUseCase$tryShowTooltip$1.b = function3;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50275c = eVar4;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50276d = gVarG;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50277e = i2;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50280h = zContains;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50278f = i3;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50279g = i4;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50283k = 1;
        if (kotlinx.coroutines.n.l(500L, searchFilterTooltipUseCase$tryShowTooltip$1) != coroutineSingletons) {
            i5 = i4;
            gVar = gVarG;
            z = zContains;
            i6 = i2;
            int i13 = i3;
            eVar = eVar4;
            i7 = i13;
        }
        return coroutineSingletons;
        in.swiggy.android.instamart_tooltip_kit.u.f54448h = true;
        Integer num = new Integer(i6 + 1);
        searchFilterTooltipUseCase$tryShowTooltip$1.f50274a = x0Var2;
        searchFilterTooltipUseCase$tryShowTooltip$1.b = null;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50275c = eVar;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50276d = gVar;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50277e = i6;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50280h = z;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50278f = i7;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50279g = i5;
        searchFilterTooltipUseCase$tryShowTooltip$1.f50283k = 2;
        objInvoke = function3.invoke(num, searchFilterTooltipUseCase$tryShowTooltip$1);
        if (objInvoke != coroutineSingletons) {
            x0Var3 = x0Var2;
            eVar2 = eVar;
            view = (View) objInvoke;
            if (view != null) {
                List<in.swiggy.dls.im.componentkit.items.tooltip.e> listC3 = kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.SRP_FILTER, new j(view, 2)));
                strJ = eVar2.j();
                if (gVar != null) {
                    str = strC;
                }
                arrayList = x0Var3.f54466i;
                listC3.getClass();
                strJ.getClass();
                in.swiggy.android.mvvm.services.k kVar2 = x0Var3.b;
                SharedPreferences sharedPreferences3 = x0Var3.f54461d;
                zVar = new z(str, kVar2, sharedPreferences3, x0Var3.f54462e, 0);
                while (r2.hasNext()) {
                    cKToolTipType = eVar3.f84155a;
                    arrayList.clear();
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    if (in.swiggy.android.instamart_tooltip_kit.u.b(cKToolTipType)) {
                        ToolTipType toolTipTypeC2 = in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType);
                        String str3 = x0Var3.f54459a;
                        kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                        Map mapB2 = o0.b(new Pair("filter_id", o6.o(strJ)));
                        rVar2.getClass();
                        z1 z1Var2 = z1.f88597a;
                        String strD3 = rVar2.d(new r0(z1Var2, z1Var2), mapB2);
                        analyticsData = x0Var3.f54463f;
                        if (analyticsData != null) {
                            value = "-";
                        } else {
                            value = "-";
                        }
                        ToolTipTargetData toolTipTargetData3 = new ToolTipTargetData(toolTipTypeC2, strJ, "", zVar.a(eVar3.f84155a), null, null, new AnalyticsData(str3, value, strD3, "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null), null, false, 304);
                        toolTipTargetData3.e((View) eVar3.f84157d.invoke());
                        arrayList.add(toolTipTargetData3);
                    }
                }
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue5 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                toolTipTargetDataM = in.swiggy.android.instamart_tooltip_kit.u.m(arrayList, sharedPreferences3, x0Var3.f54460c);
                if (toolTipTargetDataM != null) {
                    viewA = toolTipTargetDataM.a();
                    if (viewA != null) {
                        in.swiggy.android.instamart_tooltip_kit.u.a(viewA);
                    }
                    ((CardFacetViewModel$filterDelegateViewModel$2$1) x0Var3.f54464g).invoke(new t0(toolTipTargetDataM));
                    toolTipTargetData = toolTipTargetDataM;
                }
                x0Var3.f54467j = toolTipTargetData;
            }
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}
