package in.swiggy.android.mvvm.viewmodels.account;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.tejas.commons.error.q;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.account.AddressFragmentViewModel$reloadData$2", f = "AddressFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/feature/address/model/f;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFragmentViewModel$reloadData$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58006a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFragmentViewModel$reloadData$2(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AddressFragmentViewModel$reloadData$2 addressFragmentViewModel$reloadData$2 = new AddressFragmentViewModel$reloadData$2(this.b, dVar);
        addressFragmentViewModel$reloadData$2.f58006a = obj;
        return addressFragmentViewModel$reloadData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFragmentViewModel$reloadData$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List addresses;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f58006a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        i iVar = this.b;
        if (z) {
            in.swiggy.android.repositories.interfaces.a aVarD4 = iVar.d4();
            in.swiggy.android.tejas.feature.address.model.f fVar2 = (in.swiggy.android.tejas.feature.address.model.f) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (fVar2 == null || (addresses = fVar2.getAddresses()) == null) {
                addresses = EmptyList.f87280a;
            }
            ((in.swiggy.android.repositories.saveablecontexts.f) aVarD4).b0(addresses);
            iVar.V.f(((in.swiggy.android.repositories.saveablecontexts.f) iVar.d4()).p().size() > 3);
            iVar.q4(null);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            in.swiggy.android.viewmodelfactoryutils.f fVar3 = iVar.W;
            SnapshotStateList snapshotStateList = iVar.p0;
            snapshotStateList.clear();
            iVar.c0.clear();
            iVar.o4(false);
            MutableLiveData mutableLiveData = iVar.p1;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.setValue(bool);
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) iVar.E).a())) {
                iVar.Q = true;
                iVar.U3(210);
                boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) iVar.V3()).J();
                Lazy lazy = iVar.c2;
                if (zJ) {
                    in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) lazy.getF87262a(), new q("", null, null, null, null, 30), null, null, false, 14);
                } else {
                    in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) lazy.getF87262a(), new in.swiggy.android.tejas.commons.error.l(), null, null, false, 14);
                }
            } else {
                iVar.P = true;
                iVar.U3(87);
                boolean zJ2 = ((in.swiggy.android.commons.utils.contextservice.b) iVar.V3()).J();
                Lazy lazy2 = iVar.X;
                if (zJ2) {
                    fVar3.W3(2, (e0) lazy2.getF87262a(), iVar.B);
                } else {
                    fVar3.W3(0, (e0) lazy2.getF87262a(), iVar.B);
                }
            }
            iVar.y1.setValue(bool);
            iVar.O.f(false);
            snapshotStateList.add(fVar3);
        }
        return Unit.f87273a;
    }
}
