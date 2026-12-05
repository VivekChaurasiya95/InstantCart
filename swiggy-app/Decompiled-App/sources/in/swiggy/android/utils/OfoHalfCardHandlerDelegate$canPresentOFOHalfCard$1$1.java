package in.swiggy.android.utils;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.navigation.o1;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OfoHalfCardHandlerDelegate$canPresentOFOHalfCard$1$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Address address = (Address) obj;
        OperationType operationType = (OperationType) obj2;
        int iIntValue = ((Number) obj3).intValue();
        address.getClass();
        operationType.getClass();
        y yVar = (y) this.receiver;
        MutableLiveData mutableLiveData = yVar.f68117c;
        BusinessLine businessLine = yVar.f68120f;
        w.f68107g = false;
        if (iIntValue != 1) {
            yVar.f68119e.invoke();
        } else if (operationType == OperationType.GPS_ON_ADD_ADDRESS || operationType == OperationType.GPS_OFF_ADD_ADDRESS) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b(address, businessLine)));
        } else if (operationType == OperationType.GPS_ON_ADD_RECEIVER_DETAILS || operationType == OperationType.GPS_OFF_ADD_RECEIVER_DETAILS) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new o1(address, OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD, new OfoHalfCardHandlerDelegate$halfCardCallback$1(3, yVar, y.class, "receiverHalfCardCallback", "receiverHalfCardCallback(Lin/swiggy/android/tejas/feature/address/model/Address;Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;I)V", 0), businessLine)));
        }
        return Unit.f87273a;
    }
}
