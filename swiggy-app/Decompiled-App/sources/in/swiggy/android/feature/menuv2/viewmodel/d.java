package in.swiggy.android.feature.menuv2.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.base.h {
    public static final /* synthetic */ int R = 0;
    public final ObservableBoolean A;
    public final TextColor B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public final ObservableBoolean I;
    public final io.reactivex.processors.c J;
    public LambdaSubscriber K;
    public Restaurant L;
    public LambdaSubscriber M;
    public IMroCartService N;
    public ConsumerSingleObserver O;
    public double P;
    public Map Q;
    public final in.swiggy.android.dish.impl.c v;
    public final io.reactivex.disposables.a w;
    public final in.swiggy.android.menu.impl.a x;
    public final in.swiggy.android.tejas.feature.relevance.b y;
    public final in.swiggy.grouporder.a z;

    public d(in.swiggy.android.dish.impl.c cVar, io.reactivex.disposables.a aVar, in.swiggy.android.menu.impl.a aVar2, in.swiggy.android.tejas.feature.relevance.b bVar, in.swiggy.grouporder.a aVar3) {
        aVar.getClass();
        bVar.getClass();
        aVar3.getClass();
        this.v = cVar;
        this.w = aVar;
        this.x = aVar2;
        this.y = bVar;
        this.z = aVar3;
        this.A = new ObservableBoolean(false);
        TextColor textColorI4 = i4("text_highest_emphasis");
        this.B = textColorI4;
        this.C = new ObservableField("");
        this.D = new ObservableField(textColorI4);
        this.E = new ObservableField("");
        this.F = new ObservableField(textColorI4);
        this.G = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableBoolean(false);
        this.J = new io.reactivex.processors.c();
    }

    public static TextColor i4(String str) {
        String strF = p.f(str);
        if (strF == null) {
            strF = "text_highest_emphasis";
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public final ICartService h4() {
        String str;
        Restaurant restaurant = this.L;
        String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        IMroCartService iMroCartService = this.N;
        if (iMroCartService != null) {
            return CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(string, null, 2, null));
        }
        Intrinsics.l("cartServiceProvider");
        throw null;
    }

    public final void j4(ListingCardEntity listingCardEntity) {
        in.swiggy.android.tejas.feature.menu.cartreject.model.c cVarA;
        TextMessage textMessageA;
        String text;
        Map<String, String> mapC;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.cartreject.model.b) {
            in.swiggy.android.tejas.feature.menu.cartreject.model.b bVar = (in.swiggy.android.tejas.feature.menu.cartreject.model.b) listingCardEntity;
            AnalyticsData analyticsData = bVar.getAnalyticsData();
            Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
            if (extraData == null || extraData.isEmpty()) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = bVar.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = bVar.getWidgetId();
                aVar.getClass();
                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            } else {
                AnalyticsData analyticsData2 = bVar.getAnalyticsData();
                mapC = analyticsData2 != null ? analyticsData2.getExtraData() : null;
            }
            this.Q = mapC;
        }
        if (listingCardEntity.getData() instanceof in.swiggy.android.tejas.feature.menu.cartreject.model.a) {
            Object data = listingCardEntity.getData();
            in.swiggy.android.tejas.feature.menu.cartreject.model.a aVar2 = data instanceof in.swiggy.android.tejas.feature.menu.cartreject.model.a ? (in.swiggy.android.tejas.feature.menu.cartreject.model.a) data : null;
            if (aVar2 == null || (cVarA = aVar2.a()) == null || (textMessageA = cVarA.a()) == null || (text = textMessageA.getText()) == null || StringsKt.T(text)) {
                return;
            }
            TextMessage textMessageB = cVarA.b();
            String text2 = textMessageA.getText();
            if (text2 == null) {
                text2 = "";
            }
            this.C.f(text2);
            this.D.f(i4(textMessageA.getColor()));
            String text3 = textMessageB != null ? textMessageB.getText() : null;
            if (text3 != null && !StringsKt.T(text3)) {
                this.G.f(true);
                this.E.f(textMessageB != null ? textMessageB.getText() : null);
                this.F.f(i4(textMessageB != null ? textMessageB.getColor() : null));
            }
            l4();
            n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuCartRejectViewModel$handleMenuUnserviceableChanges$$inlined$delayOnUiThread$1(null, this), 2);
        }
    }

    public final boolean k4() {
        Relevance relevance;
        String sectionId;
        Restaurant restaurant = this.L;
        return (restaurant == null || (relevance = restaurant.relevance) == null || (sectionId = relevance.getSectionId()) == null || StringsKt.T(sectionId) || relevance.getType() != RelevanceType.MENU_CART_REJECT) ? false : true;
    }

    public final void l4() {
        in.swiggy.android.analytics.gtm.c cVarF;
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = (String) this.C.b;
        if (str3 == null) {
            str3 = "";
        }
        String strR = com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        Map map = this.Q;
        if (map == null || map.isEmpty()) {
            in.swiggy.android.analytics.interfaces.a aVarB5 = b4();
            Restaurant restaurant = this.L;
            cVarF = aVarB5.f(9999, "menu", "impression-toast-cart-reject", (restaurant == null || (str = restaurant.mId) == null) ? "-" : str, strR);
        } else {
            in.swiggy.android.analytics.interfaces.a aVarB6 = b4();
            Restaurant restaurant2 = this.L;
            cVarF = aVarB6.s("menu", "impression-toast-cart-reject", (restaurant2 == null || (str2 = restaurant2.mId) == null) ? "-" : str2, 9999, strR, this.Q);
        }
        aVarB4.a(cVarF);
    }

    public final void m4() {
        LambdaSubscriber lambdaSubscriber = this.M;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        io.reactivex.disposables.b bVarL = h4().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new b(3, new a(this, 1)), new b(4, new c(1)));
        this.M = (LambdaSubscriber) bVarL;
        this.w.b(bVarL);
    }
}
