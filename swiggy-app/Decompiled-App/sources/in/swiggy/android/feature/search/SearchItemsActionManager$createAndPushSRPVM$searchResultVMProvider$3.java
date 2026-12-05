package in.swiggy.android.feature.search;

import android.app.Activity;
import in.swiggy.android.activities.SearchActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$createAndPushSRPVM$searchResultVMProvider$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Activity activity = ((in.swiggy.android.mvvm.services.m) ((in.swiggy.android.fragmentservices.impl.l) ((e0) this.receiver).f50234a).f12629a).getActivity();
        activity.getClass();
        return Boolean.valueOf(((SearchActivity) activity).J);
    }
}
