package in.swiggy.android.utils;

import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfoHalfCardHandlerDelegate$halfCardCallback$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String id;
        Address address = (Address) obj;
        OperationType operationType = (OperationType) obj2;
        int iIntValue = ((Number) obj3).intValue();
        address.getClass();
        operationType.getClass();
        y yVar = (y) this.receiver;
        yVar.getClass();
        if (iIntValue == 1 && operationType == OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD && (id = address.getId()) != null) {
            ((in.swiggy.koordinates.compass.impl.c) yVar.f68118d).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
        }
        return Unit.f87273a;
    }
}
