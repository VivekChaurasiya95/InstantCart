package in.swiggy.android.feature.search;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$7 extends FunctionReferenceImpl implements Function2<in.swiggy.android.viewmodelfactoryutils.l, dagger.b, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.viewmodelfactoryutils.l lVar = (in.swiggy.android.viewmodelfactoryutils.l) obj;
        dagger.b bVar = (dagger.b) obj2;
        lVar.getClass();
        bVar.getClass();
        e0 e0Var = (e0) this.receiver;
        e0Var.getClass();
        e0Var.d2 = bVar;
        ObservableArrayList observableArrayList = e0Var.v;
        ObservableInt observableInt = e0Var.w;
        Function2 function2 = e0Var.x;
        Object obj3 = e0Var.h().get();
        obj3.getClass();
        e0Var.c2 = new in.swiggy.android.mxn.renderer.b(observableArrayList, observableInt, lVar, function2, (in.swiggy.android.commons.utils.contextservice.c) obj3, new in.swiggy.android.feature.featureFlags.v2.constants.d(1), null, new SearchItemsActionManager$initRelevance$2(0, e0Var, e0.class, "setBottomPaddingToZero", "setBottomPaddingToZero()V", 0), new SearchItemsActionManager$initRelevance$3(0, e0Var, e0.class, "restoreSearchBottomPadding", "restoreSearchBottomPadding()V", 0), null, 576);
        return Unit.f87273a;
    }
}
