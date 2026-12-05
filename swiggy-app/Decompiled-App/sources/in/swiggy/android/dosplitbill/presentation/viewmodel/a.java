package in.swiggy.android.dosplitbill.presentation.viewmodel;

import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.dosplitbill.presentation.mvi.b;
import in.swiggy.android.dosplitbill.presentation.mvi.c;
import in.swiggy.android.dosplitbill.presentation.mvi.d;
import in.swiggy.android.dosplitbill.presentation.mvi.e;
import in.swiggy.android.dosplitbill.presentation.mvi.f;
import in.swiggy.android.dosplitbill.presentation.mvi.g;
import in.swiggy.android.dosplitbill.presentation.mvi.h;
import in.swiggy.android.dosplitbill.presentation.mvi.j;
import in.swiggy.android.swiggylynx.model.address.contacts.ContactData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;
import okio.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.a f47335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dosplitbill.data.repository.a f47336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f47337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f47338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f47339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f47340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List f47341j;

    public a(in.swiggy.android.commonapp.navigator.a aVar, in.swiggy.android.dosplitbill.data.repository.a aVar2) {
        aVar2.getClass();
        this.f47335d = aVar;
        this.f47336e = aVar2;
        EmptyList emptyList = EmptyList.f87280a;
        q0 q0VarA = i.a(new j("", "", true, Integer.MAX_VALUE, emptyList, emptyList, emptyList, "", false, null));
        this.f47337f = q0VarA;
        this.f47338g = i.d(q0VarA);
        j0 j0VarB = k.b(0, 1, null, 5);
        this.f47339h = j0VarB;
        this.f47340i = i.c(j0VarB);
        this.f47341j = emptyList;
    }

    public final List R3() {
        return this.f47341j;
    }

    public final void S3(String str, String str2, int i2, String str3, boolean z) {
        Object objB;
        r rVar = t.f32023a;
        if (str3 == null || StringsKt.T(str3)) {
            objB = null;
        } else {
            try {
                r rVar2 = t.f32023a;
                com.google.android.gms.common.api.internal.e0 e0Var = rVar2.b;
                m mVar = KTypeProjection.f87500c;
                a0 a0VarC = q.c(ContactData.class);
                mVar.getClass();
                objB = rVar2.b(str3, b0.f(e0Var, q.d(List.class, m.a(a0VarC))));
            } catch (Throwable th) {
                w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                objB = null;
            }
        }
        Iterable iterable = (List) objB;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        Iterable<ContactData> iterable2 = iterable;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
        for (ContactData contactData : iterable2) {
            String str4 = contactData.b;
            str4.getClass();
            String strReplace = new Regex("[^0-9]").replace(str4, "");
            if (strReplace.length() != 0) {
                str4 = strReplace;
            }
            arrayList.add(new Contact(str4, contactData.f64865a, contactData.b, null, null));
        }
        this.f47341j = arrayList;
        q0 q0Var = this.f47337f;
        j jVarA = j.a((j) q0Var.getValue(), str, str2, z, i2 > 0 ? i2 : Integer.MAX_VALUE, null, null, arrayList, null, true, null, 176);
        q0Var.getClass();
        q0Var.l(null, jVarA);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0117  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    public final void T3(f fVar) {
        List list;
        fVar.getClass();
        if (fVar instanceof b) {
            n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ContactViewModel$loadContacts$$inlined$ioScope$1(null, this), 2);
            return;
        }
        boolean z = fVar instanceof d;
        q0 q0Var = this.f47337f;
        if (z) {
            String str = ((d) fVar).f47287a;
            List list2 = ((j) q0Var.getValue()).f47294e;
            this.f47335d.getClass();
            list2.getClass();
            str.getClass();
            if (StringsKt.T(str)) {
                list = list2;
            } else {
                String string = StringsKt.u0(str).toString();
                string.getClass();
                String strM = com.airbnb.lottie.compose.a.m("[^0-9]", string, "");
                if (strM.length() == 0) {
                    strM = string;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    Contact contact = (Contact) obj;
                    if (!StringsKt.K(contact.b, string, true)) {
                        String str2 = contact.f47279c;
                        str2.getClass();
                        String strReplace = new Regex("[^0-9]").replace(str2, "");
                        if (strReplace.length() != 0) {
                            str2 = strReplace;
                        }
                        if (StringsKt.K(str2, strM, false)) {
                        }
                    }
                    arrayList.add(obj);
                }
                list = arrayList;
            }
            q0Var.l(null, j.a((j) q0Var.getValue(), null, null, false, 0, null, list, null, str, false, null, 863));
            return;
        }
        boolean z2 = fVar instanceof e;
        j0 j0Var = this.f47339h;
        if (!z2) {
            if (!(fVar instanceof c)) {
                if (fVar instanceof in.swiggy.android.dosplitbill.presentation.mvi.a) {
                    j0Var.a(new g(((j) q0Var.getValue()).f47296g));
                    return;
                } else {
                    p.j();
                    return;
                }
            }
            Contact contact2 = ((c) fVar).f47286a;
            List list3 = ((j) q0Var.getValue()).f47296g;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (!Intrinsics.e(((Contact) obj2).f47278a, contact2.f47278a)) {
                    arrayList2.add(obj2);
                }
            }
            q0Var.l(null, j.a((j) q0Var.getValue(), null, null, false, 0, null, null, arrayList2, null, false, null, 959));
            return;
        }
        Contact contact3 = ((e) fVar).f47288a;
        j jVar = (j) q0Var.getValue();
        ArrayList arrayListG0 = CollectionsKt.G0(jVar.f47296g);
        if (!arrayListG0.isEmpty()) {
            Iterator it = arrayListG0.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(((Contact) it.next()).f47278a, contact3.f47278a)) {
                    f0.y(arrayListG0, new in.swiggy.android.dodigitalmenu.navigator.b(contact3, 10), true);
                }
            }
            if (!jVar.f47292c) {
                arrayListG0.clear();
                arrayListG0.add(contact3);
            } else {
                if (arrayListG0.size() >= jVar.f47293d) {
                    j0Var.a(h.f47290a);
                    return;
                }
                arrayListG0.add(0, contact3);
            }
        } else if (!jVar.f47292c) {
            arrayListG0.clear();
            arrayListG0.add(contact3);
        } else {
            if (arrayListG0.size() >= jVar.f47293d) {
                j0Var.a(h.f47290a);
                return;
            }
            arrayListG0.add(0, contact3);
        }
        q0Var.l(null, j.a(jVar, null, null, false, 0, null, null, arrayListG0, null, false, null, 959));
    }
}
