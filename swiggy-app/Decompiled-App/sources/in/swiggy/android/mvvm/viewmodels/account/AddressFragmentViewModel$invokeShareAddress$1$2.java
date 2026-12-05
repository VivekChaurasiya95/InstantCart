package in.swiggy.android.mvvm.viewmodels.account;

import android.content.Intent;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.account.AddressFragmentViewModel$invokeShareAddress$1$2", f = "AddressFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/shareaddress/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class AddressFragmentViewModel$invokeShareAddress$1$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f58003a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressFragmentViewModel$invokeShareAddress$1$2(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AddressFragmentViewModel$invokeShareAddress$1$2 addressFragmentViewModel$invokeShareAddress$1$2 = new AddressFragmentViewModel$invokeShareAddress$1$2(this.b, dVar);
        addressFragmentViewModel$invokeShareAddress$1$2.f58003a = obj;
        return addressFragmentViewModel$invokeShareAddress$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressFragmentViewModel$invokeShareAddress$1$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i iVar = this.b;
        in.swiggy.android.activityservices.impl.b bVar = iVar.D;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f58003a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.shareaddress.b bVar2 = (in.swiggy.android.tejas.shareaddress.b) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            String message = bVar2 != null ? bVar2.getMessage() : null;
            in.swiggy.android.mvvm.services.m mVar = bVar.f29885e;
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", message);
                intent.setType("text/plain");
                Intent intentCreateChooser = Intent.createChooser(intent, mVar.getF30397e().getString(in.swiggy.android.commonapp.m.ofo_share_your_address_link_title));
                if (mVar.getActivity() != null) {
                    mVar.getActivity().startActivity(intentCreateChooser);
                }
            } catch (Exception e2) {
                w.l("AddressFragmentService", e2);
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            String string = iVar.f4().getString(in.swiggy.android.commonapp.m.address_delete_request_failed);
            string.getClass();
            if (iVar.U) {
                iVar.C0.setValue(new in.swiggy.android.composer.feature.manageAddress.state.h(string, new e(iVar, 1)));
            } else {
                bVar.f29885e.G0(2000, string);
            }
        }
        return Unit.f87273a;
    }
}
