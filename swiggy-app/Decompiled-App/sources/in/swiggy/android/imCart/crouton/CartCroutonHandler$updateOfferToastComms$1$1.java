package in.swiggy.android.imCart.crouton;

import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.OfferToastCta;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.CartCroutonHandler$updateOfferToastComms$1$1", f = "CartCroutonHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartCroutonHandler$updateOfferToastComms$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OfferToastInfo f52028a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f52029c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartCroutonHandler$updateOfferToastComms$1$1(OfferToastInfo offerToastInfo, f fVar, q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52028a = offerToastInfo;
        this.b = fVar;
        this.f52029c = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartCroutonHandler$updateOfferToastComms$1$1(this.f52028a, this.b, this.f52029c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartCroutonHandler$updateOfferToastComms$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:44:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x015f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HashMap map;
        AnalyticsData analyticsData;
        l lVar;
        ObservableBoolean observableBoolean;
        Integer timeout;
        long jIntValue;
        String icon;
        String text;
        boolean z;
        String text2;
        OfferToastCta cta;
        String text3;
        OfferToastCta cta2;
        String link;
        Map<String, String> extraData;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        OfferToastInfo offerToastInfo = this.f52028a;
        String offerId = offerToastInfo.getOfferId();
        if (offerId == null) {
            offerId = "-";
        }
        f fVar = this.b;
        String strValueOf = String.valueOf(fVar.t.u);
        String strF = fVar.f52108f.f(StoreType.PRIMARY);
        String str = "";
        if (strF == null) {
            strF = "";
        }
        String strName = offerToastInfo.getType().name();
        Integer mov = offerToastInfo.getMov();
        strValueOf.getClass();
        strName.getClass();
        HashMap mapE = p0.e(new Pair("offerId", offerId), new Pair("type", strName), new Pair("cartValue", strValueOf), new Pair("storeId", strF));
        if (mov != null) {
            mapE.put("mov", String.valueOf(mov.intValue()));
        }
        AnalyticsData analyticsData2 = offerToastInfo.getAnalyticsData();
        if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
            mapE.putAll(extraData);
        }
        mapE.put("bl", "IM");
        AnalyticsData analyticsData3 = offerToastInfo.getAnalyticsData();
        if (analyticsData3 != null) {
            map = mapE;
            AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData3, null, null, null, null, null, null, null, map, 127, null);
            if (analyticsDataCopy$default != null) {
                analyticsData = analyticsDataCopy$default;
            }
            lVar = fVar.o;
            OfferToastInfo offerToastInfoCopy$default = OfferToastInfo.copy$default(this.f52028a, null, null, null, null, null, null, false, analyticsData, null, null, 0, 1919, null);
            observableBoolean = lVar.f52152i;
            ObservableBoolean observableBoolean2 = lVar.f52151h;
            offerToastInfoCopy$default.getClass();
            timeout = offerToastInfoCopy$default.getTimeout();
            if (timeout != null) {
                jIntValue = timeout.intValue();
            } else {
                jIntValue = 4;
            }
            observableBoolean2.f(true);
            observableBoolean2.b();
            ObservableField observableField = lVar.f52153j;
            icon = offerToastInfoCopy$default.getIcon();
            if (icon == null) {
                icon = "";
            }
            observableField.f(icon);
            text = offerToastInfoCopy$default.getText();
            if (text != null || text.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            observableBoolean.f(!z);
            ObservableField observableField2 = lVar.f52154k;
            text2 = offerToastInfoCopy$default.getText();
            if (text2 == null) {
                text2 = "";
            }
            observableField2.f(text2);
            lVar.f52155l.f(offerToastInfoCopy$default.getCta() != null);
            ObservableField observableField3 = lVar.f52156m;
            cta = offerToastInfoCopy$default.getCta();
            if (cta != null || (text3 = cta.getText()) == null) {
                text3 = "";
            }
            observableField3.f(text3);
            cta2 = offerToastInfoCopy$default.getCta();
            if (cta2 != null && (link = cta2.getLink()) != null) {
                str = link;
            }
            lVar.o = str;
            lVar.n.f(offerToastInfoCopy$default.getLottieUrl());
            lVar.p = offerToastInfoCopy$default.getAnalyticsData();
            if (observableBoolean.b) {
                lVar.a(false);
            }
            lVar.f52150g = io.reactivex.j.timer(jIntValue, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.f.f86927c).observeOn(io.reactivex.android.schedulers.b.a()).subscribe(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.food.feature.offers.bottomsheet.a(lVar, 7), 23));
            n.h(this.f52029c, null);
            return Unit.f87273a;
        }
        map = mapE;
        analyticsData = new AnalyticsData("Instamart", null, null, "impression-deal-unlocked-nudge", "click-deal-unlocked-nudge", null, null, map, 102, null);
        lVar = fVar.o;
        OfferToastInfo offerToastInfoCopy$default2 = OfferToastInfo.copy$default(this.f52028a, null, null, null, null, null, null, false, analyticsData, null, null, 0, 1919, null);
        observableBoolean = lVar.f52152i;
        ObservableBoolean observableBoolean3 = lVar.f52151h;
        offerToastInfoCopy$default2.getClass();
        timeout = offerToastInfoCopy$default2.getTimeout();
        if (timeout != null) {
            jIntValue = timeout.intValue();
        } else {
            jIntValue = 4;
        }
        observableBoolean3.f(true);
        observableBoolean3.b();
        ObservableField observableField4 = lVar.f52153j;
        icon = offerToastInfoCopy$default2.getIcon();
        if (icon == null) {
            icon = "";
        }
        observableField4.f(icon);
        text = offerToastInfoCopy$default2.getText();
        if (text != null) {
            z = true;
        } else {
            z = true;
        }
        observableBoolean.f(!z);
        ObservableField observableField5 = lVar.f52154k;
        text2 = offerToastInfoCopy$default2.getText();
        if (text2 == null) {
            text2 = "";
        }
        observableField5.f(text2);
        lVar.f52155l.f(offerToastInfoCopy$default2.getCta() != null);
        ObservableField observableField6 = lVar.f52156m;
        cta = offerToastInfoCopy$default2.getCta();
        if (cta != null) {
            text3 = "";
        } else {
            text3 = "";
        }
        observableField6.f(text3);
        cta2 = offerToastInfoCopy$default2.getCta();
        if (cta2 != null) {
            str = link;
        }
        lVar.o = str;
        lVar.n.f(offerToastInfoCopy$default2.getLottieUrl());
        lVar.p = offerToastInfoCopy$default2.getAnalyticsData();
        if (observableBoolean.b) {
            lVar.a(false);
        }
        lVar.f52150g = io.reactivex.j.timer(jIntValue, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.f.f86927c).observeOn(io.reactivex.android.schedulers.b.a()).subscribe(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.food.feature.offers.bottomsheet.a(lVar, 7), 23));
        n.h(this.f52029c, null);
        return Unit.f87273a;
    }
}
