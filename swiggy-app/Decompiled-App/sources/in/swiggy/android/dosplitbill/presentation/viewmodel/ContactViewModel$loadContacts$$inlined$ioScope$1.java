package in.swiggy.android.dosplitbill.presentation.viewmodel;

import defpackage.e;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.dosplitbill.presentation.mvi.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dosplitbill.presentation.viewmodel.ContactViewModel$loadContacts$$inlined$ioScope$1", f = "ContactViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ContactViewModel$loadContacts$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47333a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f47334c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactViewModel$loadContacts$$inlined$ioScope$1(d dVar, a aVar) {
        super(2, dVar);
        this.f47334c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        ContactViewModel$loadContacts$$inlined$ioScope$1 contactViewModel$loadContacts$$inlined$ioScope$1 = new ContactViewModel$loadContacts$$inlined$ioScope$1(dVar, this.f47334c);
        contactViewModel$loadContacts$$inlined$ioScope$1.b = obj;
        return contactViewModel$loadContacts$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactViewModel$loadContacts$$inlined$ioScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        Object next;
        Object objB;
        a aVar = this.f47334c;
        q0 q0Var = aVar.f47337f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47333a;
        try {
            if (i2 == 0) {
                l.b(obj);
                k kVar = Result.b;
                in.swiggy.android.dosplitbill.data.repository.a aVar2 = aVar.f47336e;
                this.b = null;
                this.f47333a = 1;
                objB = aVar2.b(this);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                objB = obj;
            }
            failure = (List) objB;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        if (!(failure instanceof Result.Failure)) {
            List list = (List) failure;
            List<Contact> list2 = ((j) q0Var.getValue()).f47296g;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (Contact contact : list2) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((Contact) next).f47278a, contact.f47278a));
                Contact contact2 = (Contact) next;
                if (contact2 != null) {
                    String str = contact.b;
                    String str2 = contact2.f47278a;
                    String str3 = contact2.f47279c;
                    String str4 = contact2.f47280d;
                    Long l2 = contact2.f47281e;
                    str2.getClass();
                    str.getClass();
                    str3.getClass();
                    contact = new Contact(str2, str, str3, str4, l2);
                }
                arrayList.add(contact);
            }
            aVar.f47341j = arrayList;
            j jVarA = j.a((j) q0Var.getValue(), null, null, false, 0, list, list, arrayList, null, false, null, 143);
            q0Var.getClass();
            q0Var.l(null, jVarA);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            j jVarA2 = j.a((j) q0Var.getValue(), null, null, false, 0, null, null, null, null, false, thA.getMessage(), 255);
            q0Var.getClass();
            q0Var.l(null, jVarA2);
        }
        return Unit.f87273a;
    }
}
