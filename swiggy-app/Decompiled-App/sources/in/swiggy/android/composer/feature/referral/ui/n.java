package in.swiggy.android.composer.feature.referral.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.text.contextmenu.internal.n;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.SearchAutoSuggestRoute;
import in.swiggy.android.compose.screen.host.SearchPreSearchRoute;
import in.swiggy.android.compose.screen.host.SearchResultRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.compose.screen.host.c2;
import in.swiggy.android.compose.screen.host.e2;
import in.swiggy.android.compose.screen.host.fe;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.compose.screen.host.l6;
import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.compose.screen.host.x7;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.dagger.a8;
import in.swiggy.android.dagger.b7;
import in.swiggy.android.dagger.c7;
import in.swiggy.android.dagger.c8;
import in.swiggy.android.dagger.d8;
import in.swiggy.android.dagger.f8;
import in.swiggy.android.dagger.g8;
import in.swiggy.android.dagger.g9;
import in.swiggy.android.dagger.h8;
import in.swiggy.android.dagger.i7;
import in.swiggy.android.dagger.i8;
import in.swiggy.android.dagger.j1;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dagger.n7;
import in.swiggy.android.dagger.p6;
import in.swiggy.android.dagger.q8;
import in.swiggy.android.dagger.r2;
import in.swiggy.android.dagger.r7;
import in.swiggy.android.dagger.s2;
import in.swiggy.android.dagger.s7;
import in.swiggy.android.dagger.t2;
import in.swiggy.android.dagger.u2;
import in.swiggy.android.dagger.u7;
import in.swiggy.android.dagger.v2;
import in.swiggy.android.dagger.v8;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dagger.w2;
import in.swiggy.android.dagger.w7;
import in.swiggy.android.dagger.w8;
import in.swiggy.android.dagger.x2;
import in.swiggy.android.dagger.x8;
import in.swiggy.android.dagger.y2;
import in.swiggy.android.dagger.y3;
import in.swiggy.android.dagger.y7;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.dagger.z6;
import in.swiggy.android.dash.photosdetailbottomsheet.PhotosDetailFragment;
import in.swiggy.android.dash.view.dialogs.DoubleActionDialog;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38472a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38473c;

    public /* synthetic */ n(int i2, Object obj, Object obj2) {
        this.f38472a = i2;
        this.f38473c = obj;
        this.b = obj2;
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
    public final Object invoke() {
        String type;
        String link;
        DeInfo deInfo;
        MetaInfo meta;
        ItemInfo itemInfo;
        List listE;
        DeInfo deInfo2;
        String altMobile;
        int i2 = this.f38472a;
        final int i3 = 2;
        int i4 = 4;
        final int i5 = 0;
        String str = "";
        int i6 = 1;
        mobile = null;
        String mobile = null;
        ArrayList arrayList = null;
        Object obj = this.b;
        Object obj2 = this.f38473c;
        switch (i2) {
            case 0:
                a1 a1Var = (a1) obj2;
                Function0 function0 = (Function0) obj;
                a1Var.f38140f.invoke();
                String strO = a1Var.O();
                if (!Intrinsics.e(strO, "ReferralLink") && Intrinsics.e(strO, "ContactAccess")) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.composer.feature.referral.data.p pVar = (in.swiggy.android.composer.feature.referral.data.p) obj2;
                Function0 function1 = (Function0) obj;
                if (Intrinsics.e(pVar != null ? pVar.f38273f : null, "ContactAccess")) {
                    pVar.f38271d.invoke();
                } else if (pVar != null) {
                    pVar.f38272e.invoke();
                }
                function1.invoke();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.composer.feature.referral.data.g0 g0Var = (in.swiggy.android.composer.feature.referral.data.g0) obj2;
                g0Var.f38218e = MastheadContactSynWidget.EXPANDED;
                ((h1) obj).setValue(Boolean.TRUE);
                g0Var.f38222i.invoke(g0Var.b);
                return Unit.f87273a;
            case 3:
                h1 h1Var = (h1) obj;
                List list = ((e1) obj2).f38210m;
                if (list != null) {
                    String str2 = (String) h1Var.getValue();
                    str2.getClass();
                    arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (StringsKt.K(((in.swiggy.android.composer.feature.referral.data.e0) obj3).f38193a, str2, true)) {
                            arrayList.add(obj3);
                        }
                    }
                }
                return arrayList;
            case 4:
                return e.L((SnapshotStateList) obj2, (String) ((h1) obj).getValue());
            case 5:
                ((Function0) obj).invoke();
                ((in.swiggy.android.composer.feature.referral.data.l) obj2).f38249e.invoke();
                return Unit.f87273a;
            case 6:
                ((Function1) obj2).invoke(((in.swiggy.android.composer.feature.settings.ui.state.a) obj).f38887c);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.crosspollination.feature.bottommediasheet.e eVar = (in.swiggy.android.crosspollination.feature.bottommediasheet.e) obj2;
                CTAInfo cTAInfoB = ((in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) obj).b();
                eVar.f39135a.z3();
                Function2 function2 = eVar.f39138e;
                String type2 = cTAInfoB.getType();
                if (type2 == null) {
                    type2 = "";
                }
                String link2 = cTAInfoB.getLink();
                function2.invoke(type2, link2 != null ? link2 : "");
                return Unit.f87273a;
            case 8:
                in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar = (in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a) obj2;
                ((Function0) obj).invoke();
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = aVar.f39134h;
                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar3 = ((in.swiggy.android.crosspollination.feature.bottommediasheet.e) aVar2.f73384d).f39141h;
                in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar4 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) aVar2.f73383c;
                String id = aVar4.getId();
                String str3 = (String) aVar2.b;
                String strH = aVar4.h();
                String widgetId = aVar4.getWidgetId();
                String requestId = aVar4.getRequestId();
                requestId.getClass();
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar3.f39125a;
                String string = new kotlinx.serialization.json.z(kotlin.collections.p0.g(new Pair("engagementId", kotlinx.serialization.json.m.c(str3)), new Pair("Event_type", kotlinx.serialization.json.m.c("Click_cross")))).toString();
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                aVar3.f39125a.d(aVar5.s(strH, "click-animation", id, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
                aVar.f39132f.invoke();
                return Unit.f87273a;
            case 9:
                in.swiggy.android.crosspollination.feature.productexpiryalert.b bVar = (in.swiggy.android.crosspollination.feature.productexpiryalert.b) obj2;
                CTAInfo cTAInfoB2 = ((in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) obj).b();
                bVar.f39165a.S();
                in.swiggy.android.track.v4.viewmodels.m mVar = bVar.f39168e;
                if (cTAInfoB2 == null || (type = cTAInfoB2.getType()) == null) {
                    type = "";
                }
                if (cTAInfoB2 != null && (link = cTAInfoB2.getLink()) != null) {
                    str = link;
                }
                mVar.invoke(type, str);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.mndutils.n nVar = (in.swiggy.android.mndutils.n) obj2;
                final SearchRoute searchRoute = (SearchRoute) obj;
                searchRoute.getClass();
                w1 w1Var = (w1) nVar.b;
                j1 j1Var = (j1) nVar.f57224c;
                x2 x2Var = new x2(w1Var, j1Var, searchRoute, searchRoute);
                in.swiggy.android.compose.search.navigation.c0 c0Var = new in.swiggy.android.compose.search.navigation.c0(searchRoute, (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.widget.compose.factory.a) x2Var.f40545g.get(), x2Var.H0, x2Var.J0, x2Var.M0, (in.swiggy.android.commonapp.search.compose.analytics.a) x2Var.N0.get(), (a2) j1Var.f39788g.get(), (in.swiggy.android.compose.search.navigation.l) x2Var.f40550l.get(), new in.swiggy.android.compose.search.navigation.m(), (in.swiggy.android.compose.search.contract.o) x2Var.O0.get(), new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a((AppCompatActivity) j1Var.f39790i.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get()), new in.swiggy.android.commonapp.search.compose.result.actions.c((AppCompatActivity) j1Var.f39790i.get(), searchRoute, (IMroCartService) w1Var.p0.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get()), (in.swiggy.android.compose.search.result.actions.e) x2Var.P0.get(), (in.swiggy.android.compose.search.result.filters.a) x2Var.f40543e.get(), x2Var.R(), (in.swiggy.android.listingkit.interfaces.k) x2Var.f40548j.get(), (in.swiggy.android.listingkit.interfaces.x) x2Var.R0.get());
                j9 j9Var = (j9) x2Var.i0.get();
                final in.swiggy.android.mndutils.m mVar2 = new in.swiggy.android.mndutils.m(w1Var, j1Var, x2Var);
                final c2 c2Var = (c2) j1Var.f39785d.get();
                c2Var.getClass();
                e2 e2Var = new e2() { // from class: in.swiggy.android.dagger.generated.e
                    @Override // in.swiggy.android.compose.screen.host.e2
                    public final void a(org.jose4j.jwa.e eVar2) {
                        int i7 = i3;
                        int i8 = 2;
                        Object obj4 = mVar2;
                        ComposeHostRoute composeHostRoute = searchRoute;
                        c2 c2Var2 = c2Var;
                        int i9 = 1;
                        switch (i7) {
                            case 0:
                                f fVar = new f(c2Var2, composeHostRoute, (io.ktor.client.plugins.api.c) obj4, i9);
                                eVar2.g(q.a(SearchPreSearchRoute.class), in.swiggy.android.compose.search.navigation.b.f36334d, in.swiggy.android.compose.search.navigation.b.f36335e, new androidx.compose.runtime.internal.f(new n(fVar, 3), true, 538481105));
                                break;
                            case 1:
                                f fVar2 = new f(c2Var2, composeHostRoute, (org.jose4j.jwa.e) obj4, i8);
                                eVar2.g(q.a(SearchResultRoute.class), in.swiggy.android.compose.search.navigation.b.f36336f, in.swiggy.android.compose.search.navigation.b.f36337g, new androidx.compose.runtime.internal.f(new n(fVar2, 4), true, 538481105));
                                break;
                            default:
                                f fVar3 = new f(c2Var2, composeHostRoute, (m) obj4, 0);
                                eVar2.g(q.a(SearchAutoSuggestRoute.class), in.swiggy.android.compose.search.navigation.b.b, in.swiggy.android.compose.search.navigation.b.f36333c, new androidx.compose.runtime.internal.f(new n(fVar3, i8), true, 538481105));
                                break;
                        }
                    }
                };
                final io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(21, w1Var, j1Var, x2Var);
                final c2 c2Var2 = (c2) j1Var.f39785d.get();
                c2Var2.getClass();
                e2 e2Var2 = new e2() { // from class: in.swiggy.android.dagger.generated.e
                    @Override // in.swiggy.android.compose.screen.host.e2
                    public final void a(org.jose4j.jwa.e eVar2) {
                        int i7 = i5;
                        int i8 = 2;
                        Object obj4 = cVar;
                        ComposeHostRoute composeHostRoute = searchRoute;
                        c2 c2Var3 = c2Var2;
                        int i9 = 1;
                        switch (i7) {
                            case 0:
                                f fVar = new f(c2Var3, composeHostRoute, (io.ktor.client.plugins.api.c) obj4, i9);
                                eVar2.g(q.a(SearchPreSearchRoute.class), in.swiggy.android.compose.search.navigation.b.f36334d, in.swiggy.android.compose.search.navigation.b.f36335e, new androidx.compose.runtime.internal.f(new n(fVar, 3), true, 538481105));
                                break;
                            case 1:
                                f fVar2 = new f(c2Var3, composeHostRoute, (org.jose4j.jwa.e) obj4, i8);
                                eVar2.g(q.a(SearchResultRoute.class), in.swiggy.android.compose.search.navigation.b.f36336f, in.swiggy.android.compose.search.navigation.b.f36337g, new androidx.compose.runtime.internal.f(new n(fVar2, 4), true, 538481105));
                                break;
                            default:
                                f fVar3 = new f(c2Var3, composeHostRoute, (m) obj4, 0);
                                eVar2.g(q.a(SearchAutoSuggestRoute.class), in.swiggy.android.compose.search.navigation.b.b, in.swiggy.android.compose.search.navigation.b.f36333c, new androidx.compose.runtime.internal.f(new n(fVar3, i8), true, 538481105));
                                break;
                        }
                    }
                };
                final org.jose4j.jwa.e eVar2 = new org.jose4j.jwa.e(20, w1Var, j1Var, x2Var);
                final c2 c2Var3 = (c2) j1Var.f39785d.get();
                c2Var3.getClass();
                final int i7 = 1;
                return new g2(c0Var, j9Var, ImmutableSet.r(e2Var, e2Var2, new e2() { // from class: in.swiggy.android.dagger.generated.e
                    @Override // in.swiggy.android.compose.screen.host.e2
                    public final void a(org.jose4j.jwa.e eVar3) {
                        int i8 = i7;
                        int i9 = 2;
                        Object obj4 = eVar2;
                        ComposeHostRoute composeHostRoute = searchRoute;
                        c2 c2Var4 = c2Var3;
                        int i10 = 1;
                        switch (i8) {
                            case 0:
                                f fVar = new f(c2Var4, composeHostRoute, (io.ktor.client.plugins.api.c) obj4, i10);
                                eVar3.g(q.a(SearchPreSearchRoute.class), in.swiggy.android.compose.search.navigation.b.f36334d, in.swiggy.android.compose.search.navigation.b.f36335e, new androidx.compose.runtime.internal.f(new n(fVar, 3), true, 538481105));
                                break;
                            case 1:
                                f fVar2 = new f(c2Var4, composeHostRoute, (org.jose4j.jwa.e) obj4, i9);
                                eVar3.g(q.a(SearchResultRoute.class), in.swiggy.android.compose.search.navigation.b.f36336f, in.swiggy.android.compose.search.navigation.b.f36337g, new androidx.compose.runtime.internal.f(new n(fVar2, 4), true, 538481105));
                                break;
                            default:
                                f fVar3 = new f(c2Var4, composeHostRoute, (m) obj4, 0);
                                eVar3.g(q.a(SearchAutoSuggestRoute.class), in.swiggy.android.compose.search.navigation.b.b, in.swiggy.android.compose.search.navigation.b.f36333c, new androidx.compose.runtime.internal.f(new n(fVar3, i9), true, 538481105));
                                break;
                        }
                    }
                }));
            case 11:
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar6 = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj2;
                LandingCollectionRoute landingCollectionRoute = (LandingCollectionRoute) obj;
                landingCollectionRoute.getClass();
                w1 w1Var2 = (w1) aVar6.f73254a;
                j1 j1Var2 = (j1) aVar6.b;
                u2 u2Var = new u2(w1Var2, j1Var2, landingCollectionRoute, landingCollectionRoute);
                return new g2(new l6(landingCollectionRoute, new in.swiggy.android.widget.compose.factory.a(u2Var.w()), (in.swiggy.android.listingkit.interfaces.x) u2Var.u.get(), u2Var.p0, (in.swiggy.android.listingkit.interfaces.k) u2Var.f40370i.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.analytics.impl.a) w1Var2.Q.get(), (in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (in.swiggy.android.feature.payment.services.interfaces.a) w1Var2.U1.get(), (a2) j1Var2.f39788g.get(), (in.swiggy.android.widget.grid.compose.factory.a) u2Var.Z.get(), (in.swiggy.android.navigation.a) j1Var2.G.get(), (i7) u2Var.q0.get(), (c7) u2Var.r0.get(), (p6) u2Var.s0.get(), (n7) u2Var.t0.get(), (z6) u2Var.u0.get(), (in.swiggy.android.widget.dish.compose.kit.t) u2Var.v0.get(), (b7) u2Var.w0.get(), (in.swiggy.android.foodcart.partialcart.d) u2Var.x0.get(), (x7) u2Var.z0.get()), (j9) u2Var.r.get(), EmptySet.f87282a);
            case 12:
                com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) obj2;
                MenuRoute menuRoute = (MenuRoute) obj;
                menuRoute.getClass();
                w1 w1Var3 = (w1) fVar.b;
                j1 j1Var3 = (j1) fVar.f14457c;
                v2 v2Var = new v2(w1Var3, j1Var3, menuRoute, menuRoute);
                return new g2(new fe(menuRoute, new in.swiggy.android.widget.compose.factory.a(v2Var.Q()), v2Var.B0, (in.swiggy.android.listingkit.interfaces.k) v2Var.D.get(), (a2) j1Var3.f39788g.get(), (g8) v2Var.C0.get(), (h8) v2Var.D0.get(), (u7) v2Var.E0.get(), (y7) v2Var.F0.get(), (x8) v2Var.G0.get(), (w8) v2Var.H0.get(), (d8) v2Var.I0.get(), (v8) v2Var.J0.get(), (in.swiggy.android.dagger.x7) v2Var.K0.get(), (a8) v2Var.L0.get(), (w7) v2Var.M0.get(), (c8) v2Var.N0.get(), (r7) v2Var.O0.get(), (in.swiggy.android.widget.dish.compose.kit.t) v2Var.P0.get(), (s7) v2Var.Q0.get(), (f8) v2Var.R0.get(), (p6) v2Var.S0.get(), (q8) v2Var.T0.get(), (z6) v2Var.U0.get(), (i8) v2Var.V0.get(), (SharedPreferences) w1Var3.f40459d.get(), (IFeatureFlags) w1Var3.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (g9) v2Var.W0.get(), (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get()), (j9) v2Var.S.get(), EmptySet.f87282a);
            case 13:
                in.swiggy.android.widget.compact.item.compose.factory.j jVar = (in.swiggy.android.widget.compact.item.compose.factory.j) obj2;
                InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = (InstamartDiscoveryLandingRoute) obj;
                instamartDiscoveryLandingRoute.getClass();
                w1 w1Var4 = (w1) jVar.b;
                j1 j1Var4 = (j1) jVar.f69688c;
                s2 s2Var = new s2(w1Var4, j1Var4, instamartDiscoveryLandingRoute, instamartDiscoveryLandingRoute);
                return new g2(new in.swiggy.android.instamart.discovery.landing.compose.screen.e1(s2Var.I, (in.swiggy.android.couponlessoffers.usecases.a) s2Var.J.get(), new in.swiggy.android.widget.compose.factory.a(s2Var.h()), new in.swiggy.android.accounts.fragmentservices.impl.e((AppCompatActivity) j1Var4.f39790i.get(), (in.swiggy.android.listingkit.interfaces.k) s2Var.n.get(), (in.swiggy.android.imOverlay.dagger.screenNavigation.a) w1Var4.r3.get()), (in.swiggy.android.searchresults.f) s2Var.L.get(), (in.swiggy.android.feature.header.location.a) s2Var.C.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (IFeatureFlags) w1Var4.f40463h.get()), (j9) s2Var.O.get(), EmptySet.f87282a);
            case 14:
                com.google.net.cronet.okhttptransport.b bVar2 = (com.google.net.cronet.okhttptransport.b) obj2;
                RatingRoute ratingRoute = (RatingRoute) obj;
                ratingRoute.getClass();
                w1 w1Var5 = (w1) bVar2.f23455a;
                j1 j1Var5 = (j1) bVar2.b;
                ud udVar = new ud(w1Var5, j1Var5, ratingRoute, ratingRoute);
                return new g2(new in.swiggy.android.rating.compose.screen.g((in.swiggy.android.dagger.o0) udVar.f35728h, (in.swiggy.android.listingkit.interfaces.k) ((dagger.internal.e) udVar.f35729i).get(), (a2) j1Var5.f39788g.get()), (j9) ((dagger.internal.e) udVar.f35730j).get(), EmptySet.f87282a);
            case 15:
                in.swiggy.android.web.intentChooser.b bVar3 = (in.swiggy.android.web.intentChooser.b) obj2;
                GiftCardOrdersRoute giftCardOrdersRoute = (GiftCardOrdersRoute) obj;
                giftCardOrdersRoute.getClass();
                androidx.constraintlayout.core.motion.utils.f fVar2 = new androidx.constraintlayout.core.motion.utils.f((w1) bVar3.b, (j1) bVar3.f68557c, giftCardOrdersRoute, giftCardOrdersRoute);
                return new g2(new in.swiggy.android.compose.instamart.giftcard.orders.b((r2) fVar2.f9035h), (j9) ((dagger.internal.e) fVar2.f9036i).get(), EmptySet.f87282a);
            case 16:
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj2;
                InstamartPrintUploadRoute instamartPrintUploadRoute = (InstamartPrintUploadRoute) obj;
                instamartPrintUploadRoute.getClass();
                w1 w1Var6 = (w1) jVar2.b;
                y3 y3Var = (y3) jVar2.f69783c;
                f2 f2Var = new f2();
                f2Var.f1067a = instamartPrintUploadRoute;
                int i8 = 15;
                f2Var.b = dagger.internal.b.b(new in.swiggy.android.dagger.a2(w1Var6, f2Var, i6, i8));
                f2Var.f1068c = dagger.internal.b.b(new in.swiggy.android.dagger.a2(w1Var6, f2Var, i3, i8));
                f2Var.f1069d = dagger.internal.b.b(new in.swiggy.android.dagger.a2(w1Var6, f2Var, 3, i8));
                f2Var.f1070e = new in.swiggy.android.dagger.a2(w1Var6, f2Var, i5, i8);
                f2Var.f1071f = dagger.internal.b.b(new in.swiggy.android.dagger.a2(w1Var6, f2Var, i4, i8));
                return new g2(new in.swiggy.android.compose.instamart.print.b(instamartPrintUploadRoute, (in.swiggy.android.dagger.a2) f2Var.f1070e, (a2) y3Var.f40617f.get(), (in.swiggy.android.compose.instamart.print.result.b) y3Var.q.get()), (j9) ((dagger.internal.e) f2Var.f1071f).get(), EmptySet.f87282a);
            case 17:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar7 = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) obj2;
                InstamartPrintPreviewRoute instamartPrintPreviewRoute = (InstamartPrintPreviewRoute) obj;
                instamartPrintPreviewRoute.getClass();
                w1 w1Var7 = (w1) aVar7.b;
                y3 y3Var2 = (y3) aVar7.f73123c;
                t2 t2Var = new t2(w1Var7, y3Var2, instamartPrintPreviewRoute, instamartPrintPreviewRoute);
                return new g2(new in.swiggy.android.compose.instamart.print.d((in.swiggy.android.dagger.o0) t2Var.u, (in.swiggy.android.dagger.o0) t2Var.v, (in.swiggy.android.compose.instamart.print.result.b) y3Var2.q.get()), (j9) ((dagger.internal.e) t2Var.t).get(), EmptySet.f87282a);
            case 18:
                in.swiggy.android.mndutils.m mVar3 = (in.swiggy.android.mndutils.m) obj2;
                SearchAutoSuggestRoute searchAutoSuggestRoute = (SearchAutoSuggestRoute) obj;
                searchAutoSuggestRoute.getClass();
                w1 w1Var8 = (w1) mVar3.b;
                x2 x2Var2 = (x2) mVar3.f57184c;
                w2 w2Var = new w2();
                int i9 = 22;
                w2Var.f40469a = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 1, i9));
                w2Var.b = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 4, i9));
                w2Var.f40470c = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 5, i9));
                w2Var.f40471d = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 3, i9));
                w2Var.f40472e = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 2, i9));
                w2Var.f40473f = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 6, i9));
                w2Var.f40474g = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 7, i9));
                w2Var.f40475h = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 8, i9));
                w2Var.f40476i = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 10, i9));
                w2Var.f40477j = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 9, i9));
                w2Var.f40478k = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 11, i9));
                w2Var.f40479l = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 12, i9));
                w2Var.f40480m = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 13, i9));
                w2Var.n = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 14, i9));
                return new g2(new in.swiggy.android.compose.search.navigation.e(searchAutoSuggestRoute, new in.swiggy.android.dagger.o0(w1Var8, x2Var2, w2Var, 0, i9), (in.swiggy.android.widget.compose.factory.a) x2Var2.f40545g.get(), new in.swiggy.android.compose.search.navigation.m(), (in.swiggy.android.compose.search.navigation.l) x2Var2.f40550l.get()), (j9) x2Var2.i0.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                io.ktor.client.plugins.api.c cVar2 = (io.ktor.client.plugins.api.c) obj2;
                SearchPreSearchRoute searchPreSearchRoute = (SearchPreSearchRoute) obj;
                searchPreSearchRoute.getClass();
                w1 w1Var9 = (w1) cVar2.b;
                Object obj4 = cVar2.f85983c;
                x2 x2Var3 = (x2) cVar2.f85984d;
                com.google.android.gms.maps.l lVar = new com.google.android.gms.maps.l();
                lVar.f21193a = w1Var9;
                lVar.b = x2Var3;
                int i10 = 24;
                lVar.f21194c = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 1, i10));
                lVar.f21195d = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 4, i10));
                lVar.f21196e = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 3, i10));
                lVar.f21197f = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 2, i10));
                lVar.f21198g = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 5, i10));
                lVar.f21199h = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 6, i10));
                lVar.f21200i = new in.swiggy.android.dagger.o0(w1Var9, x2Var3, lVar, 0, i10);
                return new g2(new in.swiggy.android.compose.search.navigation.d0(searchPreSearchRoute, (in.swiggy.android.dagger.o0) lVar.f21200i, (in.swiggy.android.widget.compose.factory.a) x2Var3.f40545g.get(), new in.swiggy.android.compose.search.navigation.m(), (in.swiggy.android.compose.search.navigation.l) x2Var3.f40550l.get()), (j9) x2Var3.i0.get());
            case 20:
                org.jose4j.jwa.e eVar3 = (org.jose4j.jwa.e) obj2;
                SearchResultRoute searchResultRoute = (SearchResultRoute) obj;
                searchResultRoute.getClass();
                w1 w1Var10 = (w1) eVar3.b;
                j1 j1Var6 = (j1) eVar3.f90186c;
                x2 x2Var4 = (x2) eVar3.f90187d;
                z2 z2Var = new z2();
                int i11 = 0;
                z2Var.f40674a = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 1, i11));
                z2Var.b = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 2, i11));
                z2Var.f40675c = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 4, i11));
                z2Var.f40676d = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 3, i11));
                z2Var.f40677e = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 5, i11));
                z2Var.f40678f = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 6, i11));
                z2Var.f40679g = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 7, i11));
                z2Var.f40680h = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 8, i11));
                z2Var.f40681i = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 10, i11));
                z2Var.f40682j = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 9, i11));
                z2Var.f40683k = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 11, i11));
                z2Var.f40684l = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 12, i11));
                z2Var.f40685m = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 13, i11));
                z2Var.n = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 15, i11));
                z2Var.o = dagger.internal.b.b(new y2(w1Var10, j1Var6, x2Var4, z2Var, 14, i11));
                y2 y2Var = new y2(w1Var10, j1Var6, x2Var4, z2Var, 0, i11);
                in.swiggy.android.widget.compose.factory.a aVar8 = (in.swiggy.android.widget.compose.factory.a) x2Var4.f40545g.get();
                in.swiggy.android.compose.search.result.filters.a aVar9 = (in.swiggy.android.compose.search.result.filters.a) x2Var4.f40543e.get();
                in.swiggy.android.compose.search.screen.d dVarR = x2Var4.R();
                in.swiggy.android.compose.search.navigation.m mVar4 = new in.swiggy.android.compose.search.navigation.m();
                in.swiggy.android.compose.search.navigation.l lVar2 = (in.swiggy.android.compose.search.navigation.l) x2Var4.f40550l.get();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) x2Var4.f40548j.get();
                AppCompatActivity appCompatActivity = (AppCompatActivity) j1Var6.f39790i.get();
                in.swiggy.android.cartkit.interfaces.a aVar10 = (in.swiggy.android.cartkit.interfaces.a) x2Var4.j0.get();
                j9 j9Var2 = (j9) x2Var4.i0.get();
                Optional optionalEmpty = Optional.empty();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) x2Var4.f40548j.get();
                appCompatActivity.getClass();
                aVar10.getClass();
                j9Var2.getClass();
                optionalEmpty.getClass();
                kVar2.getClass();
                in.swiggy.android.commonapp.navigator.a aVar11 = new in.swiggy.android.commonapp.navigator.a(i4);
                j1 j1Var7 = x2Var4.f40542d;
                in.swiggy.android.commonapp.search.compose.result.veg.d dVar = new in.swiggy.android.commonapp.search.compose.result.veg.d((AppCompatActivity) j1Var7.f39790i.get(), x2Var4.f40540a);
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) j1Var7.f39790i.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) x2Var4.f40548j.get();
                SearchRoute searchRoute2 = x2Var4.f40540a;
                w1 w1Var11 = x2Var4.f40541c;
                return new g2(new in.swiggy.android.compose.search.navigation.j0(searchResultRoute, y2Var, aVar8, aVar9, dVarR, mVar4, lVar2, kVar, aVar11, dVar, new in.swiggy.android.commonapp.search.compose.result.overlays.g(appCompatActivity2, kVar3, searchRoute2, w1Var11.I0(), (IFeatureFlags) w1Var11.f40463h.get()), (in.swiggy.android.listingkit.interfaces.x) x2Var4.R0.get()), (j9) x2Var4.i0.get());
            case 21:
                ((in.swiggy.android.dash.timeline.f) obj2).invoke();
                ((DoubleActionDialog) obj).dismiss();
                return Unit.f87273a;
            case 22:
                ((DoubleActionDialog) obj2).dismiss();
                ((in.swiggy.android.dash.timeline.f) obj).invoke();
                return Unit.f87273a;
            case 23:
                in.swiggy.android.dash.timeline.list.viewModel.r rVar = (in.swiggy.android.dash.timeline.list.viewModel.r) obj2;
                DashItem dashItem = (DashItem) obj;
                in.swiggy.android.dash.timeline.k kVar4 = rVar.E;
                if (kVar4 == null) {
                    Intrinsics.l("timelineFragmentService");
                    throw null;
                }
                String str4 = rVar.D;
                TimelineState timelineState = rVar.x;
                ArrayList arrayList2 = new ArrayList((timelineState == null || (meta = timelineState.getMeta()) == null || (itemInfo = meta.getItemInfo()) == null || (listE = itemInfo.getItemList()) == null) ? EmptyList.f87280a : listE);
                TimelineState timelineState2 = rVar.x;
                if (timelineState2 != null && (deInfo = timelineState2.getDeInfo()) != null) {
                    mobile = deInfo.getMobile();
                }
                kVar4.b(str4, arrayList2, dashItem, mobile);
                return Unit.f87273a;
            case 24:
                ArrayList<? extends Parcelable> arrayList3 = (ArrayList) obj;
                in.swiggy.android.dash.timeline.k kVar5 = ((in.swiggy.android.dash.timeline.list.viewModel.u) obj2).H;
                if (kVar5 == null) {
                    Intrinsics.l("timelineService");
                    throw null;
                }
                FragmentActivity activity = kVar5.f40971a.getActivity();
                if (activity != null) {
                    q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.getClass();
                    if (activity.getSupportFragmentManager().findFragmentByTag("PhotosDetailFragment") == null) {
                        PhotosDetailFragment photosDetailFragment = new PhotosDetailFragment();
                        Bundle bundle = new Bundle();
                        bundle.putParcelableArrayList("arg_image_list", arrayList3);
                        photosDetailFragment.setArguments(bundle);
                        q1VarBeginTransaction.g(in.swiggy.android.commonsui.ui.j.container, photosDetailFragment, "PhotosDetailFragment", 1);
                        q1VarBeginTransaction.d("PhotosDetailFragment");
                    } else {
                        activity.getSupportFragmentManager().popBackStack("PhotosDetailFragment", 0);
                    }
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.dash.timeline.list.viewModel.component.a aVar12 = (in.swiggy.android.dash.timeline.list.viewModel.component.a) obj2;
                TimelineState timelineState3 = (TimelineState) obj;
                aVar12.b.getClass();
                ArrayList arrayListN = in.swiggy.android.commonapp.navigator.d.n(timelineState3);
                in.swiggy.android.dash.timeline.k kVar6 = aVar12.f41000h;
                MetaInfo meta2 = timelineState3.getMeta();
                kVar6.d(arrayListN, meta2 != null ? meta2.getItemInfo() : null);
                return Unit.f87273a;
            case 26:
                in.swiggy.android.dash.timeline.list.viewModel.component.g gVar = (in.swiggy.android.dash.timeline.list.viewModel.component.g) obj2;
                TimelineState timelineState4 = (TimelineState) obj;
                in.swiggy.android.analytics.interfaces.a aVar13 = gVar.f41034d;
                in.swiggy.android.dash.analytics.a aVar14 = gVar.f41036f;
                OrderInfo orderInfo = aVar14.b;
                String str5 = aVar14.f40760a;
                String str6 = aVar14.f40761c;
                aVar13.getClass();
                aVar13.d(aVar13.f(9999, gVar.a(orderInfo), "click-image-card-button", str5, str6));
                gVar.b.getClass();
                ArrayList arrayListN2 = in.swiggy.android.commonapp.navigator.d.n(timelineState4);
                in.swiggy.android.dash.timeline.k kVar7 = gVar.f41037g;
                MetaInfo meta3 = timelineState4.getMeta();
                kVar7.d(arrayListN2, meta3 != null ? meta3.getItemInfo() : null);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.dash.timeline.list.viewModel.component.h) obj2).f41045d.invoke((TimelineState) obj);
                return Unit.f87273a;
            case 28:
                in.swiggy.android.dash.timeline.list.viewModel.component.i iVar = (in.swiggy.android.dash.timeline.list.viewModel.component.i) obj2;
                TimelineState timelineState5 = (TimelineState) obj;
                in.swiggy.android.analytics.interfaces.a aVar15 = iVar.f41051c;
                in.swiggy.android.dash.analytics.a aVar16 = iVar.f41054f;
                OrderInfo orderInfo2 = aVar16.b;
                String str7 = aVar16.f40760a;
                String str8 = aVar16.f40761c;
                aVar15.getClass();
                aVar15.d(aVar15.f(9999, iVar.a(orderInfo2), "click-see-all-items", str7, str8));
                iVar.b.getClass();
                ArrayList arrayListN3 = in.swiggy.android.commonapp.navigator.d.n(timelineState5);
                in.swiggy.android.dash.timeline.k kVar8 = iVar.f41055g;
                MetaInfo meta4 = timelineState5.getMeta();
                kVar8.d(arrayListN3, meta4 != null ? meta4.getItemInfo() : null);
                return Unit.f87273a;
            default:
                TimelineState timelineState6 = (TimelineState) obj;
                Function1 function3 = ((in.swiggy.android.dash.timeline.list.viewModel.component.q) obj2).f41096c;
                DeInfo deInfo3 = timelineState6.getDeInfo();
                if ((deInfo3 != null && (altMobile = deInfo3.getMobile()) != null) || ((deInfo2 = timelineState6.getDeInfo()) != null && (altMobile = deInfo2.getAltMobile()) != null)) {
                    str = altMobile;
                }
                function3.invoke(str);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ n(int i2, Object obj, Function0 function0) {
        this.f38472a = i2;
        this.b = function0;
        this.f38473c = obj;
    }
}
