package in.swiggy.android.widget_item_textbanner;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.camera.camera2.internal.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.h;
import androidx.work.impl.model.p;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveCompactItemWithValueOffer;
import in.swiggy.android.widgetitem.dishfirst.v;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.databinding.r1;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealGuestCountWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.BuyDealGuestCountWidgetV2;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotTabLayoutView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DineCashVoucherCardView;
import in.swiggy.dls.do_component_kit.vouchercard.ui.VoucherCardView;
import in.swiggy.dls.im.componentkit.VideoFeedScrollIndicatorView;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.grouporder.e;
import io.ktor.utils.io.m;
import java.io.InputStream;
import java.util.Collection;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.x;
import kotlinx.coroutines.o0;
import kotlinx.datetime.internal.format.parser.f;
import kotlinx.datetime.internal.format.parser.o;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.g;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79402a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f79402a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String screenName;
        String clickObjectName;
        String widgetId;
        Map<String, String> mapC;
        Integer position;
        int i2 = this.f79402a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                TextBannerEntity textBannerEntity = dVar.f79403a;
                AnalyticsData analyticsData = textBannerEntity.getData().getAnalyticsData();
                in.swiggy.android.analytics.interfaces.a aVar = dVar.f79410i;
                if (aVar == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = dVar.f79404c;
                }
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click-text-banner";
                }
                if (analyticsData == null || (widgetId = analyticsData.getValue()) == null) {
                    widgetId = textBannerEntity.getData().getWidgetId();
                }
                int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? dVar.b : position.intValue();
                String strB = dVar.b(analyticsData != null ? analyticsData.getContext() : null);
                if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                    mapC = dVar.c();
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, widgetId, iIntValue, strB, mapC);
                in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f79410i;
                if (aVar2 == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                aVar2.d(cVarS);
                k kVar = dVar.f79409h;
                if (kVar != null) {
                    kVar.c(null, "deeplink", textBannerEntity.getData().getCta());
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 1:
                v vVar = (v) obj;
                ICartServiceProvider iCartServiceProvider = vVar.f79508a;
                String str = vVar.f79512f.mId;
                str.getClass();
                return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
            case 2:
                androidx.camera.view.c cVar = (androidx.camera.view.c) obj;
                ICartServiceProvider iCartServiceProvider2 = (ICartServiceProvider) cVar.f1977c;
                String str2 = ((ListingMenuItem) cVar.b).getRestaurant().mId;
                str2.getClass();
                return iCartServiceProvider2.getCartService(new CartServiceProviderContext(str2, null, 2, null));
            case 3:
                ConstraintLayout constraintLayout = ((RecommendedDishFirstImmersiveCompactItemWithValueOffer) obj).f79469e.n.f80721a;
                constraintLayout.getClass();
                return constraintLayout;
            case 4:
                return new ObservableField(((in.swiggy.android.widgetviewmodels.search.presearchquery.d) obj).c().f(in.swiggy.android.widgetviewmodels.b.im_search_stroke));
            case 5:
                NudgeCallOutView nudgeCallOutView = (NudgeCallOutView) obj;
                int i3 = NudgeCallOutView.f79723i;
                nudgeCallOutView.setVisibility(8);
                nudgeCallOutView.f79728f = null;
                return Unit.f87273a;
            case 6:
                ((in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.d) obj).u.f10142e.performClick();
                return Unit.f87273a;
            case 7:
                return PayModalOfferWidget.l((PayModalOfferWidget) obj);
            case 8:
                return (r1) h.d(LayoutInflater.from((Context) ((com.google.android.material.datepicker.c) obj).b), i.dls_ck_overflow_item, null, false, null);
            case 9:
                return SearchBarItem.m((SearchBarItem) obj);
            case 10:
                ((in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.a) obj).a();
                return Unit.f87273a;
            case 11:
                int i4 = BuyDealGuestCountWidget.f82597d;
                return new in.swiggy.dls.common_component_kit.util.a(((BuyDealGuestCountWidgetV2) ((BuyDealGuestCountWidget) obj)).getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_10dp), 14);
            case 12:
                BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = ((BuyDealDateSlotWidget) obj).f82624e.A;
                buyDealSlotTabLayoutView.getClass();
                return buyDealSlotTabLayoutView;
            case 13:
                in.swiggy.dls.componentkit.snackbar.helpers.c cVar2 = DineCashVoucherCardView.f83336c;
                ((in.swiggy.dls.do_component_kit.vouchercard.datamodel.a) obj).q.invoke();
                return Unit.f87273a;
            case 14:
                int i5 = VoucherCardView.f83338j;
                ((in.swiggy.dls.do_component_kit.vouchercard.datamodel.d) obj).f83310l.invoke();
                return Unit.f87273a;
            case 15:
                int i6 = VideoFeedScrollIndicatorView.f83417f;
                return Float.valueOf(((VideoFeedScrollIndicatorView) obj).getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_28dp));
            case 16:
                FrameLayout frameLayout = (FrameLayout) obj;
                int i7 = InstamartCartCroutonV2.M;
                ViewParent parent = frameLayout.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup == null) {
                    return null;
                }
                viewGroup.removeView(frameLayout);
                return Unit.f87273a;
            case 17:
                in.swiggy.dls.im.componentkit.items.selectButton.c cVar3 = (in.swiggy.dls.im.componentkit.items.selectButton.c) obj;
                int i8 = SelectableButton.f83992d;
                int i9 = in.swiggy.dls.im.componentkit.items.selectButton.b.b[cVar3.f83997a.ordinal()];
                if (i9 == 1) {
                    cVar3.f83998c.invoke();
                } else if (i9 != 2) {
                    if (i9 != 3) {
                        p.j();
                        return null;
                    }
                    cVar3.f83998c.invoke();
                } else {
                    cVar3.f83999d.invoke();
                }
                return Unit.f87273a;
            case 18:
                ((in.swiggy.grouporder.states.a) obj).b.invoke();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((e) obj).invoke();
                return Unit.f87273a;
            case 20:
                ((in.swiggy.grouporder.states.d) obj).f84555f.invoke();
                return Unit.f87273a;
            case 21:
                return new in.swiggy.localsearch.text.synonyms.c((Collection) obj);
            case 22:
                Resources resources = (Resources) obj;
                resources.getClass();
                return resources;
            case 23:
                io.ktor.client.plugins.e eVar = (io.ktor.client.plugins.e) ((io.ktor.http.content.c) obj);
                switch (eVar.f86004a) {
                    case 0:
                        return (m) eVar.f86006d;
                    default:
                        InputStream inputStream = (InputStream) eVar.f86006d;
                        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                        kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
                        io.ktor.http.cio.d dVar3 = io.ktor.utils.io.pool.a.f86413a;
                        inputStream.getClass();
                        dVar2.getClass();
                        dVar3.getClass();
                        int i10 = kotlinx.io.d.f88437a;
                        return new io.ktor.utils.io.jvm.javaio.b(new kotlinx.io.c(inputStream), dVar2);
                }
            case 24:
                return ((Iterable) obj).iterator();
            case 25:
                return ((x) obj).f87462a.findJavaDeclaration();
            case 26:
                return "Unexpected end of input: yet to parse ".concat(((f) obj).b());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return l.t(new StringBuilder("Unexpected end of input: yet to parse '"), ((o) obj).f88389a, '\'');
            case 28:
                kotlinx.serialization.d dVar4 = (kotlinx.serialization.d) obj;
                g gVarV = com.facebook.internal.x.v("kotlinx.serialization.Polymorphic", kotlinx.serialization.descriptors.c.b, new SerialDescriptor[0], new in.swiggy.dls.componentkit.orderitemcard.ui.c(dVar4, 24));
                kotlin.reflect.c cVar4 = dVar4.f88464a;
                cVar4.getClass();
                return new kotlinx.serialization.descriptors.b(gVarV, cVar4);
            default:
                return Http2Connection.sendDegradedPingLater$lambda$1((Http2Connection) obj);
        }
    }
}
