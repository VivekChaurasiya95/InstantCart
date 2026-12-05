package in.swiggy.android.track.editreceiverdetails.viewmodel;

import androidx.work.impl.model.p;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import in.swiggy.android.track.editreceiverdetails.data.ResponseData;
import in.swiggy.android.track.editreceiverdetails.data.UpdateEligibilityResponse;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.editreceiverdetails.viewmodel.EditReceiverDetailsViewModel$checkReceiverDetailsEligibility$1", f = "EditReceiverDetailsViewModel.kt", l = {215}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EditReceiverDetailsViewModel$checkReceiverDetailsEligibility$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66336a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66337c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditReceiverDetailsViewModel$checkReceiverDetailsEligibility$1(b bVar, String str, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f66337c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EditReceiverDetailsViewModel$checkReceiverDetailsEligibility$1(this.b, this.f66337c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditReceiverDetailsViewModel$checkReceiverDetailsEligibility$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f66336a;
        b bVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.track.editreceiverdetails.repository.a aVar = bVar.f66347d;
            this.f66336a = 1;
            obj = aVar.a(this.f66337c, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        f fVar = (f) obj;
        if (fVar instanceof h) {
            ResponseData data = ((UpdateEligibilityResponse) ((h) fVar).c()).getData();
            if (Intrinsics.e(data != null ? data.getEligible() : null, Boolean.TRUE)) {
                in.swiggy.android.doutils.e eVarT3 = bVar.T3();
                String str = bVar.u;
                String strV3 = bVar.V3();
                String str2 = bVar.x;
                in.swiggy.android.doutils.e.d(eVarT3, "impression-halfcard-receiver-details", str, strV3, str2 != null ? str2 : "track_v4");
                bVar.f66354k.k(EditReceiverState.EditReceiverHalfCardOpen.INSTANCE);
            } else {
                in.swiggy.android.doutils.e eVarT4 = bVar.T3();
                String str3 = bVar.u;
                String ineligibility_reason = data != null ? data.getIneligibility_reason() : null;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strR = com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
                String str4 = bVar.x;
                in.swiggy.android.doutils.e.d(eVarT4, "impression-halfcard-receiver-details-change-fail", str3, strR, str4 != null ? str4 : "track_v4");
                q0 q0Var = bVar.f66354k;
                String reason_message = data != null ? data.getReason_message() : null;
                IFeatureFlags iFeatureFlags = bVar.f66348e;
                iFeatureFlags.getClass();
                String value = iFeatureFlags.getValue("edit_details_error_illus_key");
                if (value == null) {
                    value = "https://media-assets.swiggy.com/android/static-assets/images/edit_declined_illustation.png";
                }
                EditReceiverState.EditReceiverStateError editReceiverStateError = new EditReceiverState.EditReceiverStateError(reason_message, value);
                q0Var.getClass();
                q0Var.l(null, editReceiverStateError);
            }
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            in.swiggy.android.doutils.e eVarT5 = bVar.T3();
            String str5 = bVar.u;
            String str6 = bVar.x;
            in.swiggy.android.doutils.e.d(eVarT5, "impression-halfcard-receiver-details-change-fail", str5, null, str6 != null ? str6 : "track_v4");
            q0 q0Var2 = bVar.f66354k;
            EditReceiverState.EditReceiverStateError editReceiverStateError2 = new EditReceiverState.EditReceiverStateError(null, null, 3, null);
            q0Var2.getClass();
            q0Var2.l(null, editReceiverStateError2);
        }
        return Unit.f87273a;
    }
}
