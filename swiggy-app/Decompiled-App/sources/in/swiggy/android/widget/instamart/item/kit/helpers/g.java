package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.databinding.ObservableBoolean;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f74400a;

    public /* synthetic */ g(i iVar) {
        this.f74400a = iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        i iVar = this.f74400a;
        ObservableBoolean observableBoolean = iVar.f74402a;
        k kVar = iVar.f74404d;
        boolean z = observableBoolean.b;
        boolean z2 = !z;
        if (((in.swiggy.android.repositories.saveablecontexts.f) iVar.f74405e).T()) {
            iVar.f74413m = true;
            String str3 = iVar.f74410j;
            if (str3 != null) {
                String str4 = !z ? "Add" : "Remove";
                in.swiggy.android.analytics.interfaces.a aVar = iVar.f74406f;
                HashMap mapE = p0.e(new Pair("actionType", str4), new Pair("spinId", str), new Pair("bl", "IM"));
                Integer num = iVar.f74412l;
                if (num != null) {
                    mapE.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(num.intValue() + 1));
                }
                iVar.f74406f.d(aVar.v(9999, str3, "click-wishlist-item", "-", mapE));
            }
            observableBoolean.f(z2);
            in.swiggy.android.tejas.im.userPrefrence.b bVar = new in.swiggy.android.tejas.im.userPrefrence.b(str, str2, observableBoolean.b);
            kVar.getClass();
            kVar.f74426m.invoke(bVar);
        } else {
            kVar.getClass();
            kVar.f74422i = str;
            observableBoolean.b();
            in.swiggy.android.listingkit.interfaces.k.v(iVar.f74407g, "login", null, null, 6);
        }
        return Unit.f87273a;
    }
}
