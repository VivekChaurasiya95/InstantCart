package in.swiggy.android.menupage.utils.cart;

import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f56747a = s.a(new r1(26));

    /* JADX WARN: Code duplicated, block: B:15:0x006b A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:4:0x0019, B:6:0x001f, B:7:0x0034, B:9:0x003a, B:12:0x0064, B:16:0x006d, B:18:0x0071, B:20:0x007b, B:22:0x0085, B:24:0x008b, B:15:0x006b), top: B:45:0x0019, outer: #1 }] */
    public static final f a(in.swiggy.android.repositories.cart.interfaces.c cVar, String str) {
        Object failure;
        Object objI0;
        String strA;
        String string;
        try {
            i iVar = (i) f56747a.b(StringsKt.u0(str).toString(), i.Companion.serializer());
            try {
                kotlin.k kVar = Result.b;
                kotlinx.serialization.json.l lVar = iVar.f56765e;
                if (lVar != null) {
                    kotlinx.serialization.json.d dVarI = kotlinx.serialization.json.m.i(lVar);
                    ArrayList arrayList = new ArrayList(b0.q(dVarI, 10));
                    Iterator it = dVarI.f88608a.iterator();
                    while (it.hasNext()) {
                        String string2 = StringsKt.u0(kotlinx.serialization.json.m.k((kotlinx.serialization.json.l) it.next()).a()).toString();
                        Locale locale = Locale.getDefault();
                        locale.getClass();
                        String upperCase = string2.toUpperCase(locale);
                        upperCase.getClass();
                        arrayList.add(upperCase);
                    }
                    objI0 = CollectionsKt.I0(arrayList);
                    if (objI0 == null) {
                        objI0 = EmptySet.f87282a;
                    }
                } else {
                    objI0 = EmptySet.f87282a;
                }
                kotlinx.serialization.json.l lVar2 = iVar.f56764d;
                failure = new Pair(Boolean.valueOf((lVar2 == null || (strA = kotlinx.serialization.json.m.k(lVar2).a()) == null || (string = StringsKt.u0(strA).toString()) == null) ? false : com.facebook.appevents.j.O(string, false)), objI0);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Object pair = new Pair(Boolean.FALSE, EmptySet.f87282a);
            kotlin.k kVar3 = Result.b;
            if (failure instanceof Result.Failure) {
                failure = pair;
            }
            Pair pair2 = (Pair) failure;
            boolean zBooleanValue = ((Boolean) pair2.f87263a).booleanValue();
            Set set = (Set) pair2.b;
            String str2 = iVar.f56762a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            boolean zO = com.facebook.appevents.j.O(StringsKt.u0(str2).toString(), false);
            String str4 = iVar.b;
            if (str4 == null) {
                str4 = "";
            }
            long jU = com.facebook.appevents.j.U(0L, StringsKt.u0(str4).toString());
            String str5 = iVar.f56763c;
            if (str5 != null) {
                str3 = str5;
            }
            return new f(zO, jU, com.facebook.appevents.j.U(0L, StringsKt.u0(str3).toString()), zBooleanValue, set);
        } catch (Exception unused) {
            return new f(false, 0L, 0L, false, EmptySet.f87282a);
        }
    }
}
