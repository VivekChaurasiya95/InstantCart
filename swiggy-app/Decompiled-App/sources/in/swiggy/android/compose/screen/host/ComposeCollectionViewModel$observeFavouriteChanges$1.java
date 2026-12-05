package in.swiggy.android.compose.screen.host;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ComposeCollectionViewModel$observeFavouriteChanges$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.apputils.models.d dVar;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        fVar.getClass();
        j1 j1Var = (j1) this.receiver;
        j1Var.getClass();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            dVar = (in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c();
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            Object objD = ((in.swiggy.android.tejas.g) fVar).d();
            dVar = objD instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD : null;
        }
        if (dVar != null) {
            String str = dVar.f30364a;
            Iterable iterable = (Iterable) j1Var.f35956a.A.f87960a.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue()).k(), str)) {
                        boolean z = dVar.b;
                        LinkedHashSet linkedHashSet = j1Var.D2;
                        if (!z) {
                            linkedHashSet.add(str);
                            break;
                        }
                        linkedHashSet.remove(str);
                        break;
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
