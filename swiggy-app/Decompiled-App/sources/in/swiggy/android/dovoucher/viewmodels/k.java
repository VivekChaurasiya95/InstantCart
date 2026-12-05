package in.swiggy.android.dovoucher.viewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47542a;
    public final /* synthetic */ p b;

    public /* synthetic */ k(p pVar, int i2) {
        this.f47542a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47542a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                SkuData skuData = pVar.n;
                if (skuData != null && pVar.M.b > 0) {
                    pVar.P.f(pVar.Z3().getString(in.swiggy.android.dovoucher.d.soldout_voucher));
                    kotlinx.coroutines.n.w(pVar.v, null, null, new VoucherDetailCardViewModel$clearCartItemOnExpiry$1(pVar, skuData, null), 3);
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonapp.navigator.e eVar = pVar.f47554i;
                kotlin.reflect.k[] kVarArr = p.U;
                String str = (String) eVar.getValue(pVar, kVarArr[0]);
                String str2 = (String) pVar.f47555j.getValue(pVar, kVarArr[1]);
                if (str != null && !StringsKt.T(str) && str2 != null && !StringsKt.T(str2)) {
                    pVar.T3(str, str2);
                }
                return Unit.f87273a;
            case 2:
                MutableLiveData mutableLiveData = pVar.f47557l;
                Unit unit = Unit.f87273a;
                mutableLiveData.setValue(unit);
                in.swiggy.android.discovery.services.a aVar = pVar.T;
                if (aVar != null) {
                    CTA cta = pVar.z;
                    aVar.c(cta != null ? cta.getLink() : null, null, null);
                }
                CTA cta2 = pVar.z;
                pVar.f4(cta2 != null ? cta2.getAnalytics() : null);
                return unit;
            default:
                pVar.f47556k.setValue(Unit.f87273a);
                CTA cta3 = pVar.y;
                String link = cta3 != null ? cta3.getLink() : null;
                if (link != null ? link.equalsIgnoreCase("swiggydiners://login") : false) {
                    in.swiggy.android.discovery.services.a aVar2 = pVar.T;
                    if (aVar2 != null) {
                        aVar2.e(pVar.f47551f, false);
                    }
                } else {
                    in.swiggy.android.analytics.impl.a aVar3 = pVar.J;
                    if (aVar3 == null) {
                        Intrinsics.l("swiggyEventLogger");
                        throw null;
                    }
                    String str3 = (String) pVar.f47554i.getValue(pVar, p.U[0]);
                    if (str3 == null) {
                        str3 = "";
                    }
                    try {
                        if (aVar3.a().f29959f.b()) {
                            in.swiggy.android.analytics.appsflyer.b bVarA = aVar3.a();
                            bVarA.getClass();
                            if (!str3.isEmpty()) {
                                HashMap map = new HashMap();
                                map.put("voucher_id", str3);
                                bVarA.a("Dineout_StealDeals_BuyNow", map);
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        in.swiggy.android.analytics.impl.a.i(th);
                    }
                    in.swiggy.android.discovery.services.a aVar4 = pVar.T;
                    if (aVar4 != null) {
                        CTA cta4 = pVar.y;
                        aVar4.c(cta4 != null ? cta4.getLink() : null, null, null);
                    }
                    CTA cta5 = pVar.y;
                    pVar.f4(cta5 != null ? cta5.getAnalytics() : null);
                }
                return Unit.f87273a;
        }
    }
}
