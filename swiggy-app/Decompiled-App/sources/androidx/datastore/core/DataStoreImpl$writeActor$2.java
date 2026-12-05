package androidx.datastore.core;

import com.payu.threedsbase.constants.APIConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Landroidx/datastore/core/q;", APIConstants.BIN_INFO_ERROR_MESSAGE, "", "ex", "", "invoke", "(Landroidx/datastore/core/q;Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DataStoreImpl$writeActor$2 extends Lambda implements Function2<q, Throwable, Unit> {
    public static final DataStoreImpl$writeActor$2 b = new DataStoreImpl$writeActor$2(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        q qVar = (q) obj;
        Throwable cancellationException = (Throwable) obj2;
        qVar.getClass();
        kotlinx.coroutines.t tVar = qVar.b;
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        tVar.i0(cancellationException);
        return Unit.f87273a;
    }
}
