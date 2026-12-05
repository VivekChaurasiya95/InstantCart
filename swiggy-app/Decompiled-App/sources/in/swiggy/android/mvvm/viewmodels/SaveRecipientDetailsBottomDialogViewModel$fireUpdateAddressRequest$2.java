package in.swiggy.android.mvvm.viewmodels;

import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2", f = "SaveRecipientDetailsBottomDialogViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/a;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57986a;
    public final /* synthetic */ f0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2(f0 f0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2 saveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2 = new SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2(this.b, dVar);
        saveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2.f57986a = obj;
        return saveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveRecipientDetailsBottomDialogViewModel$fireUpdateAddressRequest$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f57986a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        f0 f0Var = this.b;
        MutableLiveData mutableLiveData = f0Var.D;
        MutableLiveData mutableLiveData2 = f0Var.C;
        androidx.camera.core.imagecapture.k kVar = f0Var.f58107d;
        fVar.getClass();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.feature.address.model.a aVar = (in.swiggy.android.tejas.feature.address.model.a) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (aVar != null) {
                Address addressR3 = f0Var.R3();
                aVar.b(addressR3);
                in.swiggy.android.commonapp.navigator.d dVar = f0Var.f58111h;
                kotlin.reflect.k kVar2 = f0.M[0];
                dVar.getClass();
                f0 f0Var2 = f0Var;
                f0Var2.getClass();
                kVar2.getClass();
                Bundle bundle = f0Var2.f57508a;
                if (bundle == null) {
                    bundle = new Bundle();
                    f0Var2.f57508a = bundle;
                }
                in.swiggy.android.instamart_widgets.di.a.F(bundle, kVar2.getName(), addressR3);
            }
            mutableLiveData2.setValue(8);
            f0Var.A = false;
            ((in.swiggy.android.repositories.saveablecontexts.f) kVar.v()).u0(f0Var.R3());
            boolean z = in.swiggy.android.constants.f.f39054a;
            kotlin.jvm.functions.c cVar = f0Var.F;
            if (cVar != null) {
                cVar.invoke(f0Var.R3(), (OperationType) f0Var.f58112i.getValue(f0Var, f0.M[1]), 1);
            }
            MutableLiveData mutableLiveData3 = f0Var.G;
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                if (mutableLiveData3 != null) {
                    mutableLiveData3.setValue(bool);
                }
            } else if (mutableLiveData3 != null) {
                mutableLiveData3.postValue(bool);
            }
            mutableLiveData.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.contact_details_updated_successfully));
            in.swiggy.android.utils.w wVar = f0Var.f58108e;
            if (wVar == null) {
                Intrinsics.l("ofoUtil");
                throw null;
            }
            String id = f0Var.R3().getId();
            if (id == null) {
                id = "";
            }
            wVar.f68113e.remove(id);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            mutableLiveData2.setValue(8);
            f0Var.A = false;
            mutableLiveData.setValue(kVar.t().getString(in.swiggy.android.commonapp.m.address_save_failed));
        }
        return Unit.f87273a;
    }
}
