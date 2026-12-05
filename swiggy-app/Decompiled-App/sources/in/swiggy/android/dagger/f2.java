package in.swiggy.android.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.order.history.IOrderHistoryJsonAPI;
import in.swiggy.android.tejas.feature.order.history.IOrderHistoryProtoAPI;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class f2 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1 f39588a;
    public final e2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g2 f39589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39590d;

    public f2(w1 w1Var, e2 e2Var, g2 g2Var, int i2) {
        this.f39588a = w1Var;
        this.b = e2Var;
        this.f39589c = g2Var;
        this.f39590d = i2;
    }

    public final Object a() {
        e2 e2Var = this.b;
        w1 w1Var = this.f39588a;
        g2 g2Var = this.f39589c;
        int i2 = this.f39590d;
        switch (i2) {
            case 0:
                in.swiggy.android.dodigitalmenu.viewmodel.e0 e0VarC = in.swiggy.android.discovery.utils.cache.k.c((in.swiggy.android.dodigitalmenu.usecase.h) g2Var.f39633e.get(), (in.swiggy.android.dodigitalmenu.usecase.j) g2Var.f39634f.get(), g2Var.x(), g2Var.i(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) g2Var.f39635g.get(), dagger.internal.b.a(g2Var.y), g2Var.d(), (BusinessLine) g2Var.o.get(), e2Var.a(), g2Var.c(), dagger.internal.b.a(w1Var.R8), dagger.internal.b.a(w1Var.S8), dagger.internal.b.a(w1Var.T8));
                g2.a(g2Var, e0VarC);
                return e0VarC;
            case 1:
                return in.swiggy.android.dagger.gifting.a.g(e2Var.a());
            case 2:
                return in.swiggy.android.discovery.utils.cache.k.i(e2Var.a());
            case 3:
                return "DoDigitalMenu";
            case 4:
                return in.swiggy.android.discovery.utils.cache.k.u((String) g2Var.f39635g.get(), (ImmutableMap) g2Var.u(), w1Var.t());
            case 5:
                return g2Var.b();
            case 6:
                return new in.swiggy.android.discovery.navigation.b();
            case 7:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) g2Var.f39638j.get();
                in.swiggy.android.dagger.gifting.a.t(bVar);
                return bVar;
            case 8:
                return in.swiggy.android.discovery.utils.cache.k.n();
            case 9:
                return in.swiggy.android.discovery.utils.cache.k.m();
            case 10:
                return in.swiggy.android.dagger.gifting.a.z();
            case 11:
                return in.swiggy.android.dagger.gifting.a.C();
            case 12:
                return in.swiggy.android.dagger.gifting.a.n();
            case 13:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 14:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 15:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 16:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 17:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 18:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
            case 42:
            case 47:
            case 73:
            case 74:
            case 78:
            case 98:
                return null;
            case 21:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 22:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) g2Var.t());
            case 23:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) g2Var.x.get());
            case 24:
                return in.swiggy.android.widget.grid.rxcards.view.di.a.a(new in.swiggy.android.mxn.feature.floatingwidget.view.a(24), g2Var.q());
            case 25:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) g2Var.f39640l.get());
            case 26:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar2 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) g2Var.J.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                g2Var.n(bVar2);
                return bVar2;
            case 28:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) g2Var.D.f27364a));
            case 29:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) g2Var.H.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 30:
                return new in.swiggy.android.instamart.repository.e(w1Var.G(), g2Var.r(), (in.swiggy.android.tejas.api.c) g2Var.G.get(), g2Var.p(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3), (IFeatureFlags) w1Var.f40463h.get());
            case 31:
                return da.b((fa) w1Var.r8.get());
            case 32:
                return i9.h((fa) w1Var.r8.get());
            case 33:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) g2Var.H.get());
            case 34:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 36:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 37:
                return new in.swiggy.android.listingkit.utils.f(g2Var.o());
            case 38:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 39:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) g2Var.o.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) g2Var.O.get(), ((Boolean) g2Var.P.get()).booleanValue(), (Boolean) g2Var.Q.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) g2Var.R.get());
            case 40:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case RequestError.NO_DEV_KEY /* 41 */:
                return Boolean.FALSE;
            case 43:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 44:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) g2Var.H.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 45:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 46:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) g2Var.z.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                in.swiggy.android.dodigitalmenu.delegates.a aVar = (in.swiggy.android.dodigitalmenu.delegates.a) g2Var.A0.get();
                aVar.getClass();
                return aVar;
            case 49:
                return new in.swiggy.android.dodigitalmenu.delegates.a();
            case 50:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case 51:
                ImmutableSet immutableSetU = ImmutableSet.u((in.swiggy.android.viewmodelfactoryutils.e) g2Var.T1.get(), (in.swiggy.android.viewmodelfactoryutils.e) g2Var.P3.get(), (in.swiggy.android.viewmodelfactoryutils.e) g2Var.R3.get(), (in.swiggy.android.viewmodelfactoryutils.e) g2Var.S3.get(), (in.swiggy.android.viewmodelfactoryutils.e) g2Var.T3.get(), (in.swiggy.android.viewmodelfactoryutils.e) g2Var.f4.get(), (in.swiggy.android.viewmodelfactoryutils.e) g2Var.m5.get());
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) g2Var.C1.f27364a, (String) g2Var.f39635g.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) g2Var.n5.f27364a, (String) g2Var.f39635g.get(), (in.swiggy.android.listingkit.interfaces.e) g2Var.i4.get()));
                dagger.b bVar3 = (dagger.b) g2Var.o5.f27364a;
                w1 w1Var2 = g2Var.b;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar3, (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (String) g2Var.f39635g.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) g2Var.p5.f27364a, (String) g2Var.f39635g.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) g2Var.q5.f27364a, (String) g2Var.f39635g.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var2.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (dagger.b) g2Var.C2.f27364a, (dagger.b) g2Var.E2.f27364a, (dagger.b) g2Var.D2.f27364a, (String) g2Var.f39635g.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, g2Var.e());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), g2Var.e(), g2Var.f()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, g2Var.f());
                ImmutableMap immutableMapA = n0VarA.a();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                String str = (String) g2Var.f39635g.get();
                immutableSetU.getClass();
                immutableMapA.getClass();
                str.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = immutableMapA.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!Intrinsics.e((Class) entry.getKey(), in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetU, linkedHashMap, bVarT, str);
            case 52:
                in.swiggy.android.dodigitalmenu.factories.c cVar = new in.swiggy.android.dodigitalmenu.factories.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mndutils.interfaces.p) g2Var.f39636h.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) g2Var.f39635g.get(), (in.swiggy.android.dodigitalmenu.tooltip.b) e2Var.r.get(), (dagger.b) g2Var.A1.f27364a, (dagger.b) g2Var.C1.f27364a);
                w1 w1Var3 = g2Var.b;
                cVar.f45905h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                cVar.f45906i = (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get();
                return cVar;
            case 53:
                return new in.swiggy.android.dodineoutwidgets.viewmodels.offers.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), new in.swiggy.android.doutils.e((in.swiggy.android.analytics.interfaces.a) g2Var.b.N.get(), 0));
            case 54:
                String str2 = (String) g2Var.f39635g.get();
                return n0.u(str2, str2);
            case 55:
                return new in.swiggy.android.menupage.factories.h((in.swiggy.android.listingkit.interfaces.e) g2Var.W1.get(), (in.swiggy.android.menupage.factories.providers.a) g2Var.U1.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) g2Var.V1.get(), g2Var.g(), (in.swiggy.android.feature.listing.factories.c) g2Var.J3.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) g2Var.K3.f27364a, (dagger.b) g2Var.L3.f27364a, (dagger.b) g2Var.M3.f27364a, (dagger.b) g2Var.N3.f27364a, (dagger.b) g2Var.O3.f27364a);
            case 56:
                return new l7((String) g2Var.f39635g.get(), (in.swiggy.android.menupage.factories.providers.a) g2Var.U1.get(), (in.swiggy.android.menucommons.datamodel.h1) g2Var.V1.get());
            case 57:
                String str3 = (String) g2Var.f39635g.get();
                str3.getClass();
                return new in.swiggy.android.menupage.factories.providers.a(str3);
            case 58:
                return new in.swiggy.android.menucommons.datamodel.h1();
            case 59:
                return new in.swiggy.android.commonapp.search.compose.result.l0(false);
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                String str4 = (String) g2Var.f39635g.get();
                str4.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str4, null, "dish_view", 1);
            case 61:
                return new in.swiggy.android.dish.impl.b((in.swiggy.android.dish.impl.a) g2Var.e2.get(), (in.swiggy.android.menu.impl.a) g2Var.f2.get());
            case 62:
                return new in.swiggy.android.dish.impl.a();
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.menu.impl.a();
            case 64:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 65:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 66:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(g2Var.l2), dagger.internal.b.a(g2Var.p), dagger.internal.b.a(g2Var.s), dagger.internal.b.a(g2Var.q), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(g2Var.r), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 67:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 68:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 69:
                return 0L;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.dish.impl.c();
            case 71:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) g2Var.r2.get();
                dagger.b bVar4 = (dagger.b) g2Var.s2.f27364a;
                dagger.b bVar5 = (dagger.b) g2Var.t2.f27364a;
                dagger.b bVar6 = (dagger.b) g2Var.u2.f27364a;
                dagger.b bVar7 = (dagger.b) g2Var.v2.f27364a;
                String str5 = (String) g2Var.f39635g.get();
                w1 w1Var4 = g2Var.b;
                in.swiggy.android.feature.listing.factories.c cVar2 = new in.swiggy.android.feature.listing.factories.c(eVar, bVar4, bVar5, bVar6, bVar7, str5, (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var4.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.mvvm.e) w1Var4.G5.get(), (in.swiggy.android.mvvm.e) w1Var4.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get(), (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get(), (in.swiggy.android.mndutils.interfaces.p) g2Var.f39636h.get(), (SharedPreferences) w1Var4.f40459d.get(), (io.reactivex.internal.disposables.a) g2Var.f39640l.get(), (String) g2Var.w2.get(), (String) g2Var.x2.get(), (dagger.b) g2Var.o3.f27364a, (dagger.b) g2Var.p3.f27364a, (dagger.b) g2Var.q3.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get(), (MutableLiveData) g2Var.f39641m.get(), w1Var4.j0(), w1Var4.i0(), (IFeatureFlags) w1Var4.f40463h.get(), (dagger.b) g2Var.m3.f27364a, (dagger.b) g2Var.n3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) g2Var.r3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) g2Var.s3.f27364a)), g2Var.v(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) g2Var.u3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) g2Var.v3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) g2Var.w3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) g2Var.z3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) g2Var.A3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) g2Var.B3.f27364a)), g2Var.w(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) g2Var.E3.f27364a, (dagger.b) g2Var.F3.f27364a)), dagger.internal.b.a(g2Var.G3), (dagger.b) g2Var.H3.f27364a, (dagger.b) g2Var.I3.f27364a, (in.swiggy.android.instamart.repository.k) w1Var4.Y.get(), (in.swiggy.android.differentialapps.b) w1Var4.s.get(), w1Var4.t(), (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) g2Var.D.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.listingkit.utils.f(g2Var.o()));
                cVar2.W = (in.swiggy.android.apputils.d0) w1Var4.l3.get();
                return cVar2;
            case 72:
                return new in.swiggy.android.mxn.analytics.c((String) g2Var.f39635g.get());
            case 75:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 76:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 77:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) g2Var.f39635g.get(), dagger.internal.b.a(g2Var.b.N), (String) g2Var.f39635g.get());
            case 79:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) g2Var.s());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 81:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 82:
                g2Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(10);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 83:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) g2Var.t.f27364a, (io.reactivex.internal.disposables.a) g2Var.f39640l.get());
                dVar.f74521e = g2Var.h();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) g2Var.e2.get();
                w1 w1Var5 = g2Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) g2Var.g2.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) g2Var.u.get();
                return dVar;
            case 84:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var.f3.get();
                aVar2.getClass();
                bVar8.b = aVar2;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(1);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var.f3.get();
                aVar3.getClass();
                bVar9.b = aVar3;
                return ImmutableMap.l(rxWidgetType, bVar8, rxWidgetType2, bVar9);
            case 85:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) e2Var.F.get();
                dagger.internal.e eVar2 = g2Var.f39637i;
                w1 w1Var6 = g2Var.b;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar3, jVar, iVar, aVar4, aVar5, (in.swiggy.android.listingkit.interfaces.k) eVar2.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) e2Var.E.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) g2Var.C0.get(), (in.swiggy.android.dishkit.interfaces.a) g2Var.g2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) g2Var.f39640l.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) g2Var.u.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 86:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(1);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var.f3.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var.f3.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar8);
            case 87:
                g2Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                g2 g2Var2 = g2Var.f39632d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var2.f3.get();
                aVar10.getClass();
                cVar4.b = aVar10;
                n0VarA3.b(rxWidgetType5, cVar4);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var2.f3.get();
                aVar11.getClass();
                cVar5.b = aVar11;
                n0VarA3.b(rxWidgetType6, cVar5);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var2.f3.get();
                aVar12.getClass();
                cVar6.b = aVar12;
                n0VarA3.b(rxWidgetType7, cVar6);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var2.f3.get();
                aVar13.getClass();
                cVar7.b = aVar13;
                n0VarA3.b(rxWidgetType8, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(1);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var2.f3.get();
                aVar14.getClass();
                cVar8.b = aVar14;
                n0VarA3.b(rxWidgetType9, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) g2Var2.f3.get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(2));
            case 88:
                g2Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 89:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 90:
                return l0.a();
            case 91:
                w1 w1Var7 = g2Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get()));
            case 92:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 93:
                return new in.swiggy.android.menupage.factories.f((in.swiggy.android.listingkit.interfaces.e) g2Var.W1.get(), (in.swiggy.android.menupage.factories.providers.a) g2Var.U1.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) g2Var.V1.get(), g2Var.g(), (dagger.b) g2Var.Q3.f27364a, (dagger.b) g2Var.L3.f27364a);
            case 94:
                in.swiggy.android.viewmodelfactories.c cVar9 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) g2Var.X1.get(), (in.swiggy.android.listingkit.interfaces.e) g2Var.Y1.get(), (dagger.b) g2Var.Z1.f27364a, (dagger.b) g2Var.a2.f27364a, (dagger.b) g2Var.b2.f27364a, (dagger.b) g2Var.c2.f27364a, (dagger.b) g2Var.h2.f27364a, (io.reactivex.internal.disposables.a) g2Var.f39640l.get(), (dagger.b) g2Var.i2.f27364a, (dagger.b) g2Var.j2.f27364a, (dagger.b) g2Var.m2.f27364a, (dagger.b) g2Var.q2.f27364a, (ICartServiceProvider) e2Var.E.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(g2Var.b.l3);
                return cVar9;
            case 95:
                dagger.internal.e eVar3 = g2Var.r2;
                w1 w1Var8 = g2Var.b;
                in.swiggy.android.feature.listing.factories.c cVar10 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar3.get(), (dagger.b) g2Var.s2.f27364a, (dagger.b) g2Var.t2.f27364a, (dagger.b) g2Var.u2.f27364a, (dagger.b) g2Var.v2.f27364a, (String) g2Var.f39635g.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get(), (in.swiggy.android.mndutils.interfaces.p) g2Var.f39636h.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) g2Var.f39640l.get(), (String) g2Var.w2.get(), (String) g2Var.x2.get(), (dagger.b) g2Var.o3.f27364a, (dagger.b) g2Var.p3.f27364a, (dagger.b) g2Var.q3.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) g2Var.f39641m.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) g2Var.m3.f27364a, (dagger.b) g2Var.n3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) g2Var.r3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) g2Var.s3.f27364a)), g2Var.v(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) g2Var.u3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) g2Var.v3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) g2Var.w3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) g2Var.z3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) g2Var.A3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) g2Var.B3.f27364a)), g2Var.w(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) g2Var.E3.f27364a, (dagger.b) g2Var.F3.f27364a)), dagger.internal.b.a(g2Var.G3), (dagger.b) g2Var.H3.f27364a, (dagger.b) g2Var.I3.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) g2Var.D.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.android.listingkit.utils.f(g2Var.o()));
                cVar10.W = (in.swiggy.android.apputils.d0) w1Var8.l3.get();
                return cVar10;
            case 96:
                return new in.swiggy.android.menupage.factories.e((in.swiggy.android.listingkit.interfaces.e) g2Var.W1.get(), (dagger.b) g2Var.L3.f27364a, (in.swiggy.android.menucommons.datamodel.h1) g2Var.V1.get(), (dagger.b) g2Var.X3.f27364a, (dagger.b) g2Var.a4.f27364a, (dagger.b) g2Var.b4.f27364a, (dagger.b) g2Var.c4.f27364a, (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) g2Var.d4.get(), (io.reactivex.internal.disposables.a) g2Var.f39640l.get(), (FlowContext) g2Var.e4.get());
            case 97:
                return new in.swiggy.android.discovery.scheduler.a();
            case 99:
                return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f39590d;
        int i3 = i2 / 100;
        if (i3 == 0) {
            return a();
        }
        if (i3 != 1) {
            defpackage.e.d(i2);
            return null;
        }
        g2 g2Var = this.f39589c;
        w1 w1Var = this.f39588a;
        switch (i2) {
            case 100:
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                return null;
            case 101:
                in.swiggy.android.feature.listing.factories.f fVar = new in.swiggy.android.feature.listing.factories.f((in.swiggy.android.listingkit.interfaces.e) g2Var.i4.get(), (in.swiggy.android.listingkit.interfaces.e) g2Var.j4.get(), (in.swiggy.android.listingkit.interfaces.k) g2Var.f39637i.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) g2Var.f39635g.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) g2Var.k4.f27364a, (dagger.b) g2Var.F2.f27364a, (dagger.b) g2Var.E2.f27364a, (dagger.b) g2Var.l4.f27364a, (dagger.b) g2Var.m4.f27364a, (dagger.b) g2Var.n4.f27364a, (dagger.b) g2Var.p1.f27364a, (dagger.b) g2Var.o4.f27364a, (dagger.b) g2Var.z4.f27364a, (dagger.b) g2Var.A4.f27364a, (dagger.b) g2Var.B4.f27364a, (dagger.b) g2Var.C4.f27364a, (dagger.b) g2Var.D4.f27364a, (dagger.b) g2Var.E4.f27364a, (dagger.b) g2Var.F4.f27364a, (dagger.b) g2Var.G4.f27364a, (dagger.b) g2Var.H4.f27364a, (dagger.b) g2Var.I4.f27364a, (dagger.b) g2Var.J4.f27364a, (dagger.b) g2Var.K4.f27364a, (dagger.b) g2Var.L4.f27364a, (dagger.b) g2Var.M4.f27364a, (dagger.b) g2Var.N4.f27364a, (dagger.b) g2Var.O4.f27364a, (dagger.b) g2Var.A2.f27364a, (dagger.b) g2Var.P4.f27364a, (dagger.b) g2Var.T4.f27364a, (dagger.b) g2Var.U4.f27364a, (dagger.b) g2Var.V4.f27364a, (dagger.b) g2Var.W4.f27364a, (dagger.b) g2Var.X4.f27364a, (dagger.b) g2Var.Z4.f27364a, (dagger.b) g2Var.y2.f27364a, (dagger.b) g2Var.a5.f27364a, (dagger.b) g2Var.b5.f27364a, (dagger.b) g2Var.f5.f27364a, (dagger.b) g2Var.U2.f27364a, (dagger.b) g2Var.g5.f27364a, (dagger.b) g2Var.h5.f27364a, dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) g2Var.i5.f27364a, (dagger.b) g2Var.j5.f27364a, (dagger.b) g2Var.k5.f27364a, (dagger.b) g2Var.l5.f27364a);
                fVar.f0 = (in.swiggy.android.mxn.grid.nativemxn.j) g2Var.z.get();
                fVar.d0 = (in.swiggy.android.listingkit.handlers.a) g2Var.C0.get();
                fVar.e0 = (in.swiggy.android.listingkit.handlers.c) g2Var.u.get();
                return fVar;
            case 102:
                return new in.swiggy.android.commonapp.search.compose.result.l0((String) g2Var.f39635g.get(), 4, (String) g2Var.h4.get(), (Map) g2Var.g4.get());
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                Map mapB = kotlin.collections.o0.b(new Pair("Source", "DINEOUT_DIGITAL_MENU_NATIVE"));
                com.facebook.appevents.internal.e.i(mapB);
                return mapB;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                return "";
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                String str = (String) g2Var.f39635g.get();
                return m0.z(str, str);
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                cVar.getClass();
                kVar.getClass();
                return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.p.white, new androidx.dynamicanimation.animation.g(4.375f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()).a().intValue(), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), in.swiggy.android.commonsui.ui.g.dimen_19dp, Font.ExtraBold, in.swiggy.android.commonsui.ui.g.dimen_6dp, true);
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(g2Var.x), dagger.internal.b.a(g2Var.R4));
            case 109:
                g2Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 110:
                return new in.swiggy.android.dovoucher.utils.b();
            case 111:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) g2Var.b.G3.get())));
            case 112:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var2 = g2Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) g2Var.f39635g.get(), (Handler) g2Var.d5.get());
            case 113:
                return new Handler(Looper.getMainLooper());
            case 115:
                String str2 = (String) g2Var.f39635g.get();
                in.swiggy.android.feature.listing.factories.c cVar2 = (in.swiggy.android.feature.listing.factories.c) g2Var.J3.get();
                w1 w1Var3 = g2Var.b;
                return new in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a(str2, cVar2, (in.swiggy.android.differentialapps.b) w1Var3.s.get(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get(), (IFeatureFlags) w1Var3.f40463h.get());
            case 116:
                return new in.swiggy.android.dodigitalmenu.navigator.d((String) g2Var.f39635g.get());
            case 117:
                return new in.swiggy.android.dodigitalmenu.curation.f((in.swiggy.android.dodigitalmenu.mapper.c) w1Var.Ub.get(), (in.swiggy.android.dodigitalmenu.curation.r) g2Var.z5.get(), new in.swiggy.android.dodigitalmenu.curation.c(), (IFeatureFlags) w1Var.f40463h.get());
            case 118:
                return new in.swiggy.android.dodigitalmenu.curation.r((in.swiggy.android.dodigitalmenu.curation.o) g2Var.u5.get(), (in.swiggy.android.dodigitalmenu.curation.l) g2Var.w5.get(), (in.swiggy.android.ondevicellm.food.i) g2Var.x5.get(), (in.swiggy.android.dodigitalmenu.curation.q) g2Var.y5.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 119:
                g2Var.getClass();
                w1 w1Var4 = g2Var.b;
                Retrofit retrofit = (Retrofit) w1Var4.Z2.get();
                in.swiggy.android.tejas.feature.order.history.c cVar3 = in.swiggy.android.tejas.feature.order.history.c.INSTANCE;
                cVar3.getClass();
                retrofit.getClass();
                Object objCreate = retrofit.create(IOrderHistoryJsonAPI.class);
                objCreate.getClass();
                Retrofit retrofit3 = (Retrofit) w1Var4.Z2.get();
                cVar3.getClass();
                retrofit3.getClass();
                Object objCreate2 = retrofit3.create(IOrderHistoryProtoAPI.class);
                objCreate2.getClass();
                return new in.swiggy.android.dodigitalmenu.curation.o(new in.swiggy.android.tejas.feature.order.history.b((IOrderHistoryJsonAPI) objCreate, (IOrderHistoryProtoAPI) objCreate2, (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get()), new in.swiggy.android.tejas.feature.order.history.transformer.a(new in.swiggy.android.tejas.feature.order.history.transformer.b()));
            case 120:
                return new in.swiggy.android.dodigitalmenu.curation.l((in.swiggy.android.dodigitalmenu.api.a) g2Var.v5.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get());
            case 121:
                Retrofit.Builder builderF0 = w1Var.F0();
                in.swiggy.android.tejas.api.a aVar = (in.swiggy.android.tejas.api.a) w1Var.F.get();
                aVar.getClass();
                ((in.swiggy.android.dependencyconfig.b) aVar).a();
                Retrofit retrofitBuild = builderF0.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT).build();
                retrofitBuild.getClass();
                in.swiggy.android.dodigitalmenu.api.a aVar2 = (in.swiggy.android.dodigitalmenu.api.a) retrofitBuild.create(in.swiggy.android.dodigitalmenu.api.a.class);
                com.facebook.appevents.internal.e.i(aVar2);
                return aVar2;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                Lazy lazy = in.swiggy.android.ondevicellm.food.i.f61146c;
                in.swiggy.android.ondevicellm.food.i iVarT = in.swiggy.android.menupage.fragment.g.t();
                com.facebook.appevents.internal.e.i(iVarT);
                return iVarT;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                return new in.swiggy.android.dodigitalmenu.curation.q((SharedPreferences) w1Var.f40459d.get());
            case 124:
                in.swiggy.android.feature.web.a aVar3 = (in.swiggy.android.feature.web.a) w1Var.e1.get();
                DoDigitalMenuFragment doDigitalMenuFragment = g2Var.f39630a;
                in.swiggy.android.deeplink.c cVar4 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                aVar3.getClass();
                doDigitalMenuFragment.getClass();
                cVar4.getClass();
                sharedPreferences.getClass();
                aVar4.getClass();
                return new in.swiggy.android.discovery.services.a(aVar3, doDigitalMenuFragment, cVar4, sharedPreferences, "", aVar4);
            default:
                defpackage.e.d(i2);
                return null;
        }
    }
}
