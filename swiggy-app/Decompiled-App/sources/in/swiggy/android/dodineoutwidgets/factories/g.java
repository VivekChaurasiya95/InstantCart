package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46574a;
    public final /* synthetic */ l b;

    public /* synthetic */ g(l lVar, int i2) {
        this.f46574a = i2;
        this.b = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f46574a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                DineoutRestaurantSmallTileData dineoutRestaurantSmallTileData = (DineoutRestaurantSmallTileData) obj;
                dineoutRestaurantSmallTileData.getClass();
                CTA cta = dineoutRestaurantSmallTileData.getCta();
                if (cta != null) {
                    in.swiggy.android.listingkit.interfaces.k kVar = lVar.b;
                    String type = cta.getType();
                    in.swiggy.android.listingkit.interfaces.k.v(kVar, StringsKt.T(type) ? "deeplink" : type, cta.getLink(), null, 4);
                }
                break;
            default:
                DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData = (DineoutRestaurantLuxeTileData) obj;
                dineoutRestaurantLuxeTileData.getClass();
                CTA cta2 = dineoutRestaurantLuxeTileData.getCta();
                if (cta2 != null) {
                    in.swiggy.android.listingkit.interfaces.k kVar2 = lVar.b;
                    String type2 = cta2.getType();
                    in.swiggy.android.listingkit.interfaces.k.v(kVar2, StringsKt.T(type2) ? "deeplink" : type2, cta2.getLink(), null, 4);
                }
                break;
        }
        return Unit.f87273a;
    }
}
