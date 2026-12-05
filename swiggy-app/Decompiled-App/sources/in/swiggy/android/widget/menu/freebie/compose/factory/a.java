package in.swiggy.android.widget.menu.freebie.compose.factory;

import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.composer.gapbuffer.changelist.m0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.meals.compose.factory.f;
import in.swiggy.android.widget.menu.freebie.compose.kit.MenuFreebieDietaryType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.freebieItem.model.b f75310a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ICartService f75312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.faq.compose.a f75313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f75316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f75317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.disposables.a f75318j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f75319k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f75320l;

    public a(in.swiggy.android.tejas.feature.menu.freebieItem.model.b bVar, int i2, String str, ICartService iCartService, String str2, String str3, in.swiggy.android.widget.faq.compose.a aVar, String str4, in.swiggy.android.analytics.interfaces.a aVar2) {
        in.swiggy.android.tejas.generic.datamodel.a minCartAmount;
        ListingMenuItem data;
        iCartService.getClass();
        str4.getClass();
        aVar2.getClass();
        this.f75310a = bVar;
        this.b = i2;
        this.f75311c = str;
        this.f75312d = iCartService;
        this.f75313e = aVar;
        this.f75314f = str4;
        this.f75315g = aVar2;
        MenuItemV2Entity item = bVar.a().getItem();
        MenuItem menuItem = (item == null || (data = item.getData()) == null) ? null : data.getMenuItem();
        in.swiggy.android.tejas.feature.menu.freebieItem.model.c freebieOffer = bVar.a().getFreebieOffer();
        this.f75316h = (freebieOffer == null || (minCartAmount = freebieOffer.getMinCartAmount()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : minCartAmount.a() / 100.0d;
        this.f75318j = new io.reactivex.disposables.a();
        String widgetId = bVar.getWidgetId();
        widgetId = (StringsKt.T(widgetId) || widgetId.equals("null")) ? null : widgetId;
        widgetId = widgetId == null ? l.i(i2, "menu_freebie_") : widgetId;
        String str5 = menuItem != null ? menuItem.mName : null;
        String str6 = str5 == null ? "" : str5;
        String strH = menuItem != null ? menuItem.h() : null;
        String str7 = strH == null ? "" : strH;
        String strG = g();
        String strR = menuItem != null ? menuItem.r() : null;
        MenuFreebieDietaryType menuFreebieDietaryType = (Intrinsics.e(strR, MenuItem.VEG) || strR == null) ? MenuFreebieDietaryType.VEG : MenuFreebieDietaryType.NON_VEG;
        q0 q0VarA = i.a(new in.swiggy.android.widget.menu.freebie.compose.kit.b(widgetId, new k2(1.0f), l2.b, new in.swiggy.android.widget.menu.freebie.compose.kit.a(str2, str6, str7, strG, str3, menuFreebieDietaryType)));
        this.f75319k = q0VarA;
        this.f75320l = i.d(q0VarA);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        this.f75318j.e();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f75320l;
    }

    public final String g() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f75312d.getCart();
        boolean zE = Intrinsics.e(cart.g0(), this.f75311c);
        double d2 = this.f75316h;
        return (!zE || cart.l() < d2) ? (String) this.f75313e.invoke(s.q(d2)) : this.f75314f;
    }

    public final void h() {
        q0 q0Var = this.f75319k;
        Object value = q0Var.getValue();
        value.getClass();
        in.swiggy.android.widget.menu.freebie.compose.kit.b bVar = (in.swiggy.android.widget.menu.freebie.compose.kit.b) value;
        String strG = g();
        in.swiggy.android.widget.menu.freebie.compose.kit.a aVar = bVar.f75333f;
        if (Intrinsics.e(aVar.f75327d, strG)) {
            return;
        }
        String str = aVar.f75325a;
        String str2 = aVar.b;
        String str3 = aVar.f75326c;
        String str4 = aVar.f75328e;
        MenuFreebieDietaryType menuFreebieDietaryType = aVar.f75329f;
        strG.getClass();
        menuFreebieDietaryType.getClass();
        in.swiggy.android.widget.menu.freebie.compose.kit.a aVar2 = new in.swiggy.android.widget.menu.freebie.compose.kit.a(str, str2, str3, strG, str4, menuFreebieDietaryType);
        String str5 = bVar.f75330c;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = bVar.f75331d;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar4 = bVar.f75332e;
        str5.getClass();
        aVar3.getClass();
        aVar4.getClass();
        in.swiggy.android.widget.menu.freebie.compose.kit.b bVar2 = new in.swiggy.android.widget.menu.freebie.compose.kit.b(str5, aVar3, aVar4, aVar2);
        q0Var.getClass();
        q0Var.l(null, bVar2);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        io.reactivex.disposables.a aVar = this.f75318j;
        int i2 = 0;
        if (!aVar.b) {
            synchronized (aVar) {
                try {
                    if (!aVar.b) {
                        m0 m0Var = aVar.f86432a;
                        i2 = m0Var != null ? m0Var.b : 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (i2 > 0) {
            return;
        }
        this.f75318j.b(this.f75312d.subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.widget.faq.compose.a(this, 27), 26), new in.swiggy.android.widget.dish.compose.factory.d(7, new f(8))));
        h();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String impressionObjectName;
        if (this.f75317i) {
            return;
        }
        this.f75317i = true;
        in.swiggy.android.tejas.feature.menu.freebieItem.model.b bVar = this.f75310a;
        AnalyticsData analyticsData = bVar.getAnalyticsData();
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        String screenName = analyticsData.getScreenName();
        if (screenName == null) {
            screenName = "menu";
        }
        String str = screenName;
        String value = analyticsData.getValue();
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : this.b;
        String context = analyticsData.getContext();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData == null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = bVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = bVar.getWidgetId();
            aVar.getClass();
            extraData = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f75315g;
        aVar2.a(aVar2.s(str, impressionObjectName, value, iIntValue, context, extraData));
    }
}
