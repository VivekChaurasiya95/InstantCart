package in.swiggy.android.swiggylynx.plugin.contactsplugin;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.s0;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.swiggylynx.model.address.contacts.ContactData;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.contactsplugin.ContactsPlugin$processGetContactsList$job$1", f = "ContactsPlugin.kt", l = {100}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ContactsPlugin$processGetContactsList$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65130a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GetContactsListRequestPayload f65131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f65132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65133e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsPlugin$processGetContactsList$job$1(d dVar, GetContactsListRequestPayload getContactsListRequestPayload, b bVar, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f65131c = getContactsListRequestPayload;
        this.f65132d = bVar;
        this.f65133e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ContactsPlugin$processGetContactsList$job$1(this.b, this.f65131c, this.f65132d, this.f65133e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContactsPlugin$processGetContactsList$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65130a;
        GetContactsListRequestPayload getContactsListRequestPayload = this.f65131c;
        d dVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            this.f65130a = 1;
            AppCompatActivity appCompatActivity = dVar.b;
            in.swiggy.android.analytics.interfaces.a aVar = dVar.f65142e;
            if (androidx.compose.ui.graphics.b.a(appCompatActivity, "android.permission.READ_CONTACTS") == 0) {
                Pair pairG = d.G(getContactsListRequestPayload);
                aVar.a(aVar.q((String) pairG.f87263a, "already_allowed", "complete_permission", "-", (String) pairG.b));
                obj = Boolean.TRUE;
            } else {
                m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(this));
                mVar.t();
                if (dVar.f65141d == null) {
                    k kVar = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                } else {
                    c cVar = new c(mVar, dVar, getContactsListRequestPayload);
                    mVar.v(new s0(22, dVar, cVar));
                    LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(appCompatActivity);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a.f87714d, null, new ContactsPlugin$requestContactsPermission$2$2(dVar, getContactsListRequestPayload, cVar, null), 2);
                }
                obj = mVar.s();
            }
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
        if (((Boolean) obj).booleanValue()) {
            this.f65132d.f65137c = true;
            g gVar = dVar.f65140c;
            AppCompatActivity appCompatActivity2 = dVar.b;
            getContactsListRequestPayload.getClass();
            Intent intent = new Intent(appCompatActivity2, (Class<?>) ContactPickerActivity.class);
            intent.putExtra("split_bill_title", getContactsListRequestPayload.f64868a);
            intent.putExtra("split_bill_cta_text", getContactsListRequestPayload.b);
            intent.putExtra("split_bill_multi_select", getContactsListRequestPayload.f64869c);
            Integer num = getContactsListRequestPayload.f64870d;
            if (num != null) {
                intent.putExtra("split_bill_max_selection", num.intValue());
            }
            String str = getContactsListRequestPayload.f64872f;
            if (str != null) {
                intent.putExtra("split_bill_source", str);
            }
            List list = getContactsListRequestPayload.f64871e;
            if (list != null) {
                r rVar = t.f32023a;
                rVar.getClass();
                intent.putExtra("split_bill_pre_selected", rVar.d(new kotlinx.serialization.internal.e(ContactData.INSTANCE.serializer(), 0), list));
            }
            appCompatActivity2.startActivityForResult(intent, 160);
        } else {
            a aVar2 = d.Companion;
            dVar.F(this.f65133e, EmptyList.f87280a);
        }
        return Unit.f87273a;
    }
}
