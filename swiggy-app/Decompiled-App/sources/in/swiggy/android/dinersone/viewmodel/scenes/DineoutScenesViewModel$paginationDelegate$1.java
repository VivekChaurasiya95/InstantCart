package in.swiggy.android.dinersone.viewmodel.scenes;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutScenesViewModel$paginationDelegate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iNextIndex;
        i iVar = (i) this.receiver;
        ObservableArrayList observableArrayList = iVar.x2;
        if (!iVar.q2) {
            iVar.r2 = false;
            ListIterator<T> listIterator = observableArrayList.listIterator(observableArrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof m) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex != -1) {
                T t = observableArrayList.get(iNextIndex);
                t.getClass();
                ((m) t).S3(false);
            }
            iVar.w4(null);
        }
        return Unit.f87273a;
    }
}
