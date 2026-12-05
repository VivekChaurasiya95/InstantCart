package in.swiggy.android.menupage.widgetviewmodel;

import android.content.SharedPreferences;
import android.view.View;
import androidx.compose.runtime.s0;
import androidx.compose.ui.input.pointer.b0;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamart_tooltip_kit.a0;
import in.swiggy.android.instamart_tooltip_kit.e0;
import in.swiggy.android.instamart_tooltip_kit.o1;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.instamart_tooltip_kit.z;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.widgetviewmodel.MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1", f = "MenuFilterBadgeViewModelV5.kt", l = {171, 172}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56970a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.menu.vegfilter.model.d f56971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f56972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f56973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f56974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f56976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f56977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f56978j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1(kotlin.coroutines.d dVar, in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVar2, k kVar, int i2) {
        super(2, dVar);
        this.f56971c = dVar2;
        this.f56972d = kVar;
        this.f56973e = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1 menuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1 = new MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1(dVar, this.f56971c, this.f56972d, this.f56973e);
        menuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1.b = obj;
        return menuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFilterBadgeViewModelV5$checkForTooltip$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:58:0x0184  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01df  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2;
        int i3;
        boolean zContains;
        int i4;
        String str;
        int i5;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.a ftueBehaviour;
        Object objS;
        String str2;
        View view;
        e0 e0Var;
        String strD;
        List list;
        z zVar;
        ToolTipTargetData toolTipTargetDataM;
        View viewA;
        CKToolTipType cKToolTipType;
        String str3;
        k kVar = this.f56972d;
        r rVar = kVar.C;
        ArrayList arrayList = kVar.M;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = this.f56970a;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVar = this.f56971c;
        int i7 = this.f56973e;
        ToolTipTargetData toolTipTargetData = null;
        if (i6 == 0) {
            kotlin.l.b(obj);
            String imageId = dVar != null ? dVar.getImageId() : null;
            if (imageId == null) {
                imageId = "";
            }
            i2 = 0;
            if (!com.google.android.play.core.appupdate.b.v0(imageId)) {
                i3 = 0;
            } else if (Intrinsics.e((dVar == null || (ftueBehaviour = dVar.getFtueBehaviour()) == null) ? null : ftueBehaviour.getIsEnabled(), Boolean.TRUE)) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            String strB = in.swiggy.android.commonsui.utils.dls.j.b(kVar.X3(), false, null, null, false, false, 511).b(0, 0, imageId);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            zContains = u.g(kVar.e4()).contains(strB);
            if (!u.b(CKToolTipType.MENU_DYNAMIC_FILTER) || u.f54445e) {
                i4 = 0;
            } else {
                SharedPreferences sharedPreferencesE4 = kVar.e4();
                IFeatureFlags iFeatureFlagsZ3 = kVar.Z3();
                String strD2 = ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d();
                strD2.getClass();
                if (o1.b(kotlin.collections.z.c(ToolTipType.MENU_DYNAMIC_FILTER), sharedPreferencesE4, iFeatureFlagsZ3, strD2) != null) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
            }
            if (i3 != 0 && i4 != 0 && zContains) {
                this.b = null;
                this.f56974f = imageId;
                this.f56975g = 0;
                this.f56976h = i3;
                this.f56978j = zContains;
                this.f56977i = i4;
                this.f56970a = 1;
                if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                    str = imageId;
                    i5 = i4;
                }
                return coroutineSingletons;
            }
            if (com.google.android.play.core.appupdate.b.v0(dVar != null ? dVar.getTitle() : null) && k.S3(kVar, ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d(), ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).h())) {
                rVar.f57076e.f(true);
                k.R3(kVar, ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d());
            }
            return Unit.f87273a;
        }
        if (i6 == 1) {
            i5 = this.f56977i;
            zContains = this.f56978j;
            i3 = this.f56976h;
            i2 = this.f56975g;
            str = this.f56974f;
            kotlin.l.b(obj);
        } else {
            if (i6 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = this.f56974f;
            kotlin.l.b(obj);
            str2 = str4;
            objS = obj;
        }
        view = (View) objS;
        if (view != null) {
            if (com.google.android.play.core.appupdate.b.v0(dVar != null ? dVar.getTitle() : null) && k.S3(kVar, ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d(), ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).h())) {
                rVar.f57076e.f(true);
                k.R3(kVar, ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d());
            }
        } else if (!u.f54446f) {
            int i8 = k.x1;
            e0Var = (e0) kVar.X.getF87262a();
            List<in.swiggy.dls.im.componentkit.items.tooltip.e> listC = kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MENU_DYNAMIC_FILTER, new j(view, 1)));
            strD = ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d();
            list = e0Var.f54337h;
            listC.getClass();
            strD.getClass();
            str2.getClass();
            in.swiggy.android.mvvm.services.k kVar2 = e0Var.b;
            SharedPreferences sharedPreferences = e0Var.f54333d;
            zVar = new z(str2, kVar2, sharedPreferences, e0Var.f54334e, 0);
            for (in.swiggy.dls.im.componentkit.items.tooltip.e eVar : listC) {
                cKToolTipType = eVar.f84155a;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
                if (u.b(cKToolTipType)) {
                    str3 = strD;
                    ToolTipTargetData toolTipTargetData2 = new ToolTipTargetData(in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType), str3, "", zVar.a(eVar.f84155a), null, null, new AnalyticsData(e0Var.f54331a, o6.o(strD), "-", "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null), null, false, 304);
                    toolTipTargetData2.e((View) eVar.f84157d.invoke());
                    list.add(toolTipTargetData2);
                } else {
                    str3 = strD;
                }
                strD = str3;
            }
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = u.f54442a;
            toolTipTargetDataM = u.m(list, sharedPreferences, e0Var.f54332c);
            if (toolTipTargetDataM != null) {
                viewA = toolTipTargetDataM.a();
                if (viewA != null) {
                    u.a(viewA);
                }
                ((MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1) e0Var.f54335f).invoke(new a0(toolTipTargetDataM));
                toolTipTargetData = toolTipTargetDataM;
            }
            e0Var.f54338i = toolTipTargetData;
        }
        return Unit.f87273a;
        this.b = null;
        this.f56974f = str;
        this.f56975g = i2;
        this.f56976h = i3;
        this.f56978j = zContains;
        this.f56977i = i5;
        this.f56970a = 2;
        ObservableInt observableInt = rVar.f57080i;
        if (i7 < 0) {
            objS = null;
        } else {
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(this));
            mVar.t();
            rVar.f57081j = new s0(mVar, rVar, 17);
            observableInt.f(i7);
            observableInt.b();
            mVar.v(new b0(rVar, 7));
            objS = mVar.s();
        }
        if (objS != coroutineSingletons) {
            str2 = str;
            view = (View) objS;
            if (view != null) {
                if (com.google.android.play.core.appupdate.b.v0(dVar != null ? dVar.getTitle() : null)) {
                    rVar.f57076e.f(true);
                    k.R3(kVar, ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d());
                }
            } else if (!u.f54446f) {
                int i9 = k.x1;
                e0Var = (e0) kVar.X.getF87262a();
                List<in.swiggy.dls.im.componentkit.items.tooltip.e> listC2 = kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.MENU_DYNAMIC_FILTER, new j(view, 1)));
                strD = ((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(i7)).d();
                list = e0Var.f54337h;
                listC2.getClass();
                strD.getClass();
                str2.getClass();
                in.swiggy.android.mvvm.services.k kVar3 = e0Var.b;
                SharedPreferences sharedPreferences2 = e0Var.f54333d;
                zVar = new z(str2, kVar3, sharedPreferences2, e0Var.f54334e, 0);
                while (r0.hasNext()) {
                    cKToolTipType = eVar.f84155a;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = u.f54442a;
                    if (u.b(cKToolTipType)) {
                        str3 = strD;
                        ToolTipTargetData toolTipTargetData3 = new ToolTipTargetData(in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType), str3, "", zVar.a(eVar.f84155a), null, null, new AnalyticsData(e0Var.f54331a, o6.o(strD), "-", "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null), null, false, 304);
                        toolTipTargetData3.e((View) eVar.f84157d.invoke());
                        list.add(toolTipTargetData3);
                    } else {
                        str3 = strD;
                    }
                    strD = str3;
                }
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue5 = u.f54442a;
                toolTipTargetDataM = u.m(list, sharedPreferences2, e0Var.f54332c);
                if (toolTipTargetDataM != null) {
                    viewA = toolTipTargetDataM.a();
                    if (viewA != null) {
                        u.a(viewA);
                    }
                    ((MenuFilterBadgeViewModelV5$filterDelegateViewModel$2$1) e0Var.f54335f).invoke(new a0(toolTipTargetDataM));
                    toolTipTargetData = toolTipTargetDataM;
                }
                e0Var.f54338i = toolTipTargetData;
            }
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}
