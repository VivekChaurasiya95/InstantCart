package in.swiggy.android.partialcart;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f61687a;
    public final /* synthetic */ m b;

    public /* synthetic */ l(Function1 function1, m mVar) {
        this.f61687a = function1;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.oldapi.models.cart.m savingsData;
        in.swiggy.android.tejas.oldapi.models.cart.b0 b0Var = (in.swiggy.android.tejas.oldapi.models.cart.b0) obj;
        b0Var.getClass();
        this.f61687a.invoke(b0Var);
        q qVar = this.b.f61693g;
        ObservableBoolean observableBoolean = qVar.f61703f;
        ObservableField observableField = qVar.f61704g;
        ObservableField observableField2 = qVar.f61706i;
        ObservableBoolean observableBoolean2 = qVar.f61705h;
        SharedPreferences sharedPreferences = qVar.f61699a;
        if (!((Boolean) qVar.f61702e.invoke()).booleanValue()) {
            qVar.f61707j = false;
        } else if (((Boolean) qVar.f61701d.invoke()).booleanValue() && qVar.f61707j) {
            if (qVar.f61708k || Boolean.valueOf(sharedPreferences.getBoolean("aip_discount_lottie_shown_for_cart", false)).booleanValue()) {
                qVar.f61707j = false;
            } else {
                int iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(5, "10000000"), qVar.b.getValue("aip_discount_lottie_show_max_count"));
                if (iS > 0 && qVar.b() < iS) {
                    in.swiggy.android.tejas.oldapi.models.cart.l collapsedCartPresentationalData = b0Var.getCollapsedCartPresentationalData();
                    in.swiggy.android.tejas.oldapi.models.cart.j collapsedCartDiscountData = collapsedCartPresentationalData != null ? collapsedCartPresentationalData.getCollapsedCartDiscountData() : null;
                    String discountLottie = collapsedCartDiscountData != null ? collapsedCartDiscountData.getDiscountLottie() : null;
                    String discountLottieFallback = collapsedCartDiscountData != null ? collapsedCartDiscountData.getDiscountLottieFallback() : null;
                    if (((collapsedCartDiscountData == null || (savingsData = collapsedCartDiscountData.getSavingsData()) == null) ? 0.0d : savingsData.getTotalDiscount()) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        qVar.f61707j = false;
                    } else if ((discountLottie == null || StringsKt.T(discountLottie)) && (discountLottieFallback == null || StringsKt.T(discountLottieFallback))) {
                        qVar.f61707j = false;
                    } else {
                        qVar.f61708k = true;
                        qVar.f61707j = false;
                        com.facebook.appevents.internal.e.P(sharedPreferences, "aip_discount_lottie_shown_for_cart", Boolean.TRUE);
                        com.facebook.appevents.internal.e.P(sharedPreferences, "aip_discount_lottie_shown_count", Integer.valueOf(qVar.b() + 1));
                        if (discountLottie != null && !StringsKt.T(discountLottie)) {
                            observableBoolean2.f(false);
                            observableField2.f("");
                            observableField.f("");
                            observableField.f(discountLottie);
                            observableBoolean.f(true);
                        } else if (discountLottieFallback != null && !StringsKt.T(discountLottieFallback)) {
                            observableBoolean.f(false);
                            observableField.f("");
                            observableField2.f("");
                            observableField2.f(discountLottieFallback);
                            observableBoolean2.f(true);
                            u1 u1Var = qVar.f61709l;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            qVar.f61709l = kotlinx.coroutines.n.w(qVar.f61700c, null, null, new AipSavingsReinforcementController$scheduleFallbackHide$1(qVar, null), 3);
                        }
                    }
                } else {
                    qVar.f61707j = false;
                }
            }
        }
        return Unit.f87273a;
    }
}
