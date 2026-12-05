package in.swiggy.android.imCart.logger;

import com.appsflyer.AFInAppEventParameterName;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.operations.e;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.repositories.saveablecontexts.f;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f52389a;
    public final in.swiggy.android.repositories.interfaces.a b;

    public a(in.swiggy.android.analytics.impl.a aVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        this.f52389a = aVar;
        this.b = aVar2;
    }

    public final void a(l lVar, i iVar, LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        Pair pair = new Pair(FirebaseAnalytics.Param.ITEM_NAME, lVar.i().getName());
        Pair pair2 = new Pair(AFInAppEventParameterName.PRICE, Double.valueOf(lVar.i().getPrice().getDiscounted()));
        Pair pair3 = new Pair(AFInAppEventParameterName.CONTENT_ID, lVar.i().getItemId());
        Pair pair4 = new Pair(AFInAppEventParameterName.CURRENCY, "INR");
        Pair pair5 = new Pair(AFInAppEventParameterName.QUANTITY, Integer.valueOf(lVar.f()));
        f fVar = (f) this.b;
        HashMap mapE = p0.e(pair, pair2, pair3, pair4, pair5, new Pair("sid", fVar.G()), new Pair("tid", fVar.K()), new Pair("swuid", fVar.J()));
        in.swiggy.android.analytics.impl.a aVar = this.f52389a;
        aVar.j("instamart_add_to_cart", mapE);
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.f;
        double discounted = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (z) {
            for (l lVar2 : linkedHashMap.values()) {
                discounted += lVar2.i().getPrice().getDiscounted() * ((double) lVar2.f());
            }
            in.swiggy.android.imCart.operations.f fVar2 = (in.swiggy.android.imCart.operations.f) iVar;
            double discounted2 = (fVar2.b().i().getPrice().getDiscounted() * ((double) fVar2.c())) + discounted;
            String name = lVar.i().getName();
            String itemId = lVar.i().getItemId();
            Double dValueOf = Double.valueOf(discounted2);
            try {
                if (aVar.c().y()) {
                    aVar.c().C(name, itemId, dValueOf);
                    return;
                }
                return;
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
                return;
            }
        }
        if (iVar instanceof e) {
            e eVar = (e) iVar;
            l lVar3 = (l) linkedHashMap.get(eVar.b());
            double discounted3 = lVar3 != null ? lVar3.i().getPrice().getDiscounted() * ((double) eVar.a()) : 0.0d;
            for (l lVar4 : linkedHashMap.values()) {
                discounted += lVar4.i().getPrice().getDiscounted() * ((double) lVar4.f());
            }
            String name2 = lVar.i().getName();
            String itemId2 = lVar.i().getItemId();
            Double dValueOf2 = Double.valueOf(discounted - discounted3);
            try {
                if (aVar.c().y()) {
                    aVar.c().D(name2, itemId2, dValueOf2);
                }
            } catch (Throwable th2) {
                in.swiggy.android.analytics.impl.a.i(th2);
            }
        }
    }
}
