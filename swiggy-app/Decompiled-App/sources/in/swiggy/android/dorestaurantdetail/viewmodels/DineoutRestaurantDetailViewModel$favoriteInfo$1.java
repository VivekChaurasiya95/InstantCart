package in.swiggy.android.dorestaurantdetail.viewmodels;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.d;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutRestaurantDetailViewModel$favoriteInfo$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c cVar = (c) this.receiver;
        ((d) cVar.i2.getF87262a()).b();
        cVar.e4().d(cVar.e4().f(cVar.p1, cVar.z, "wishlist", ((d) cVar.i2.getF87262a()).b, JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("isWishlist", Boolean.valueOf(cVar.X1.b)), new Pair("isLoggedIn", Boolean.valueOf(((f) cVar.g4()).T())))))));
        return Unit.f87273a;
    }
}
