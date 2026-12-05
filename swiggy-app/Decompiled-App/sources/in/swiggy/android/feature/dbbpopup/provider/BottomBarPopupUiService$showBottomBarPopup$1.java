package in.swiggy.android.feature.dbbpopup.provider;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.activities.o;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.dbbpopup.datamodel.h;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BottomToolTipCardType;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.dbbpopup.provider.BottomBarPopupUiService$showBottomBarPopup$1", f = "BottomBarPopupUiService.kt", l = {52, 54}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BottomBarPopupUiService$showBottomBarPopup$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48343a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f48344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a f48345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarPopupUiService$showBottomBarPopup$1(long j2, g gVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = j2;
        this.f48344c = gVar;
        this.f48345d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BottomBarPopupUiService$showBottomBarPopup$1(this.b, this.f48344c, this.f48345d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BottomBarPopupUiService$showBottomBarPopup$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0290  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i2;
        boolean z;
        boolean z2;
        List list;
        in.swiggy.android.bottombar.e eVar;
        ?? arrayList;
        List list2;
        int iNextIndex;
        in.swiggy.android.feature.dbbpopup.datamodel.a aVar;
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar;
        List list3;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar;
        ViewStub viewStub;
        Throwable th;
        in.swiggy.android.feature.dbbpopup.datamodel.f fVar2;
        TextInfoV2 textInfoV2J;
        in.swiggy.android.feature.dbbpopup.datamodel.c cVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f48343a;
        int i4 = 2;
        int i5 = 1;
        if (i3 == 0) {
            l.b(obj);
            long j2 = this.b;
            this.f48343a = 1;
            if (n.l(j2, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 1 && i3 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        do {
            synchronized (in.swiggy.android.discovery.pmm.a.f42307a) {
                i2 = 0;
                z = (in.swiggy.android.discovery.pmm.a.b == null && in.swiggy.android.discovery.pmm.a.f42309d == null) ? false : true;
            }
            if (!z) {
                g gVar = this.f48344c;
                w wVar = gVar.f48370c;
                if (wVar != null) {
                    final in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar2 = this.f48345d;
                    w wVar2 = gVar.f48370c;
                    if (wVar2 != null) {
                        BusinessLine businessLine = BusinessLine.Food;
                        if (((in.swiggy.android.repositories.saveablecontexts.f) wVar2.b5()).G || wVar2.O5() || wVar2.u5().g() || wVar2.v5().k2.b || wVar2.C3.b || wVar2.D4 || in.swiggy.android.utils.w.f68107g) {
                            z2 = false;
                        } else {
                            if (((Boolean) wVar2.C5.getOrDefault(businessLine != null ? businessLine.name() : null, Boolean.FALSE)).booleanValue() || wVar2.A2) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    w wVar3 = gVar.f48370c;
                    in.swiggy.android.commonapp.databinding.f fVar3 = gVar.f48369a;
                    if (z2) {
                        if (aVar2.i() == BottomToolTipCardType.CARD_EXTRA_SMALL) {
                            if (wVar3 != null) {
                                f fVar4 = (f) wVar3.t5.getF87262a();
                                k kVar = fVar4.f48359d;
                                in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar4.f48358c;
                                if (aVar2.p().isEmpty() || ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar2.p().get(0)).j() == null || (textInfoV2J = ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar2.p().get(0)).j()) == null) {
                                    th = null;
                                    fVar2 = null;
                                } else {
                                    Integer numI = ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar2.p().get(0)).i();
                                    int iQ = numI != null ? com.google.android.play.core.appupdate.b.Q(numI.intValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                                    Integer numH = ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar2.p().get(0)).h();
                                    h hVar = new h(iQ, numH != null ? com.google.android.play.core.appupdate.b.Q(numH.intValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_22dp), ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar2.p().get(0)).b());
                                    String strC = ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar2.p().get(0)).c();
                                    if (strC == null) {
                                        strC = "";
                                    }
                                    String str = strC;
                                    a aVar3 = new a(fVar4, aVar2, i4);
                                    long jC = aVar2.c();
                                    b bVar2 = new b(fVar4, aVar2, i2);
                                    in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b bVar3 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) CollectionsKt.W(0, aVar2.p());
                                    in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.f fVarG = bVar3 != null ? bVar3.g() : null;
                                    in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.d dVarJ = aVar2.j();
                                    if (dVarJ != null) {
                                        th = null;
                                        String strA = dVarJ.a();
                                        float fD = dVarJ.d();
                                        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a;
                                        cVar = new in.swiggy.android.feature.dbbpopup.datamodel.c(strA, com.google.android.play.core.appupdate.b.Q(fD, context), com.google.android.play.core.appupdate.b.Q(dVarJ.b(), context));
                                    } else {
                                        th = null;
                                        cVar = null;
                                    }
                                    fVar2 = new in.swiggy.android.feature.dbbpopup.datamodel.f(textInfoV2J, hVar, str, aVar3, jC, bVar2, fVarG, cVar);
                                }
                                if (fVar2 != null) {
                                    in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar5 = new in.swiggy.android.feature.dbbpopup.view.viewmodel.f(fVar2);
                                    dagger.a aVar4 = wVar3.e2;
                                    if (aVar4 == null) {
                                        Intrinsics.l("fyiCroutonViewModelInjector");
                                        throw th;
                                    }
                                    ((dagger.b) aVar4.get()).injectMembers(fVar5);
                                    wVar3.b4 = fVar5;
                                }
                            }
                            if (wVar3 != null && (fVar = wVar3.b4) != null && !fVar.f48453f && (viewStub = (ViewStub) fVar3.T.f6552a) != null) {
                                viewStub.setVisibility(0);
                                in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar6 = wVar3.b4;
                                if (fVar6 != null) {
                                    fVar6.f48452e.f(true);
                                }
                                wVar3.C5(true);
                                g.c(aVar2, wVar3);
                            }
                        } else {
                            ObservableField observableField = wVar.a4;
                            final f fVar7 = (f) wVar.t5.getF87262a();
                            o oVar = wVar.v;
                            if (oVar == null || (list = (List) oVar.invoke()) == null) {
                                list = EmptyList.f87280a;
                            }
                            k kVar2 = fVar7.f48359d;
                            aVar2.getClass();
                            ObservableField observableField2 = fVar7.f48357a;
                            if (list == null) {
                                eVar = (in.swiggy.android.bottombar.e) observableField2.e();
                                if (eVar != null || (list2 = eVar.f30799a) == null) {
                                    arrayList = EmptyList.f87280a;
                                } else {
                                    List list4 = list2;
                                    arrayList = new ArrayList(b0.q(list4, 10));
                                    Iterator it = list4.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((j) it.next()).f30804a);
                                    }
                                }
                            } else {
                                if (list.isEmpty()) {
                                    in.swiggy.android.bottombar.e eVar2 = (in.swiggy.android.bottombar.e) observableField2.e();
                                    if (eVar2 == null || (list3 = eVar2.f30799a) == null) {
                                        arrayList = 0;
                                    } else {
                                        List list5 = list3;
                                        arrayList = new ArrayList(b0.q(list5, 10));
                                        Iterator it2 = list5.iterator();
                                        while (it2.hasNext()) {
                                            arrayList.add(((j) it2.next()).f30804a);
                                        }
                                    }
                                } else {
                                    List list6 = list;
                                    arrayList = new ArrayList(b0.q(list6, 10));
                                    Iterator it3 = list6.iterator();
                                    while (it3.hasNext()) {
                                        String title = ((BottomBarInfo) it3.next()).getTitle();
                                        if (title == null) {
                                            title = "";
                                        }
                                        arrayList.add(title);
                                    }
                                }
                                if (arrayList == 0) {
                                    eVar = (in.swiggy.android.bottombar.e) observableField2.e();
                                    if (eVar != null) {
                                        arrayList = EmptyList.f87280a;
                                    } else {
                                        arrayList = EmptyList.f87280a;
                                    }
                                }
                            }
                            String strB = aVar2.m().b();
                            ListIterator listIterator = arrayList.listIterator(arrayList.size());
                            while (true) {
                                if (!listIterator.hasPrevious()) {
                                    iNextIndex = -1;
                                    break;
                                }
                                if (x.q(strB, (String) listIterator.previous(), true)) {
                                    iNextIndex = listIterator.nextIndex();
                                    break;
                                }
                            }
                            int size = arrayList.size();
                            boolean z3 = size <= 0;
                            boolean z4 = iNextIndex < 0;
                            if ((aVar2.n() || !z4) && !z3) {
                                float fS = size < 2 ? kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_0dp) : kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                                try {
                                    String id = aVar2.getId();
                                    PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPositionK = aVar2.k();
                                    long jC2 = aVar2.c();
                                    AutoscrollConfig autoscrollConfigD = aVar2.d();
                                    ArrayList arrayListD = fVar7.d(aVar2, aVar2.f(), aVar2.i());
                                    BannerType bannerTypeF = aVar2.f();
                                    BottomToolTipCardType bottomToolTipCardTypeI = aVar2.i();
                                    int iSafeParseColor$default = DoCkViewUtilsKt.safeParseColor$default(aVar2.e(), 0, 1, null);
                                    in.swiggy.android.feature.dbbpopup.datamodel.g gVarC = fVar7.c(aVar2, size, iNextIndex, list);
                                    float fS2 = kVar2.s(in.swiggy.android.commonsui.ui.g.dimen_24dp);
                                    in.swiggy.android.feature.dbbpopup.datamodel.j jVarE = fVar7.e(aVar2);
                                    a aVar5 = new a(fVar7, aVar2, 0);
                                    b bVar4 = new b(fVar7, aVar2, i5);
                                    in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar2 = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(12, fVar7, aVar2);
                                    if (aVar2.f() == BannerType.OFFER_BUNDLE || aVar2.f() == BannerType.CHURN_MANAGEMENT || aVar2.f() == BannerType.HABIT_FORMING) {
                                        aVar = new in.swiggy.android.feature.dbbpopup.datamodel.a(new b(fVar7, aVar2, 2), new b(fVar7, aVar2, 3), new in.swiggy.android.dosplitbill.presentation.ui.b(14), new a(fVar7, aVar2, 1));
                                    } else {
                                        final String id2 = aVar2.getId();
                                        final int i6 = 0;
                                        final int i7 = 1;
                                        final int i8 = 0;
                                        final int i9 = 1;
                                        aVar = new in.swiggy.android.feature.dbbpopup.datamodel.a(new Function0() { // from class: in.swiggy.android.feature.dbbpopup.provider.c
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() throws JSONException {
                                                int i10 = i6;
                                                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar6 = aVar2;
                                                f fVar8 = fVar7;
                                                switch (i10) {
                                                    case 0:
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar7 = fVar8.f48368m;
                                                        String requestId = aVar6.getRequestId();
                                                        String strG = aVar6.g();
                                                        String str2 = id2;
                                                        str2.getClass();
                                                        requestId.getClass();
                                                        in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f48282a;
                                                        if (aVar8 != null) {
                                                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                                                            aVar8.a(aVar8.v(9999, strG, "impression-bottom-bar-animation", str2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str2)));
                                                        }
                                                        break;
                                                    default:
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar9 = fVar8.f48368m;
                                                        String requestId2 = aVar6.getRequestId();
                                                        String strG2 = aVar6.g();
                                                        String str3 = id2;
                                                        str3.getClass();
                                                        requestId2.getClass();
                                                        JSONObject jSONObjectP = com.appsflyer.internal.k.p("Event_type", "Close");
                                                        in.swiggy.android.analytics.interfaces.a aVar10 = aVar9.f48282a;
                                                        if (aVar10 != null) {
                                                            String string = JSONObjectInstrumentation.toString(jSONObjectP);
                                                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                                                            aVar10.d(aVar10.s(strG2, "click-bottom-bar-animation", str3, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, str3)));
                                                        }
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, new Function0() { // from class: in.swiggy.android.feature.dbbpopup.provider.c
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() throws JSONException {
                                                int i10 = i7;
                                                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar6 = aVar2;
                                                f fVar8 = fVar7;
                                                switch (i10) {
                                                    case 0:
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar7 = fVar8.f48368m;
                                                        String requestId = aVar6.getRequestId();
                                                        String strG = aVar6.g();
                                                        String str2 = id2;
                                                        str2.getClass();
                                                        requestId.getClass();
                                                        in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f48282a;
                                                        if (aVar8 != null) {
                                                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                                                            aVar8.a(aVar8.v(9999, strG, "impression-bottom-bar-animation", str2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, str2)));
                                                        }
                                                        break;
                                                    default:
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar9 = fVar8.f48368m;
                                                        String requestId2 = aVar6.getRequestId();
                                                        String strG2 = aVar6.g();
                                                        String str3 = id2;
                                                        str3.getClass();
                                                        requestId2.getClass();
                                                        JSONObject jSONObjectP = com.appsflyer.internal.k.p("Event_type", "Close");
                                                        in.swiggy.android.analytics.interfaces.a aVar10 = aVar9.f48282a;
                                                        if (aVar10 != null) {
                                                            String string = JSONObjectInstrumentation.toString(jSONObjectP);
                                                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                                                            aVar10.d(aVar10.s(strG2, "click-bottom-bar-animation", str3, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, str3)));
                                                        }
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, new Function1() { // from class: in.swiggy.android.feature.dbbpopup.provider.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) throws JSONException {
                                                int i10 = i8;
                                                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar6 = aVar2;
                                                f fVar8 = fVar7;
                                                switch (i10) {
                                                    case 0:
                                                        Integer num = (Integer) obj2;
                                                        int iIntValue = num.intValue();
                                                        fVar8.getClass();
                                                        List listB = f.b(aVar6, num);
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar7 = fVar8.f48368m;
                                                        String strI = androidx.compose.ui.unit.a.i(iIntValue, id2, "~");
                                                        String requestId = aVar6.getRequestId();
                                                        String strG = aVar6.g();
                                                        requestId.getClass();
                                                        listB.getClass();
                                                        in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f48282a;
                                                        if (aVar8 != null) {
                                                            aVar8.a(in.swiggy.android.feature.dbbpopup.analytics.a.a(aVar8, strG, "impression-bottom-bar-animation-item", strI, requestId, listB, null));
                                                        }
                                                        break;
                                                    default:
                                                        Integer num2 = (Integer) obj2;
                                                        int iIntValue2 = num2.intValue();
                                                        fVar8.getClass();
                                                        List listB2 = f.b(aVar6, num2);
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar9 = fVar8.f48368m;
                                                        String str2 = id2;
                                                        String strI2 = androidx.compose.ui.unit.a.i(iIntValue2, str2, "~");
                                                        String requestId2 = aVar6.getRequestId();
                                                        String strG2 = aVar6.g();
                                                        requestId2.getClass();
                                                        listB2.getClass();
                                                        JSONObject jSONObjectP = com.appsflyer.internal.k.p("Event_type", "CTA");
                                                        in.swiggy.android.analytics.interfaces.a aVar10 = aVar9.f48282a;
                                                        if (aVar10 != null) {
                                                            aVar10.d(in.swiggy.android.feature.dbbpopup.analytics.a.a(aVar10, strG2, "click-bottom-bar-animation-item", strI2, requestId2, listB2, JSONObjectInstrumentation.toString(jSONObjectP)));
                                                        }
                                                        long jCurrentTimeMillis = (System.currentTimeMillis() - fVar8.f48367l) / 1000;
                                                        String requestId3 = aVar6.getRequestId();
                                                        String strG3 = aVar6.g();
                                                        str2.getClass();
                                                        requestId3.getClass();
                                                        JSONObject jSONObject = new JSONObject();
                                                        jSONObject.put("Time_spent", jCurrentTimeMillis);
                                                        jSONObject.put("Event_type", "Click_CTA");
                                                        if (aVar10 != null) {
                                                            String string = JSONObjectInstrumentation.toString(jSONObject);
                                                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                                                            aVar10.p(aVar10.s(strG3, "end-video-story", str2, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, str2)));
                                                        }
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        }, new Function1() { // from class: in.swiggy.android.feature.dbbpopup.provider.d
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) throws JSONException {
                                                int i10 = i9;
                                                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar6 = aVar2;
                                                f fVar8 = fVar7;
                                                switch (i10) {
                                                    case 0:
                                                        Integer num = (Integer) obj2;
                                                        int iIntValue = num.intValue();
                                                        fVar8.getClass();
                                                        List listB = f.b(aVar6, num);
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar7 = fVar8.f48368m;
                                                        String strI = androidx.compose.ui.unit.a.i(iIntValue, id2, "~");
                                                        String requestId = aVar6.getRequestId();
                                                        String strG = aVar6.g();
                                                        requestId.getClass();
                                                        listB.getClass();
                                                        in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f48282a;
                                                        if (aVar8 != null) {
                                                            aVar8.a(in.swiggy.android.feature.dbbpopup.analytics.a.a(aVar8, strG, "impression-bottom-bar-animation-item", strI, requestId, listB, null));
                                                        }
                                                        break;
                                                    default:
                                                        Integer num2 = (Integer) obj2;
                                                        int iIntValue2 = num2.intValue();
                                                        fVar8.getClass();
                                                        List listB2 = f.b(aVar6, num2);
                                                        in.swiggy.android.feature.dbbpopup.analytics.a aVar9 = fVar8.f48368m;
                                                        String str2 = id2;
                                                        String strI2 = androidx.compose.ui.unit.a.i(iIntValue2, str2, "~");
                                                        String requestId2 = aVar6.getRequestId();
                                                        String strG2 = aVar6.g();
                                                        requestId2.getClass();
                                                        listB2.getClass();
                                                        JSONObject jSONObjectP = com.appsflyer.internal.k.p("Event_type", "CTA");
                                                        in.swiggy.android.analytics.interfaces.a aVar10 = aVar9.f48282a;
                                                        if (aVar10 != null) {
                                                            aVar10.d(in.swiggy.android.feature.dbbpopup.analytics.a.a(aVar10, strG2, "click-bottom-bar-animation-item", strI2, requestId2, listB2, JSONObjectInstrumentation.toString(jSONObjectP)));
                                                        }
                                                        long jCurrentTimeMillis = (System.currentTimeMillis() - fVar8.f48367l) / 1000;
                                                        String requestId3 = aVar6.getRequestId();
                                                        String strG3 = aVar6.g();
                                                        str2.getClass();
                                                        requestId3.getClass();
                                                        JSONObject jSONObject = new JSONObject();
                                                        jSONObject.put("Time_spent", jCurrentTimeMillis);
                                                        jSONObject.put("Event_type", "Click_CTA");
                                                        if (aVar10 != null) {
                                                            String string = JSONObjectInstrumentation.toString(jSONObject);
                                                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                                                            aVar10.p(aVar10.s(strG3, "end-video-story", str2, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, str2)));
                                                        }
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        });
                                    }
                                    bVar = new in.swiggy.android.feature.dbbpopup.datamodel.b(id, popUpWidgetCrossButtonPositionK, jC2, autoscrollConfigD, size, arrayListD, bannerTypeF, bottomToolTipCardTypeI, iSafeParseColor$default, gVarC, fS, fS2, jVarE, aVar5, bVar4, hVar2, aVar, fVar7.a(aVar2.j()), aVar2.r());
                                } catch (Exception unused) {
                                    bVar = null;
                                }
                            } else {
                                bVar = null;
                            }
                            observableField.f(bVar);
                            if (((in.swiggy.android.feature.dbbpopup.datamodel.b) wVar3.a4.b) != null) {
                                androidx.compose.runtime.internal.b bVar5 = fVar3.D;
                                ViewStub viewStub2 = (ViewStub) bVar5.f6552a;
                                if (viewStub2 != null) {
                                    g.c(aVar2, wVar3);
                                    viewStub2.setVisibility(0);
                                    androidx.compose.runtime.internal.b bVar6 = fVar3.D;
                                    View view = (View) bVar6.f6553c;
                                    if (view != null) {
                                        gVar.a();
                                        view.setOnApplyWindowInsetsListener(new in.swiggy.android.crosspollination.feature.bottommediasheet.f(gVar, 1));
                                    } else {
                                        bVar6.o(new in.swiggy.android.discovery.fragmentcallback.a(gVar, aVar2));
                                    }
                                } else {
                                    View view2 = (View) bVar5.f6553c;
                                    if (view2 != null) {
                                        view2.setVisibility(0);
                                        gVar.a();
                                        view2.setOnApplyWindowInsetsListener(new in.swiggy.android.crosspollination.feature.bottommediasheet.f(gVar, 1));
                                    }
                                }
                            }
                        }
                    }
                }
                return Unit.f87273a;
            }
            this.f48343a = 2;
        } while (n.l(250L, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
