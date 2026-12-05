package in.swiggy.android.commonapp.search.compose.presearch;

import in.swiggy.android.instamart_base.store.StoreType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodPreSearchIdeasForYouGateway$createSlots$1$controller$1 extends FunctionReferenceImpl implements Function0<Map<String, ? extends String>> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return p0.g(new Pair("storeId", String.valueOf(((c) this.receiver).f31400h.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
    }
}
