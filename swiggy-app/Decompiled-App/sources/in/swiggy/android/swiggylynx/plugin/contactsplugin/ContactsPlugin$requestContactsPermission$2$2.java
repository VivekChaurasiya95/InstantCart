package in.swiggy.android.swiggylynx.plugin.contactsplugin;

import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.contactsplugin.ContactsPlugin$requestContactsPermission$2$2", f = "ContactsPlugin.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ContactsPlugin$requestContactsPermission$2$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f65134a;
    public final /* synthetic */ GetContactsListRequestPayload b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f65135c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsPlugin$requestContactsPermission$2$2(d dVar, GetContactsListRequestPayload getContactsListRequestPayload, c cVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f65134a = dVar;
        this.b = getContactsListRequestPayload;
        this.f65135c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ContactsPlugin$requestContactsPermission$2$2(this.f65134a, this.b, this.f65135c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactsPlugin$requestContactsPermission$2$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = d.Companion;
        d dVar = this.f65134a;
        dVar.getClass();
        Pair pairG = d.G(this.b);
        String str = (String) pairG.f87263a;
        String str2 = (String) pairG.b;
        in.swiggy.android.analytics.interfaces.a aVar2 = dVar.f65142e;
        aVar2.a(aVar2.q(str, "contact-permission-popup", "-", "-", str2));
        in.swiggy.android.permission.d dVar2 = dVar.f65141d;
        dVar2.f62156f.observe(dVar.b, this.f65135c);
        dVar2.f62154d.invoke();
        return Unit.f87273a;
    }
}
