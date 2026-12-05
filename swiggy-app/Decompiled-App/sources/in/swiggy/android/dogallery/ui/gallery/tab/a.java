package in.swiggy.android.dogallery.ui.gallery.tab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import androidx.compose.animation.core.o1;
import androidx.compose.animation.p;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.a1;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.s0;
import androidx.core.view.d1;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import com.facebook.appevents.iap.t;
import com.google.android.material.card.MaterialCardView;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.blpathways.tutorial.d;
import in.swiggy.android.commonsui.ui.databinding.j;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.compose.screen.host.j1;
import in.swiggy.android.compose.screen.host.z0;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListHalfCardFragment;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressResponsePayload;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.dns.h;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.launch.model.consumable.Disposition;
import in.swiggy.android.widget.background.layout.compose.factory.i;
import in.swiggy.android.widget.cart.crouton.compose.u;
import in.swiggy.android.widget.compose.kit.r;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.discovery.card.compose.kit.s;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.android.widget.menu.header.compose.g0;
import in.swiggy.android.widget.menu.header.compose.h0;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderLoyaltyVariant;
import in.swiggy.android.widget.menu.header.compose.kit.e1;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.g;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.componentkit.tabs.TabsComponentV2;
import in.swiggy.dls.componentkit.tabs.k;
import in.swiggy.dls.componentkit.tabs.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47120a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f47120a = i2;
        this.b = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        ValueAnimator valueAnimator;
        View viewFindViewById;
        TabsComponentV2 tabsComponentV2 = (TabsComponentV2) this.b;
        View view = (View) obj;
        int iIntValue = ((Integer) obj3).intValue();
        int i2 = TabsComponentV2.f82121k;
        view.getClass();
        ((k) obj2).getClass();
        int i3 = tabsComponentV2.f82129i;
        j jVar = tabsComponentV2.f82124d;
        if (tabsComponentV2.f82123c != iIntValue) {
            RecyclerView recyclerView = (RecyclerView) jVar.f32420c;
            MaterialCardView materialCardView = (MaterialCardView) jVar.f32421d;
            FrameLayout frameLayout = (FrameLayout) jVar.f32424g;
            v0 adapter = recyclerView.getAdapter();
            adapter.getClass();
            n nVar = (n) adapter;
            ArrayList arrayList = nVar.f82164d;
            ((k) arrayList.get(iIntValue)).b().invoke();
            if (tabsComponentV2.f82123c != -1) {
                nVar.f82166f = iIntValue;
                nVar.i(iIntValue);
                nVar.i(tabsComponentV2.f82123c);
            }
            f.Z(materialCardView, ((k) arrayList.get(iIntValue)).c().f82160e, materialCardView.getResources().getDimensionPixelSize(e.dls_ck_dimen_1dp));
            frameLayout.setVisibility(0);
            materialCardView.setVisibility(0);
            View view2 = tabsComponentV2.b;
            if (view2 != null && (viewFindViewById = view2.findViewById(g.sliding_strip)) != null) {
                viewFindViewById.setVisibility(4);
            }
            frameLayout.setPadding(iIntValue == 0 ? tabsComponentV2.f82130j : 0, frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return null;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).width = (view.getWidth() + i3) - (tabsComponentV2.f82125e * 2);
            frameLayout.setLayoutParams(eVar);
            ValueAnimator valueAnimator2 = tabsComponentV2.f82122a;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = tabsComponentV2.f82122a) != null) {
                valueAnimator.cancel();
            }
            View view3 = tabsComponentV2.b;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view3 != null ? view3.getX() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (view.getX() + tabsComponentV2.f82125e) - (i3 / 2));
            valueAnimatorOfFloat.setDuration(tabsComponentV2.f82128h);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new d1(8, (Object) tabsComponentV2, (Object) valueAnimatorOfFloat));
            valueAnimatorOfFloat.addListener(new d(tabsComponentV2, view, iIntValue, 3));
            tabsComponentV2.f82122a = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v16 */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
        in.swiggy.android.floatingcta.kit.b bVar;
        String screenName;
        ObservableInt observableInt;
        EditAddressRequestPayload editAddressRequestPayload;
        SwiggyLynxWebView swiggyLynxWebView;
        SwiggyLynxWebView swiggyLynxWebView2;
        boolean z;
        i0 i0Var;
        long jD;
        boolean z2;
        int i2;
        q qVarC;
        ?? r7;
        long jC;
        String str;
        boolean z3;
        i0 i0Var2;
        boolean z4;
        boolean z5;
        TextColor textColor;
        String name;
        ValueAnimator valueAnimator;
        View viewFindViewById;
        int i3 = this.f47120a;
        w wVar = w.f3660a;
        float x = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj4 = l.f6605a;
        int i4 = 2;
        Object obj5 = this.b;
        switch (i3) {
            case 0:
                Integer num = (Integer) obj;
                num.getClass();
                List list = (List) obj2;
                String str2 = (String) obj3;
                int i5 = DineoutGalleryTabFragment.C0;
                list.getClass();
                v vVar = ((DineoutGalleryTabFragment) obj5).A0;
                if (vVar != null) {
                    vVar.invoke(num, list, str2);
                }
                return Unit.f87273a;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                ChangeWebViewHeightType changeWebViewHeightType = (ChangeWebViewHeightType) obj2;
                Function0 function0 = (Function0) obj3;
                in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
                changeWebViewHeightType.getClass();
                function0.getClass();
                ((in.swiggy.android.foodcart.c) obj5).a(iIntValue, changeWebViewHeightType, function0);
                return Unit.f87273a;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                in.swiggy.android.compose.screen.host.k kVar = ((in.swiggy.android.foodcart.partialcart.e) obj5).f51198k;
                if (kVar != null) {
                    j1 j1Var = kVar.f35140a;
                    q0 q0Var = j1Var.g3;
                    z0 z0Var = new z0(iIntValue2, zBooleanValue, zBooleanValue2);
                    q0Var.getClass();
                    q0Var.l(null, z0Var);
                    if (j1Var.n3 && (bVar = (in.swiggy.android.floatingcta.kit.b) j1Var.m3.getF87262a()) != null) {
                        bVar.i(((z0) q0Var.getValue()).f35958a, ((z0) q0Var.getValue()).b);
                    }
                }
                return Unit.f87273a;
            case 3:
                ShoppingListHalfCardFragment shoppingListHalfCardFragment = (ShoppingListHalfCardFragment) obj5;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                in.swiggy.android.composer.feature.shoppingList.data.b bVar2 = (in.swiggy.android.composer.feature.shoppingList.data.b) shoppingListHalfCardFragment.R.getF87262a();
                bVar2.getClass();
                i0 i0Var3 = (i0) ((m) obj2);
                boolean zI = i0Var3.i(shoppingListHalfCardFragment);
                Object objU = i0Var3.U();
                if (zI || objU == obj4) {
                    objU = new in.swiggy.android.imshoppinglist.fragments.d(shoppingListHalfCardFragment, 6);
                    i0Var3.t0(objU);
                }
                Function0 function1 = (Function0) objU;
                boolean zI2 = i0Var3.i(shoppingListHalfCardFragment);
                Object objU2 = i0Var3.U();
                if (zI2 || objU2 == obj4) {
                    objU2 = new in.swiggy.android.imshoppinglist.fragments.d(shoppingListHalfCardFragment, 0);
                    i0Var3.t0(objU2);
                }
                Function0 function2 = (Function0) objU2;
                boolean zI3 = i0Var3.i(shoppingListHalfCardFragment);
                Object objU3 = i0Var3.U();
                if (zI3 || objU3 == obj4) {
                    objU3 = new in.swiggy.android.imshoppinglist.fragments.d(shoppingListHalfCardFragment, 1);
                    i0Var3.t0(objU3);
                }
                Function0 function3 = (Function0) objU3;
                boolean zI4 = i0Var3.i(shoppingListHalfCardFragment);
                Object objU4 = i0Var3.U();
                if (zI4 || objU4 == obj4) {
                    objU4 = new in.swiggy.android.imshoppinglist.fragments.d(shoppingListHalfCardFragment, 2);
                    i0Var3.t0(objU4);
                }
                in.swiggy.android.composer.feature.shoppingList.ui.a.d(bVar2, function1, function2, function3, (Function0) objU4, i0Var3, 0);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g gVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) obj5;
                int iIntValue3 = ((Integer) obj).intValue();
                String str3 = (String) obj2;
                Boolean bool = (Boolean) obj3;
                boolean zBooleanValue3 = bool.booleanValue();
                EntityInfoWithMastheadData entityInfoWithMastheadData = gVar.f58526a;
                AnalyticsData analyticsData = gVar.f58527c;
                ArrayList arrayList = gVar.p;
                ArrayList arrayList2 = gVar.o;
                List list2 = gVar.f58530f;
                int size = iIntValue3 % (list2 != null ? list2.size() : 0);
                List list3 = gVar.f58530f;
                in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar = list3 != null ? (in.swiggy.dls.componentkit.rdpmasthead.datamodels.c) CollectionsKt.W(size, list3) : null;
                if (cVar != null) {
                    String str4 = cVar.b;
                    if ((!arrayList2.contains(str4) || !zBooleanValue3) && (!arrayList.contains(str4) || zBooleanValue3)) {
                        if (zBooleanValue3) {
                            arrayList2.add(str4);
                        } else {
                            arrayList.add(str4);
                        }
                        if (!zBooleanValue3) {
                            in.swiggy.android.analytics.newrelic.b bVar3 = gVar.n;
                            if (bVar3 == null) {
                                Intrinsics.l("newrelicUtils");
                                throw null;
                            }
                            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                                screenName = "DO-Detail";
                            }
                            if (str3 == null) {
                                str3 = "Unknown Error";
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f58537m;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            bVar3.a("do_detail_masthead_image_load_error", p0.i(new Pair("screen_name", screenName), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, entityInfoWithMastheadData.getEntityId()), new Pair("imageId", str4), new Pair("errorMsg", str3), new Pair("networkStatus", Boolean.valueOf(((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()))));
                        }
                        gVar.Q0().a(gVar.Q0().f(iIntValue3, analyticsData != null ? analyticsData.getScreenName() : null, "entity_image", analyticsData != null ? analyticsData.getValue() : null, JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("imageCount", Integer.valueOf(entityInfoWithMastheadData.getMediaFiles().size())), new Pair("imageId", str4), new Pair("tag", cVar.f81627d), new Pair("renderFlag", bool))))));
                    }
                }
                return Unit.f87273a;
            case 5:
                Context context = (Context) obj;
                String str5 = (String) obj2;
                String str6 = (String) obj3;
                context.getClass();
                str5.getClass();
                str6.getClass();
                VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                SharedPreferences sharedPreferences = ((in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) obj5).q;
                if (sharedPreferences != null) {
                    return videoPlayerUtil.providesMediaSource(context, sharedPreferences, str5, str6);
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 6:
                in.swiggy.android.dagger.generated.d dVar = (in.swiggy.android.dagger.generated.d) obj5;
                RatingRoute ratingRoute = (RatingRoute) obj;
                m mVar = (m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ratingRoute.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ((i0) mVar).g(ratingRoute) : ((i0) mVar).i(ratingRoute) ? 4 : 2;
                }
                i0 i0Var4 = (i0) mVar;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    boolean zG = i0Var4.g(ratingRoute.f34558e);
                    Object objU5 = i0Var4.U();
                    if (zG || objU5 == obj4) {
                        objU5 = dVar.a(ratingRoute);
                        i0Var4.t0(objU5);
                    }
                    g2 g2Var = (g2) objU5;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var.b), androidx.compose.runtime.internal.g.d(1222100507, new in.swiggy.android.compose.instamart.print.a(g2Var, 2), i0Var4), i0Var4, 56);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 7:
                ReelsFragment reelsFragment = (ReelsFragment) obj5;
                long jLongValue = ((Long) obj).longValue();
                long jLongValue2 = ((Long) obj2).longValue();
                int iIntValue5 = ((Integer) obj3).intValue();
                int i6 = ReelsFragment.V1;
                if (jLongValue2 > 0) {
                    int i7 = (int) ((jLongValue * 100) / jLongValue2);
                    Object objW = CollectionsKt.W(iIntValue5, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                    in.swiggy.android.reels.viewmodel.b bVar4 = objW instanceof in.swiggy.android.reels.viewmodel.b ? (in.swiggy.android.reels.viewmodel.b) objW : null;
                    if (bVar4 != null && (observableInt = bVar4.z) != null) {
                        observableInt.f(i7);
                    }
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.swiggylynx.plugin.addressplugin.d dVar2 = (in.swiggy.android.swiggylynx.plugin.addressplugin.d) obj5;
                Address address = (Address) obj;
                OperationType operationType = (OperationType) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                address.getClass();
                operationType.getClass();
                if (iIntValue6 == 1) {
                    EditAddressResponsePayload editAddressResponsePayload = new EditAddressResponsePayload(address.t1(), operationType);
                    String str7 = dVar2.f64980j;
                    if (str7 != null && (swiggyLynxWebView2 = dVar2.f64978h) != null) {
                        swiggyLynxWebView2.b(str7, 0, null, editAddressResponsePayload, EditAddressResponsePayload.INSTANCE.serializer());
                    }
                } else {
                    String str8 = dVar2.f64980j;
                    if (str8 != null && (editAddressRequestPayload = dVar2.f64979i) != null && (swiggyLynxWebView = dVar2.f64978h) != null) {
                        swiggyLynxWebView.b(str8, 0, null, editAddressRequestPayload, EditAddressRequestPayload.INSTANCE.serializer());
                    }
                }
                return Unit.f87273a;
            case 9:
                SwiggyLynxWebView swiggyLynxWebView3 = (SwiggyLynxWebView) obj5;
                String str9 = (String) obj2;
                final Function1 function4 = (Function1) obj3;
                ((String) obj).getClass();
                str9.getClass();
                function4.getClass();
                ValueCallback<String> valueCallback = new ValueCallback() { // from class: in.swiggy.android.swiggylynx.ui.s
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj6) {
                        function4.invoke((String) obj6);
                    }
                };
                swiggyLynxWebView3.getClass();
                swiggyLynxWebView3.evaluateJavascript("javascript:try{" + str9 + "}catch(error){}", valueCallback);
                return Unit.f87273a;
            case 10:
                Integer num2 = (Integer) obj;
                String str10 = (String) obj2;
                Integer num3 = (Integer) obj3;
                h.a aVar2 = h.Companion;
                num2.getClass();
                int iIntValue7 = num2.intValue();
                str10.getClass();
                num3.getClass();
                ((h) obj5).d(iIntValue7, num3.intValue(), str10);
                return Unit.f87273a;
            case 11:
                int iIntValue8 = ((Integer) obj).intValue();
                String str11 = (String) obj2;
                int[] iArr = (int[]) obj3;
                str11.getClass();
                iArr.getClass();
                return Boolean.valueOf(((ArrayList) obj5).add(new Disposition(iIntValue8, str11, iArr)));
            case 12:
                ((Integer) obj3).intValue();
                ((p) obj).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.d((in.swiggy.android.track.v4.data.trackactions.f) obj5, (m) obj2, 0);
                return Unit.f87273a;
            case 13:
                ((Integer) obj3).intValue();
                ((p) obj).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.a((in.swiggy.android.track.v4.data.trackactions.c) obj5, (m) obj2, 0);
                return Unit.f87273a;
            case 14:
                String str12 = (String) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                int iIntValue10 = ((Integer) obj3).intValue();
                str12.getClass();
                return r.a(iIntValue9, iIntValue10, 240, ((in.swiggy.android.commons.utils.contextservice.b) ((i) obj5).b).r(), str12, false, false, false, false);
            case 15:
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) obj5;
                m mVar2 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                if (hVar == null) {
                    i0Var = (i0) mVar2;
                    i0Var.j0(-108002027);
                    z = false;
                } else {
                    z = false;
                    i0Var = (i0) mVar2;
                    i0Var.j0(-108002026);
                    u.c(hVar, n2.e(nVar, 1.0f), i0Var, 48);
                }
                i0Var.s(z);
                return Unit.f87273a;
            case 16:
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                in.swiggy.android.widget.cart.crouton.compose.kit.e eVar = ((in.swiggy.android.widget.cart.crouton.compose.kit.l) obj5).f69202e;
                i0 i0Var5 = (i0) ((m) obj2);
                if (eVar == null) {
                    i0Var5.j0(-959006214);
                } else {
                    i0Var5.j0(-959006213);
                    float f2 = in.swiggy.android.widget.cart.crouton.compose.d.n;
                    androidx.transition.h.g(eVar, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.widget.cart.crouton.compose.d.f69139m, 2), i0Var5, 48);
                }
                i0Var5.s(false);
                return Unit.f87273a;
            case 17:
                s sVar = (s) obj5;
                m mVar3 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                coil.compose.l.a(sVar != null ? sVar.f70472c : null, null, n2.f3607c, null, null, o.f7679a, null, mVar3, 1573296, 952);
                return Unit.f87273a;
            case 18:
                j0 j0Var = (j0) obj5;
                in.swiggy.android.dls.compose.textview.a aVar3 = (in.swiggy.android.dls.compose.textview.a) obj;
                m mVar4 = (m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                aVar3.getClass();
                androidx.compose.ui.text.d dVar3 = aVar3.f44532a;
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= (iIntValue11 & 8) == 0 ? ((i0) mVar4).g(aVar3) : ((i0) mVar4).i(aVar3) ? 4 : 2;
                }
                i0 i0Var6 = (i0) mVar4;
                if (i0Var6.Z(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    String str13 = j0Var.b;
                    if (str13 != null) {
                        if (StringsKt.T(str13)) {
                            str13 = null;
                        }
                        if (str13 != null) {
                            dVar3.b(t.w(str13));
                        }
                    }
                    String str14 = j0Var.f70905c;
                    String str15 = (str14 == null || StringsKt.T(str14)) ? null : str14;
                    if (str15 == null) {
                        i0Var6.j0(-738042881);
                        i0Var6.s(false);
                    } else {
                        i0Var6.j0(-738042880);
                        if (aVar3.b() > 0) {
                            String str16 = j0Var.b;
                            if (!(str16 != null && x.p(str16, " ", false))) {
                                dVar3.c(" ");
                            }
                        }
                        int iB = aVar3.b();
                        androidx.compose.ui.text.h hVarW = t.w(str15);
                        androidx.compose.ui.text.d dVar4 = new androidx.compose.ui.text.d();
                        dVar4.b(hVarW);
                        dVar4.a(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61439), 0, dVar4.f8393a.length());
                        dVar3.b(dVar4.j());
                        aVar3.a(TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, iB, aVar3.b(), i0Var6, 32822 | ((iIntValue11 << 12) & 57344));
                        i0Var6.s(false);
                    }
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj5;
                m mVar5 = (m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((a1) obj).getClass();
                i0 i0Var7 = (i0) mVar5;
                if (i0Var7.Z(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    fVar.invoke(i0Var7, 6);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            case 20:
                String str17 = (String) obj;
                str17.getClass();
                ((y) obj5).f69998a.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.i(str17, ((Boolean) obj2).booleanValue(), (in.swiggy.android.widget.menu.filter.badge.compose.kit.a) obj3));
                return Unit.f87273a;
            case 21:
                e1 e1Var = (e1) obj5;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                m mVar6 = (m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= ((i0) mVar6).g(yVar) ? 4 : 2;
                }
                i0 i0Var8 = (i0) mVar6;
                if (i0Var8.Z(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar5 = (androidx.compose.ui.unit.d) i0Var8.k(i1.f8066h);
                    float fV0 = dVar5.v0(((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar.d() - 100.0f))).f8729a);
                    float fV1 = dVar5.v0(yVar.d());
                    MenuHeaderLoyaltyVariant menuHeaderLoyaltyVariant = e1Var.f75511c;
                    String str18 = e1Var.b;
                    boolean z6 = e1Var.f75514f;
                    String str19 = e1Var.f75510a;
                    String str20 = e1Var.f75515g;
                    String str21 = e1Var.f75513e;
                    MenuHeaderLoyaltyVariant menuHeaderLoyaltyVariant2 = MenuHeaderLoyaltyVariant.OfferPack;
                    if (menuHeaderLoyaltyVariant == menuHeaderLoyaltyVariant2) {
                        i0Var8.j0(-1054863915);
                        jD = androidx.compose.ui.text.android.k.e(TextColor.COLOR_PRIMARY_ONE_BLCK, i0Var8);
                        i0Var8.s(false);
                    } else {
                        i0Var8.j0(-1054792987);
                        i0Var8.j0(468356887);
                        jD = com.airbnb.lottie.compose.a.D(i0Var8, false, (in.swiggy.android.dls.compose.theme.w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                    }
                    long j2 = jD;
                    if (StringsKt.T(str21)) {
                        z2 = false;
                        i0Var8.j0(-1138493545);
                    } else {
                        i0Var8.j0(-1054672645);
                        coil.compose.l.a(h0.c0((Context) i0Var8.k(AndroidCompositionLocals_androidKt.b), str21), null, wVar.b(nVar), null, null, o.f7684g, null, i0Var8, 1572912, 952);
                        z2 = false;
                    }
                    i0Var8.s(z2);
                    q qVarE = n2.e(nVar, 1.0f);
                    if (StringsKt.T(str21)) {
                        i0Var8.j0(-1054198004);
                        i0Var8.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var8.s(false);
                        qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(wVar2.Q1()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(menuHeaderLoyaltyVariant == menuHeaderLoyaltyVariant2 ? 0.1f : 0.08f, j2, 14))), fV0, fV1, 8), null, 6);
                        i2 = 0;
                        i0Var8.s(false);
                    } else {
                        i2 = 0;
                        i0Var8.j0(-1053226433);
                        i0Var8.s(false);
                        qVarC = nVar;
                    }
                    q qVarThen = qVarE.then(qVarC);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, i2);
                    int iHashCode = Long.hashCode(i0Var8.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var8.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var8, qVarThen);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function5);
                    } else {
                        i0Var8.w0();
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var8, a0VarA, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var8, kVarM, function7);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function8 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var8, numValueOf, function8);
                    Function1 function9 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var8, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var8, qVarD, function10);
                    q qVarG = n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f);
                    if (menuHeaderLoyaltyVariant == menuHeaderLoyaltyVariant2) {
                        i0Var8.j0(-781921557);
                        i0Var8.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b);
                        r7 = 0;
                        i0Var8.s(false);
                        jC = wVar3.Q0();
                        i0Var8.s(false);
                    } else {
                        r7 = 0;
                        i0Var8.j0(-781817335);
                        i0Var8.s(false);
                        jC = androidx.compose.ui.graphics.a0.c(0.16f, j2, 14);
                    }
                    androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(jC, i0Var8, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var8.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var8.s(r7);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(a0.j(a0VarM, new androidx.compose.ui.graphics.a0(wVar4.Q1())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var8, r7);
                    q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 16.0f, 8.0f, 16.0f, 11.0f);
                    i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var8, 48);
                    int iHashCode2 = Long.hashCode(i0Var8.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var8.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var8, qVarN);
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function5);
                    } else {
                        i0Var8.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var8, i2VarA, function6);
                    androidx.compose.runtime.j.r(i0Var8, kVarM2, function7);
                    androidx.activity.a.u(iHashCode2, i0Var8, function8, i0Var8, function9);
                    androidx.compose.runtime.j.r(i0Var8, qVarD2, function10);
                    androidx.compose.ui.layout.n nVar2 = o.b;
                    if (!z6 || StringsKt.T(str20)) {
                        if (StringsKt.T(str19)) {
                            str = str19;
                            z3 = false;
                            i0Var8.j0(1843798769);
                        } else {
                            i0Var8.j0(1931258325);
                            str = str19;
                            coil.compose.l.a(h0.c0((Context) i0Var8.k(AndroidCompositionLocals_androidKt.b), str), null, n2.g(n2.s(nVar, 40.0f), 18.0f), null, null, nVar2, null, i0Var8, 1573296, 952);
                            z3 = false;
                        }
                        i0Var8.s(z3);
                        i0Var2 = i0Var8;
                    } else {
                        i0Var8.j0(1930445164);
                        com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str20), null, i0Var8, 0, 62);
                        com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var8, 958);
                        com.airbnb.lottie.j jVarC = lVarG.getValue();
                        q qVarG2 = n2.g(n2.s(nVar, 40.0f), 18.0f);
                        boolean zG2 = i0Var8.g(fVarA);
                        Object objU6 = i0Var8.U();
                        if (zG2 || objU6 == obj4) {
                            objU6 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 17);
                            i0Var8.t0(objU6);
                        }
                        com.airbnb.lottie.compose.c.c(jVarC, (Function0) objU6, qVarG2, false, false, false, false, null, false, null, null, nVar2, false, false, null, null, false, i0Var8, 384, 48, 129016);
                        i0 i0Var9 = i0Var8;
                        i0Var9.s(false);
                        str = str19;
                        i0Var2 = i0Var9;
                    }
                    if ((!z6 || StringsKt.T(str20)) && StringsKt.T(str)) {
                        z4 = false;
                        i0Var2.j0(1843798769);
                    } else {
                        x0.t(i0Var2, 1931839048, nVar, 6.0f, i0Var2);
                        z4 = false;
                    }
                    i0Var2.s(z4);
                    if (StringsKt.T(r3)) {
                        z5 = false;
                        i0Var2.j0(1843798769);
                    } else {
                        i0Var2.j0(1932138043);
                        TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                        String str22 = e1Var.f75512d;
                        int i8 = g0.b[menuHeaderLoyaltyVariant.ordinal()];
                        if (i8 == 1 || i8 == 2) {
                            textColor = TextColor.COLOR_PRIMARY;
                        } else if (i8 == 3) {
                            textColor = TextColor.COLOR_PRIMARY_ONE_BLCK;
                        } else {
                            if (i8 != 4) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            textColor = TextColor.COLOR_PRIMARY;
                        }
                        com.facebook.internal.x.g(str18, textStyleV2, h0.j0(str22, textColor), new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597488, 0, 8096);
                        z5 = false;
                    }
                    i0Var2.s(z5);
                    i0Var2.s(true);
                    i0Var2.s(true);
                } else {
                    i0Var8.c0();
                }
                return Unit.f87273a;
            case 22:
                in.swiggy.android.widget.multisizemxn.item.g gVar2 = (in.swiggy.android.widget.multisizemxn.item.g) obj5;
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ((Long) obj2).getClass();
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj3;
                gVar2.C = zBooleanValue4;
                if (zBooleanValue4) {
                    if (jVar != null) {
                        gVar2.B = (long) jVar.b();
                    }
                    return Unit.f87273a;
                }
                if (in.swiggy.android.widget.multisizemxn.item.g.class.isAnonymousClass()) {
                    name = in.swiggy.android.widget.multisizemxn.item.g.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = in.swiggy.android.widget.multisizemxn.item.g.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.e(name, "Lottie composition failed to load");
                return Unit.f87273a;
            case 23:
                l2 l2Var = (l2) obj5;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                m mVar7 = (m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue14 & 6) == 0) {
                    iIntValue14 |= ((i0) mVar7).g(yVar2) ? 4 : 2;
                }
                i0 i0Var10 = (i0) mVar7;
                if (i0Var10.Z(iIntValue14 & 1, (iIntValue14 & 19) != 18)) {
                    float fD = yVar2.d() - 90.0f;
                    q qVarA = wVar.a(n2.g(n2.e(nVar, 1.0f), 1.0f), androidx.compose.ui.b.f6884g);
                    i0Var10.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var10.k(z2Var);
                    i0Var10.s(false);
                    long jW1 = wVar5.w1();
                    u0 u0Var = androidx.compose.ui.graphics.i0.b;
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA, jW1, u0Var), i0Var10, 0);
                    boolean zG3 = i0Var10.g(l2Var) | i0Var10.d(fD);
                    Object objU7 = i0Var10.U();
                    if (zG3 || objU7 == obj4) {
                        objU7 = new o1(l2Var, fD, 10);
                        i0Var10.t0(objU7);
                    }
                    q qVarG3 = n2.g(n2.s(n1.f(nVar, (Function1) objU7), 90.0f), 1.5f);
                    i0Var10.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var10.k(z2Var);
                    i0Var10.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG3, wVar6.B(), u0Var), i0Var10, 0);
                } else {
                    i0Var10.c0();
                }
                return Unit.f87273a;
            case 24:
                TabsComponent tabsComponent = (TabsComponent) obj5;
                View view = (View) obj;
                int iIntValue15 = ((Integer) obj3).intValue();
                int i9 = TabsComponent.f82112j;
                view.getClass();
                ((k) obj2).getClass();
                in.swiggy.android.dls.databinding.e eVar2 = tabsComponent.f82115d;
                if (tabsComponent.f82114c != iIntValue15) {
                    RecyclerView recyclerView = (RecyclerView) eVar2.f44985d;
                    MaterialCardView materialCardView = (MaterialCardView) eVar2.f44986e;
                    v0 adapter = recyclerView.getAdapter();
                    adapter.getClass();
                    n nVar3 = (n) adapter;
                    ArrayList arrayList3 = nVar3.f82164d;
                    ((k) arrayList3.get(iIntValue15)).b().invoke();
                    int i10 = tabsComponent.f82114c;
                    if (i10 != -1) {
                        nVar3.f82166f = iIntValue15;
                        nVar3.i(i10);
                        nVar3.i(iIntValue15);
                    }
                    f.Z(materialCardView, ((k) arrayList3.get(iIntValue15)).c().f82160e, materialCardView.getResources().getDimensionPixelSize(e.dls_ck_dimen_1dp));
                    materialCardView.setVisibility(0);
                    View view2 = tabsComponent.b;
                    if (view2 != null && (viewFindViewById = view2.findViewById(g.sliding_strip)) != null) {
                        viewFindViewById.setVisibility(4);
                    }
                    ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
                    if (layoutParams == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return null;
                    }
                    layoutParams.width = view.getWidth();
                    materialCardView.setLayoutParams(layoutParams);
                    ValueAnimator valueAnimator2 = tabsComponent.f82113a;
                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = tabsComponent.f82113a) != null) {
                        valueAnimator.cancel();
                    }
                    View view3 = tabsComponent.b;
                    if (view3 != null) {
                        x = view3.getX();
                    }
                    float x2 = view.getX();
                    ViewParent parent = view.getParent();
                    parent.getClass();
                    ViewGroup.LayoutParams layoutParams2 = ((ViewGroup) parent).getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(x, x2 + (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0));
                    valueAnimatorOfFloat.setDuration(tabsComponent.f82120i);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.addUpdateListener(new d1(7, (Object) tabsComponent, (Object) valueAnimatorOfFloat));
                    valueAnimatorOfFloat.addListener(new d(tabsComponent, view, iIntValue15, i4));
                    tabsComponent.f82113a = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                }
                return Unit.f87273a;
            case 25:
                return a(obj, obj2, obj3);
            default:
                ((in.swiggy.dls.componentkit.orderitemcard.ui.c) obj5).invoke((Throwable) obj);
                return Unit.f87273a;
        }
    }
}
