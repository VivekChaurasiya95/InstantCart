package in.swiggy.android.widget.grid.dish.first.compose.factory;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.compose.runtime.s0;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.work.WorkInfo$State;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.common.MlKitException;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.c4;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.EndAction;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.util.DlsWordEllipsisTextView;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import okhttp3.HttpUrl;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71980a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f71981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f71982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f71983e;

    public /* synthetic */ j(in.swiggy.android.widget.rdg.compose.kit.j jVar, in.swiggy.android.widget.compose.kit.y yVar, Function0 function0, k0 k0Var) {
        this.f71980a = 6;
        this.b = jVar;
        this.f71982d = yVar;
        this.f71983e = function0;
        this.f71981c = k0Var;
    }

    /* JADX WARN: Code duplicated, block: B:264:0x0526  */
    /* JADX WARN: Code duplicated, block: B:266:0x0529  */
    /* JADX WARN: Code duplicated, block: B:269:0x053a  */
    /* JADX WARN: Code duplicated, block: B:270:0x053f  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        in.swiggy.android.tejas.feature.menu.carousel.model.b bVar;
        MenuItemV2Entity menuItemV2EntityC;
        ListingMenuItem data;
        MenuItem menuItem;
        String str;
        RequestContextMetadata contextMetadata;
        String requestId;
        MenuItemV2Entity menuItemV2EntityC2;
        ListingMenuItem data2;
        MenuItem menuItem2;
        int i2;
        String strM;
        Function1 function1;
        String strT;
        List<String> listPathSegments;
        String host;
        in.swiggy.android.analytics.attribution.b bVar2;
        in.swiggy.dls.componentkit.basecrouton.models.i0 i0Var;
        in.swiggy.dls.componentkit.basecrouton.models.j0 j0Var;
        in.swiggy.android.widget.multisizemxn.item.d dVar;
        ObservableField observableField;
        Map map;
        ObservableField observableField2;
        Object failure;
        int i3 = this.f71980a;
        int i4 = 28;
        int i5 = 22;
        Object objC = null;
        Object obj2 = this.f71983e;
        Object obj3 = this.f71981c;
        Object obj4 = this.f71982d;
        Object obj5 = this.b;
        switch (i3) {
            case 0:
                Function1 jVar = (Function1) obj5;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) obj4;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj3;
                Function0 function0 = (Function0) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                if (jVar == null) {
                    jVar = new in.swiggy.android.widget.dish.compose.factory.j(4, eVar, aVar, function0);
                }
                jVar.invoke(num);
                return Unit.f87273a;
            case 1:
                ((Function1) obj5).invoke(Boolean.valueOf(in.swiggy.android.dish.dishviewmodels.h0.u(((in.swiggy.android.tejas.commons.feature.dishfirst.a) obj3).getMenuItem().getRestaurant(), (ICartService) obj4, (IFeatureFlags) obj2)));
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a aVar2 = (in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a) obj5;
                in.swiggy.android.tejas.feature.menu.carousel.model.c cVar = (in.swiggy.android.tejas.feature.menu.carousel.model.c) obj4;
                in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar2 = (in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c) obj3;
                in.swiggy.android.widget.compose.kit.h hVar = (in.swiggy.android.widget.compose.kit.h) obj2;
                in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.a aVar3 = (in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.a) obj;
                aVar3.getClass();
                String str2 = aVar3.f75686a;
                Iterator it = cVar.a().a().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        menuItemV2EntityC2 = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) next).c();
                    } else {
                        next = null;
                    }
                    bVar = (in.swiggy.android.tejas.feature.menu.carousel.model.b) next;
                    if (bVar != null && (menuItemV2EntityC = bVar.c()) != null && (data = menuItemV2EntityC.getData()) != null && (menuItem = data.getMenuItem()) != null) {
                        int iIndexOf = cVar.a().a().indexOf(bVar) + 1;
                        in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f75681a;
                        str = hVar.f69878c;
                        if (StringsKt.T(str)) {
                            str = null;
                        }
                        if (str == null) {
                            str = aVar2.f75682c;
                        }
                        String str3 = str;
                        String str4 = menuItem.mId;
                        String strE = in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a.e(cVar);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        contextMetadata = cVar.getContextMetadata();
                        if (contextMetadata != null) {
                            requestId = contextMetadata.getRequestId();
                        } else {
                            requestId = null;
                        }
                        String widgetId = cVar.getWidgetId();
                        aVar5.getClass();
                        aVar4.d(aVar4.s(str3, "click-item-add", str4, iIndexOf, strE, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
                        aVar2.b.f69854a.a(new h1("compose_menu_dish_add_tap", null, p0.e(new Pair("item_id", str2), new Pair("container_id", cVar2.f75693c)), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
                    }
                    return Unit.f87273a;
                } while (!Intrinsics.e((menuItemV2EntityC2 == null || (data2 = menuItemV2EntityC2.getData()) == null || (menuItem2 = data2.getMenuItem()) == null) ? null : menuItem2.mId, str2));
                bVar = (in.swiggy.android.tejas.feature.menu.carousel.model.b) next;
                if (bVar != null) {
                    int iIndexOf2 = cVar.a().a().indexOf(bVar) + 1;
                    in.swiggy.android.analytics.interfaces.a aVar6 = aVar2.f75681a;
                    str = hVar.f69878c;
                    if (StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        str = aVar2.f75682c;
                    }
                    String str5 = str;
                    String str6 = menuItem.mId;
                    String strE2 = in.swiggy.android.widget.menu.horizontal.carousel.compose.factory.a.e(cVar);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    contextMetadata = cVar.getContextMetadata();
                    if (contextMetadata != null) {
                        requestId = contextMetadata.getRequestId();
                    } else {
                        requestId = null;
                    }
                    String widgetId2 = cVar.getWidgetId();
                    aVar7.getClass();
                    aVar6.d(aVar6.s(str5, "click-item-add", str6, iIndexOf2, strE2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2)));
                    aVar2.b.f69854a.a(new h1("compose_menu_dish_add_tap", null, p0.e(new Pair("item_id", str2), new Pair("container_id", cVar2.f75693c)), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.widget.multisizemxn.item.d dVar2 = (in.swiggy.android.widget.multisizemxn.item.d) obj5;
                String str7 = (String) obj4;
                in.swiggy.android.commons.timer.a aVar8 = (in.swiggy.android.commons.timer.a) obj3;
                in.swiggy.android.commons.timer.b bVar3 = (in.swiggy.android.commons.timer.b) obj;
                bVar3.getClass();
                EndAction endAction = ((DynamicValue.Timer) obj2).getTimerInfo().getEndAction();
                String str8 = dVar2.f75917c;
                LinkedHashSet linkedHashSet = dVar2.n;
                in.swiggy.android.listingkit.handlers.c cVar3 = dVar2.b;
                long j2 = bVar3.f31931a;
                long j3 = bVar3.b;
                long j4 = bVar3.f31933d;
                long j5 = bVar3.f31932c;
                int i6 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i6 > 0) {
                    int i7 = (int) j2;
                    int i8 = in.swiggy.android.widgets.multisizemxn.e.num_days;
                    in.swiggy.android.mvvm.services.k kVar = dVar2.f75918d;
                    if (kVar != null) {
                        i2 = i6;
                        strM = kVar.g(new Object[]{Integer.valueOf(i7)}, i8, i7);
                    } else {
                        i2 = i6;
                        Function0 function2 = dVar2.f75920f;
                        if (function2 == null) {
                            throw new Exception("Either resourceService or resourceDelegate not initialized");
                        }
                        strM = ((Resources) function2.invoke()).getQuantityString(i8, i7, Integer.valueOf(i7));
                        strM.getClass();
                    }
                } else {
                    i2 = i6;
                    strM = dVar2.f75916a ? defpackage.w.m(in.swiggy.android.widget.multisizemxn.item.d.d(j5), ":", in.swiggy.android.widget.multisizemxn.item.d.d(j4)) : com.airbnb.lottie.compose.a.n(in.swiggy.android.widget.multisizemxn.item.d.d(j3), ":", in.swiggy.android.widget.multisizemxn.item.d.d(j5), ":", in.swiggy.android.widget.multisizemxn.item.d.d(j4));
                }
                dVar2.e(str7, strM);
                if (i2 > 0 || j3 > 0 || j5 > 0 || j4 > 0) {
                    linkedHashSet.add(str7);
                } else {
                    if (endAction instanceof EndAction.Navigation) {
                        EndAction.Navigation navigation = (EndAction.Navigation) endAction;
                        String link = navigation.getCta().getLink();
                        String strSubstring = "";
                        if (link == null) {
                            link = "";
                        }
                        if (kotlin.text.x.x(link, "swiggy://", false)) {
                            strT = kotlin.text.x.t(link, "swiggy://", "https://www.swiggy.com/", false);
                        } else if (kotlin.text.x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                            strT = kotlin.text.x.t(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                        } else if (kotlin.text.x.x(link, "toing://", false)) {
                            strT = kotlin.text.x.t(link, "toing://", "https://www.swiggy.com/", false);
                        } else {
                            strT = kotlin.text.x.x(link, "instamart://", false) ? kotlin.text.x.t(link, "instamart://", "https://www.swiggy.com/", false) : link;
                        }
                        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                        if (kotlin.text.x.x(link, "swiggy://", false) || kotlin.text.x.x(link, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(link, "instamart://", false) || kotlin.text.x.x(link, "swiggydiners://", false) || kotlin.text.x.x(link, "toing://", false)) {
                            try {
                                int length = link.length();
                                int iQ = StringsKt.Q(link, ':', 0, 6);
                                int i9 = iQ + 2;
                                if (length > i9 && link.charAt(iQ + 1) == '/' && link.charAt(i9) == '/') {
                                    int i10 = iQ + 3;
                                    for (int i11 = i10; i11 < length; i11++) {
                                        char cCharAt = link.charAt(i11);
                                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                            strSubstring = link.substring(i10, i11);
                                        }
                                        break;
                                    }
                                    strSubstring = link.substring(i10, i11);
                                }
                                break;
                            } catch (Exception unused) {
                            }
                        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
                            strSubstring = host;
                        }
                        if (httpUrlV != null) {
                            httpUrlV.query();
                        }
                        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                        } else {
                            new ArrayList(listPathSegments);
                        }
                        if (httpUrlV != null) {
                            httpUrlV.encodedPath();
                        }
                        if (!strSubstring.equals("pageRefresh")) {
                            Function1 function3 = dVar2.f75922h;
                            if (function3 != null) {
                                function3.invoke(navigation.getCta());
                            }
                        } else if (cVar3 != null) {
                            cVar3.x0(navigation.getCta().getLink(), RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                        }
                    } else if (endAction instanceof EndAction.PopUp) {
                        if (cVar3 != null) {
                            cVar3.e0(((EndAction.PopUp) endAction).getPopInfo());
                        }
                    } else if (endAction instanceof EndAction.RemoveWidget) {
                        if (cVar3 != null) {
                            cVar3.i3(str8);
                        }
                    } else if (endAction instanceof EndAction.ScreenRefresh) {
                        if (cVar3 != null) {
                            cVar3.x0(null, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                        }
                    } else if (endAction instanceof EndAction.StaggeredScreenRefresh) {
                        if (cVar3 != null) {
                            cVar3.h1(((EndAction.StaggeredScreenRefresh) endAction).getStaggeredRefreshInfo());
                        }
                    } else if (endAction instanceof EndAction.StaggeredWidgetRefresh) {
                        if (cVar3 != null) {
                            cVar3.T(((EndAction.StaggeredWidgetRefresh) endAction).getStaggeredRefreshInfo(), str8);
                        }
                    } else if (endAction instanceof EndAction.CardRefresh) {
                        if (linkedHashSet.contains(str7) && (function1 = dVar2.f75921g) != null) {
                            function1.invoke(((EndAction.CardRefresh) endAction).getCardRefreshInfo());
                        }
                    } else if (!(endAction instanceof EndAction.None)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    aVar8.a();
                }
                return Unit.f87273a;
            case 4:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new androidx.navigation3.runtime.c((in.swiggy.android.widget.primary.filters.compose.b) obj5, (androidx.compose.foundation.lazy.d0) obj4, (androidx.compose.runtime.h1) obj3, (androidx.compose.runtime.h1) obj2);
            case 5:
                in.swiggy.android.widget.quick.item.compose.factory.c cVar4 = (in.swiggy.android.widget.quick.item.compose.factory.c) obj3;
                String str9 = (String) obj2;
                int iC0 = ((ICartService) obj5).getCart().c0((MenuItem) obj4);
                LinkedHashMap linkedHashMap = cVar4.p;
                Integer num2 = (Integer) linkedHashMap.get(str9);
                if (num2 == null || num2.intValue() != iC0) {
                    linkedHashMap.put(str9, Integer.valueOf(iC0));
                    q0 q0Var = cVar4.w;
                    in.swiggy.android.widget.quick.item.compose.kit.m mVarH = cVar4.h();
                    q0Var.getClass();
                    q0Var.l(null, mVarH);
                }
                if (cVar4.f76503f && iC0 > 0 && (bVar2 = cVar4.f76507j) != null) {
                    ((in.swiggy.android.analytics.interfaces.a) ((dagger.a) cVar4.f76508k.f35722a).get()).k(bVar2);
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.widget.rdg.compose.kit.j jVar2 = (in.swiggy.android.widget.rdg.compose.kit.j) obj5;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                ArrayList arrayList = jVar2.f76660g;
                lVar.n(arrayList.size(), new s0(i4, new in.swiggy.android.widget.grid.open.item.v4.compose.a(12), arrayList), new in.swiggy.address.ui.editaddressV2.j(arrayList, i5), new androidx.compose.runtime.internal.f(new c4(arrayList, (in.swiggy.android.widget.compose.kit.y) obj4, jVar2, (Function0) obj2, (k0) obj3), true, 2039820996));
                return Unit.f87273a;
            case 7:
                Restaurant restaurant = (Restaurant) obj5;
                com.google.android.gms.maps.l lVar2 = (com.google.android.gms.maps.l) obj4;
                String str10 = (String) obj3;
                RIGEntity rIGEntity = (RIGEntity) obj2;
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty() && restaurant.q()) {
                    in.swiggy.android.apputils.usecase.d dVar3 = (in.swiggy.android.apputils.usecase.d) lVar2.f21200i;
                    String str11 = restaurant.mId;
                    str11.getClass();
                    String str12 = restaurant.mName;
                    str12.getClass();
                    dVar3.b(new in.swiggy.android.apputils.usecase.c(str11, str12, restaurant.isPromoted, list, str10, rIGEntity.getWidgetId(), "RigBaseComposeViewModel"));
                }
                return Unit.f87273a;
            case 8:
                Restaurant restaurant2 = (Restaurant) obj5;
                com.moengage.richnotification.internal.builder.d dVar4 = (com.moengage.richnotification.internal.builder.d) obj4;
                String str13 = (String) obj3;
                RIGEntity rIGEntity2 = (RIGEntity) obj2;
                List list2 = (List) obj;
                list2.getClass();
                if (!list2.isEmpty() && restaurant2.q()) {
                    in.swiggy.android.apputils.usecase.d dVar5 = (in.swiggy.android.apputils.usecase.d) dVar4.f24789j;
                    String str14 = restaurant2.mId;
                    str14.getClass();
                    String str15 = restaurant2.mName;
                    str15.getClass();
                    dVar5.b(new in.swiggy.android.apputils.usecase.c(str14, str15, restaurant2.isPromoted, list2, str13, rIGEntity2.getWidgetId(), "RIGViewModel"));
                }
                return Unit.f87273a;
            case 9:
                Function1 function4 = (Function1) obj5;
                Function1 function5 = (Function1) obj4;
                com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) obj3;
                UUID uuid = (UUID) obj2;
                androidx.work.d0 d0Var = (androidx.work.d0) obj;
                if (d0Var != null) {
                    androidx.work.g gVar = d0Var.f12368d;
                    WorkInfo$State workInfo$State = d0Var.b;
                    int i12 = in.swiggy.android.workmanagerutils.a.f79589a[workInfo$State.ordinal()];
                    if (i12 == 1) {
                        function4.invoke(gVar);
                    } else if (i12 == 2 || i12 == 3) {
                        function5.invoke(gVar);
                    }
                    if (workInfo$State.isFinished()) {
                        ((androidx.work.impl.q) fVar.f14457c).f(uuid).removeObservers((FragmentActivity) fVar.b);
                    }
                }
                return Unit.f87273a;
            case 10:
                CroutonView croutonView = (CroutonView) obj5;
                in.swiggy.dls.componentkit.basecrouton.models.j0 j0Var2 = (in.swiggy.dls.componentkit.basecrouton.models.j0) obj4;
                in.swiggy.dls.componentkit.basecrouton.models.i0 i0Var2 = (in.swiggy.dls.componentkit.basecrouton.models.i0) obj3;
                String str16 = (String) obj2;
                Drawable drawable = (Drawable) obj;
                int i13 = CroutonView.f80181i;
                drawable.getClass();
                in.swiggy.dls.componentkit.basecrouton.models.i iVar = croutonView.f80182a;
                if (iVar != null && (i0Var = iVar.f80040f) != null && (j0Var = i0Var.f80054h) != null) {
                    objC = j0Var.f80059a;
                }
                if (!Intrinsics.e(objC, j0Var2.f80059a)) {
                    return Unit.f87273a;
                }
                croutonView.l(i0Var2, str16, drawable);
                return Unit.f87273a;
            case 11:
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj5;
                in.swiggy.android.dls.span.e eVar2 = (in.swiggy.android.dls.span.e) obj4;
                DlsWordEllipsisTextView dlsWordEllipsisTextView = (DlsWordEllipsisTextView) obj2;
                Drawable drawable2 = (Drawable) obj;
                int i14 = OrderTrackingStatusCardView.N;
                drawable2.getClass();
                orderTrackingStatusCardView.p = drawable2;
                orderTrackingStatusCardView.p(drawable2, eVar2, (ImageSpan) ((in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i) ((androidx.camera.core.c) obj3)).f81325e.invoke(drawable2), orderTrackingStatusCardView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                Context context = dlsWordEllipsisTextView.getContext();
                context.getClass();
                dlsWordEllipsisTextView.setPlainEllipsisText(eVar2.a(context));
                return Unit.f87273a;
            case 12:
                in.swiggy.matchhours.ui.compose.g gVar2 = (in.swiggy.matchhours.ui.compose.g) obj4;
                Resources resources = (Resources) obj3;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.matchhours_kit.data.a aVarA = ((in.swiggy.matchhours_kit.state.f) obj5).a();
                String str17 = aVarA.f85351i;
                if (str17 != null) {
                    in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVar3 = aVarA.f85344a;
                    List listF = eVar3 != null ? eVar3.f() : null;
                    if (listF == null) {
                        listF = EmptyList.f87280a;
                    }
                    dVar = new in.swiggy.android.widget.multisizemxn.item.d(gVar2, str17, null, listF, new in.swiggy.android.widget_item_textbanner.c(resources, i5), null, null, MlKitException.CODE_SCANNER_CANCELLED);
                } else {
                    dVar = null;
                }
                in.swiggy.android.composer.common.m mVar = new in.swiggy.android.composer.common.m(25, dVar, h1Var);
                if (dVar != null && (observableField2 = dVar.f75923i) != null) {
                    observableField2.z(mVar);
                }
                if (dVar != null) {
                    dVar.c();
                }
                if (dVar != null && (observableField = dVar.f75923i) != null && (map = (Map) observableField.b) != null) {
                    objC = p0.o(map);
                }
                if (objC == null) {
                    objC = p0.c();
                }
                h1Var.setValue(objC);
                return new androidx.activity.compose.l(i4, dVar, mVar);
            default:
                com.google.android.gms.ads.internal.client.r rVar = (com.google.android.gms.ads.internal.client.r) obj3;
                CoroutineContext coroutineContext = (CoroutineContext) obj2;
                try {
                    ((Ref$IntRef) obj5).f87427a = ((BufferedSource) obj4).read((ByteBuffer) obj);
                    return Unit.f87273a;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    try {
                        kotlin.k kVar2 = Result.b;
                        failure = kotlinx.coroutines.n.r(coroutineContext).q();
                        break;
                    } catch (Throwable th3) {
                        kotlin.k kVar3 = Result.b;
                        failure = new Result.Failure(th3);
                    }
                    kotlin.k kVar4 = Result.b;
                    CancellationException cancellationException = (CancellationException) (failure instanceof Result.Failure ? null : failure);
                    if (cancellationException != null) {
                        th2 = cancellationException;
                    }
                    if (th2 instanceof SocketTimeoutException) {
                        throw io.ktor.client.plugins.g0.a(rVar, (IOException) th2);
                    }
                    throw th2;
                }
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f71980a = i2;
        this.b = obj;
        this.f71982d = obj2;
        this.f71981c = obj3;
        this.f71983e = obj4;
    }

    public /* synthetic */ j(Function1 function1, in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, ICartService iCartService, IFeatureFlags iFeatureFlags) {
        this.f71980a = 1;
        this.b = function1;
        this.f71981c = aVar;
        this.f71982d = iCartService;
        this.f71983e = iFeatureFlags;
    }
}
