package in.swiggy.android.swiggylynx.plugin.contactsplugin;

import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface f extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final e Companion = e.f65145a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, e.b)) {
            com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
            fVar.getClass();
            GetContactsListRequestPayload getContactsListRequestPayload = (GetContactsListRequestPayload) fVar;
            String str = cVar.b;
            d dVar2 = (d) this;
            str.getClass();
            LinkedHashMap linkedHashMap = dVar2.f65143f;
            if (linkedHashMap.containsKey(str) || dVar2.f65144g != null) {
                swiggyLynxWebView.b(str, 0, null, new GetContactsListResponsePayload(EmptyList.f87280a), GetContactsListResponsePayload.INSTANCE.serializer());
                return;
            }
            b bVar = new b(swiggyLynxWebView, getContactsListRequestPayload.f64871e);
            linkedHashMap.put(str, bVar);
            dVar2.f65144g = str;
            n.w(LifecycleOwnerKt.getLifecycleScope(dVar2.b), null, null, new ContactsPlugin$processGetContactsList$job$1(dVar2, getContactsListRequestPayload, bVar, str, null), 3).E(new in.swiggy.android.orderdetails.viewmodel.account.c(16, dVar2, str));
        }
    }
}
