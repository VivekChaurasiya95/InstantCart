package in.swiggy.android.dosplitbill.ui;

import android.content.Intent;
import com.google.android.gms.common.api.internal.e0;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.swiggylynx.model.address.contacts.ContactData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.m;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;
import okio.b0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dosplitbill.ui.ContactPickerActivity$returnResult$1", f = "ContactPickerActivity.kt", l = {141}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ContactPickerActivity$returnResult$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47346a;
    public final /* synthetic */ ContactPickerActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f47347c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactPickerActivity$returnResult$1(ContactPickerActivity contactPickerActivity, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = contactPickerActivity;
        this.f47347c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ContactPickerActivity$returnResult$1(this.b, this.f47347c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactPickerActivity$returnResult$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47346a;
        ContactPickerActivity contactPickerActivity = this.b;
        if (i2 == 0) {
            l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(f.c());
            ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1 contactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1 = new ContactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1(contactPickerActivity, this.f47347c, null);
            this.f47346a = 1;
            obj = n.D(coroutineContextI, contactPickerActivity$returnResult$1$invokeSuspend$$inlined$ioWith$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        r rVar = t.f32023a;
        e0 e0Var = rVar.b;
        m mVar = KTypeProjection.f87500c;
        a0 a0VarC = q.c(ContactData.class);
        mVar.getClass();
        String strD = rVar.d(b0.f(e0Var, q.d(List.class, m.a(a0VarC))), (List) obj);
        Intent intent = new Intent();
        intent.putExtra("split_bill_selected_result", strD);
        contactPickerActivity.setResult(-1, intent);
        contactPickerActivity.finish();
        return Unit.f87273a;
    }
}
