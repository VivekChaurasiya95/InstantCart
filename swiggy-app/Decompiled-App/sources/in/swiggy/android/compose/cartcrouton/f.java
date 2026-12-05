package in.swiggy.android.compose.cartcrouton;

import android.content.Intent;
import androidx.activity.compose.r;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.layout.l;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.impl.model.p;
import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.presearch.h;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.compose.search.result.overlays.m;
import in.swiggy.android.composer.feature.referral.data.b0;
import in.swiggy.android.composer.feature.referral.data.c0;
import in.swiggy.android.composer.feature.referral.data.n;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.timeline.k;
import in.swiggy.android.dash.timeline.list.model.ItemDetailRowModel;
import in.swiggy.android.dash.timeline.list.viewModel.component.o;
import in.swiggy.android.dash.timeline.list.viewModel.w;
import in.swiggy.android.dash.timeline.list.viewModel.x;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import in.swiggy.android.widget.compose.kit.LazyCacheWindow;
import in.swiggy.android.widget.compose.kit.l0;
import in.swiggy.dls.componentkit.basecrouton.models.i;
import io.reactivex.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33128a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f33128a = i2;
        this.b = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        Function0 function0;
        l lVar;
        DeInfo deInfo;
        String altMobile;
        DeInfo deInfo2;
        String mobile;
        MetaInfo meta;
        MetaInfo meta2;
        ItemInfo itemInfo;
        List<DashItem> listE;
        MetaInfo meta3;
        DashItem dashItem;
        String name;
        Double price;
        MetaInfo meta4;
        int i2 = this.f33128a;
        int i3 = 1;
        String str = "";
        itemInfo = null;
        ItemInfo itemInfo2 = null;
        itemInfo = null;
        ItemInfo itemInfo3 = null;
        itemInfo = null;
        ItemInfo itemInfo4 = null;
        int i4 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.dls.componentkit.basecrouton.models.a) obj).f79982c.invoke();
                return Boolean.TRUE;
            case 1:
                in.swiggy.dls.componentkit.basecrouton.models.d dVar = ((i) obj).f80042h;
                if (dVar != null && (function0 = dVar.b) != null) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 2:
                Intent intent = new Intent("android.intent.action.PICK");
                intent.setType("vnd.android.cursor.dir/phone_v2");
                ((r) obj).a(intent);
                return Unit.f87273a;
            case 3:
                return Integer.valueOf(((s2) ((g1) obj)).i());
            case 4:
                return (in.swiggy.android.compose.navigation.g) new ViewModelProvider((AppCompatActivity) obj).get(in.swiggy.android.compose.navigation.g.class);
            case 5:
                ((in.swiggy.android.compose.screen.host.composable.model.a) obj).f34779l.invoke();
                return Unit.f87273a;
            case 6:
                return Float.valueOf(j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((in.swiggy.android.compose.screen.host.usecase.b) obj).f35737c.getString("dineout_floating_button_scroll_percentage", "0")));
            case 7:
                in.swiggy.android.compose.search.presearch.i iVar = (in.swiggy.android.compose.search.presearch.i) obj;
                SearchRoute searchRoute = iVar.f36473d;
                if (searchRoute != null) {
                    iVar.f36477h.g(new h(searchRoute.f34590g));
                }
                return Unit.f87273a;
            case 8:
                return (in.swiggy.android.compose.search.result.h) obj;
            case 9:
                m mVar = (m) obj;
                if (((Boolean) mVar.f37086f.invoke()).booleanValue()) {
                    mVar.f37087g.invoke();
                }
                return Unit.f87273a;
            case 10:
                f0 f0Var = (f0) obj;
                LazyCacheWindow lazyCacheWindow = LazyCacheWindow.SearchResults;
                lazyCacheWindow.getClass();
                int i5 = l0.f69924a[lazyCacheWindow.ordinal()];
                if (i5 == 1) {
                    lVar = in.swiggy.android.widget.compose.kit.e.f69867a;
                } else if (i5 == 2) {
                    lVar = in.swiggy.android.widget.compose.kit.e.b;
                } else {
                    if (i5 != 3) {
                        p.j();
                        return null;
                    }
                    lVar = in.swiggy.android.widget.compose.kit.e.f69868c;
                }
                return new d0(f0Var != null ? f0Var.f36598i : 0, f0Var != null ? f0Var.f36599j : 0, new androidx.compose.foundation.lazy.h(lVar, 0));
            case 11:
                ((in.swiggy.android.track.deliveryInstructions.a) obj).invoke();
                return Unit.f87273a;
            case 12:
                Function0 function1 = ((in.swiggy.android.composer.feature.egregiouscart.data.a) obj).f37894i;
                if (function1 != null) {
                    function1.invoke();
                }
                return Unit.f87273a;
            case 13:
                ((in.swiggy.android.composer.feature.manageAddress.state.a) obj).f37969a.invoke();
                return Unit.f87273a;
            case 14:
                n nVar = (n) CollectionsKt.W(0, ((b0) obj).f38151a);
                String str2 = nVar != null ? nVar.f38253a : null;
                return str2 == null ? "" : str2;
            case 15:
                n nVar2 = (n) CollectionsKt.W(0, ((c0) obj).f38161a);
                String str3 = nVar2 != null ? nVar2.f38253a : null;
                return str3 == null ? "" : str3;
            case 16:
                return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) ((in.swiggy.android.accounts.fragmentservices.impl.e) obj).f29598c, BusinessLine.Instamart, null, null, false, false, 1022);
            case 17:
                return Boolean.valueOf(ICartServiceProvider.isMroCartSession$default((ICartServiceProvider) obj, null, 1, null));
            case 18:
                FragmentActivity activity = ((ExpandedImageFragment) ((in.swiggy.android.dash.expandedImage.a) obj).f40787c.b).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                FragmentActivity activity2 = ((OrderDetailsFragment) obj).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.dash.orderdetails.a aVar = (in.swiggy.android.dash.orderdetails.a) obj;
                FragmentActivity fragmentActivityRequireActivity = aVar.f40836a.requireActivity();
                fragmentActivityRequireActivity.getClass();
                return new in.swiggy.android.dash.orderdetails.b(fragmentActivityRequireActivity, aVar.b);
            case 21:
                in.swiggy.android.dash.timeline.list.viewModel.b bVar = (in.swiggy.android.dash.timeline.list.viewModel.b) obj;
                Function1 function2 = bVar.y;
                TimelineState timelineState = bVar.x;
                if (timelineState == null || (deInfo2 = timelineState.getDeInfo()) == null || (mobile = deInfo2.getMobile()) == null) {
                    TimelineState timelineState2 = bVar.x;
                    if (timelineState2 != null && (deInfo = timelineState2.getDeInfo()) != null && (altMobile = deInfo.getAltMobile()) != null) {
                        str = altMobile;
                    }
                } else {
                    str = mobile;
                }
                function2.invoke(str);
                return Unit.f87273a;
            case 22:
                in.swiggy.android.dash.timeline.list.viewModel.g gVar = (in.swiggy.android.dash.timeline.list.viewModel.g) obj;
                in.swiggy.android.analytics.interfaces.a aVar2 = gVar.f41142j;
                if (aVar2 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                OrderInfo orderInfo = gVar.f41138f;
                in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(9999, Intrinsics.e(orderInfo != null ? orderInfo.getOrderType() : null, OrderInfo.ORDER_TYPE_PUDO) ? "go-track" : "store-track", "click-confirm-cart", gVar.f41134a, gVar.f41136d);
                in.swiggy.android.analytics.interfaces.a aVar3 = gVar.f41142j;
                if (aVar3 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                aVar3.d(cVarF);
                gVar.f41145m = gVar.f41144l;
                gVar.b(1007);
                in.swiggy.android.tejas.feature.statusupdate.model.a aVar4 = new in.swiggy.android.tejas.feature.statusupdate.model.a("CART_CONFIRMED", kotlin.jvm.internal.m.t().c(new in.swiggy.android.tejas.feature.statusupdate.model.b()));
                in.swiggy.android.tejas.feature.statusupdate.a aVar5 = gVar.f41141i;
                if (aVar5 == null) {
                    Intrinsics.l("orderStatusUpdateManager");
                    throw null;
                }
                io.reactivex.d dVarA = aVar5.a(gVar.f41134a, aVar4);
                s sVar = io.reactivex.schedulers.f.f86927c;
                sVar.getClass();
                dVarA.p(sVar).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.dash.timeline.list.viewModel.e(gVar, i4), 26), new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.dash.timeline.list.viewModel.e(gVar, i3), 27));
                return Unit.f87273a;
            case 23:
                in.swiggy.android.dash.timeline.list.viewModel.p pVar = (in.swiggy.android.dash.timeline.list.viewModel.p) obj;
                TimelineState timelineState3 = pVar.x;
                ArrayList arrayList = new ArrayList();
                if (timelineState3 != null && (meta2 = timelineState3.getMeta()) != null && (itemInfo = meta2.getItemInfo()) != null && (listE = itemInfo.getItemList()) != null) {
                    for (DashItem dashItem2 : listE) {
                        String name2 = dashItem2.getName();
                        if (name2 == null) {
                            name2 = "";
                        }
                        arrayList.add(new ItemDetailRowModel(name2, dashItem2.getPrice(), null, dashItem2.getItemViewDetails()));
                    }
                }
                k kVar = pVar.D;
                if (kVar == null) {
                    Intrinsics.l("timelineFragmentService");
                    throw null;
                }
                TimelineState timelineState4 = pVar.x;
                if (timelineState4 != null && (meta = timelineState4.getMeta()) != null) {
                    itemInfo4 = meta.getItemInfo();
                }
                kVar.d(arrayList, itemInfo4);
                return Unit.f87273a;
            case 24:
                in.swiggy.android.dash.timeline.list.viewModel.r rVar = (in.swiggy.android.dash.timeline.list.viewModel.r) obj;
                ArrayList arrayList2 = new ArrayList();
                for (DashItem dashItem3 : rVar.N) {
                    String name3 = dashItem3.getName();
                    if (name3 == null) {
                        name3 = "";
                    }
                    arrayList2.add(new ItemDetailRowModel(name3, dashItem3.getPrice(), "NEED_CLARITY", null));
                }
                for (DashItem dashItem4 : rVar.O) {
                    List alternatives = dashItem4.getAlternatives();
                    if (alternatives != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : alternatives) {
                            if (Intrinsics.e(((DashItem) obj2).getIsSelected(), Boolean.TRUE)) {
                                arrayList3.add(obj2);
                            }
                        }
                        dashItem = (DashItem) arrayList3.get(0);
                    } else {
                        dashItem = null;
                    }
                    if (dashItem == null || (name = dashItem.getName()) == null) {
                        name = dashItem4.getName();
                    }
                    if (dashItem == null || (price = dashItem.getPrice()) == null) {
                        price = dashItem4.getPrice();
                    }
                    if (name == null) {
                        name = "";
                    }
                    arrayList2.add(new ItemDetailRowModel(name, price, "CONFIRMED", null));
                }
                for (DashItem dashItem5 : rVar.L) {
                    String name4 = dashItem5.getName();
                    if (name4 == null) {
                        name4 = "";
                    }
                    arrayList2.add(new ItemDetailRowModel(name4, dashItem5.getPrice(), "CONFIRMED", null));
                }
                for (DashItem dashItem6 : rVar.P) {
                    String name5 = dashItem6.getName();
                    if (name5 == null) {
                        name5 = "";
                    }
                    arrayList2.add(new ItemDetailRowModel(name5, dashItem6.getPrice(), "NOT_AVAILABLE", null));
                }
                for (DashItem dashItem7 : rVar.M) {
                    String name6 = dashItem7.getName();
                    if (name6 == null) {
                        name6 = "";
                    }
                    arrayList2.add(new ItemDetailRowModel(name6, dashItem7.getPrice(), "REJECTED", null));
                }
                k kVar2 = rVar.E;
                if (kVar2 == null) {
                    Intrinsics.l("timelineFragmentService");
                    throw null;
                }
                TimelineState timelineState5 = rVar.x;
                if (timelineState5 != null && (meta3 = timelineState5.getMeta()) != null) {
                    itemInfo3 = meta3.getItemInfo();
                }
                kVar2.d(arrayList2, itemInfo3);
                return Unit.f87273a;
            case 25:
                w wVar = (w) obj;
                ArrayList arrayListN = in.swiggy.android.commonapp.navigator.d.n(wVar.x);
                k kVar3 = wVar.F;
                if (kVar3 == null) {
                    return null;
                }
                TimelineState timelineState6 = wVar.x;
                if (timelineState6 != null && (meta4 = timelineState6.getMeta()) != null) {
                    itemInfo2 = meta4.getItemInfo();
                }
                kVar3.d(arrayListN, itemInfo2);
                return Unit.f87273a;
            case 26:
                x xVar = (x) obj;
                String str4 = xVar.f41195a;
                String strL = str4 == null ? "" : str4;
                Boolean boolValueOf = str4 != null ? Boolean.valueOf(StringsKt.K(str4, "https://", false)) : null;
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.e(boolValueOf, bool)) {
                    if (!Intrinsics.e(str4 != null ? Boolean.valueOf(StringsKt.K(str4, "http://", false)) : null, bool)) {
                        strL = in.swiggy.android.commons.utils.contextservice.c.l(xVar.b, -1, -1, strL, null, 56);
                    }
                }
                xVar.f41196c.invoke(strL);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dash.timeline.list.viewModel.component.a aVar6 = (in.swiggy.android.dash.timeline.list.viewModel.component.a) obj;
                String str5 = (String) aVar6.o.b;
                if (str5 != null) {
                    aVar6.f41000h.c(str5);
                }
                return Unit.f87273a;
            case 28:
                o oVar = (o) obj;
                oVar.f41083g.d(oVar.f41083g.f(9999, oVar.a(oVar.f41079c), "click-confirm-cart", oVar.b, oVar.A));
                oVar.f41086j = oVar.f41085i;
                oVar.f(1007);
                io.reactivex.d dVarA2 = oVar.f41082f.a(oVar.b, new in.swiggy.android.tejas.feature.statusupdate.model.a("CART_CONFIRMED", kotlin.jvm.internal.m.t().c(new in.swiggy.android.tejas.feature.statusupdate.model.b())));
                s sVar2 = io.reactivex.schedulers.f.f86927c;
                sVar2.getClass();
                dVarA2.p(sVar2).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.commonsui.utils.dls.f(new in.swiggy.android.dash.timeline.list.viewModel.component.m(oVar, i4), 29), new in.swiggy.android.dash.timeline.list.viewModel.component.n(new in.swiggy.android.dash.timeline.list.viewModel.component.m(oVar, i3), i4));
                return Unit.f87273a;
            default:
                ((t) obj).invoke();
                return Unit.f87273a;
        }
    }
}
