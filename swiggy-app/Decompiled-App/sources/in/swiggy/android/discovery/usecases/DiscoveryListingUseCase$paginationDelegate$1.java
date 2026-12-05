package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryListingUseCase$paginationDelegate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iNextIndex;
        o0 o0Var = (o0) this.receiver;
        ObservableArrayList observableArrayList = o0Var.f42916l;
        if (!o0Var.x2) {
            o0Var.y2 = false;
            in.swiggy.android.mxn.feature.habitforming.j jVar = o0Var.v;
            if (jVar != null) {
                jVar.f58902g = false;
            }
            ListIterator<T> listIterator = observableArrayList.listIterator(observableArrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex != -1) {
                T t = observableArrayList.get(iNextIndex);
                t.getClass();
                ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) t).S3(false);
            }
            o0.n5(o0Var);
        }
        return Unit.f87273a;
    }
}
