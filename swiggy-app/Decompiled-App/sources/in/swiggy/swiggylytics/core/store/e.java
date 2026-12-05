package in.swiggy.swiggylytics.core.store;

import com.facebook.appevents.j;
import in.swiggy.android.tejas.network.utils.g;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.z;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.internal.a0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.o;
import okio.b0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85679a;

    public /* synthetic */ e(int i2) {
        this.f85679a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        switch (this.f85679a) {
            case 0:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("UPDATE event SET is_orphan=0 WHERE is_orphan = 1");
                try {
                    cVarU1.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU1.close();
                }
            case 1:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("UPDATE event SET is_in_memory=0 WHERE is_in_memory=1");
                try {
                    cVarU2.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar2));
                } finally {
                    cVarU2.close();
                }
            case 2:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof z) {
                    return (z) element;
                }
                return null;
            case 3:
                kotlin.reflect.c cVar = (kotlin.reflect.c) obj;
                cVar.getClass();
                KSerializer kSerializerH = b0.h(cVar);
                if (kSerializerH != null) {
                    return kSerializerH;
                }
                if (com.facebook.appevents.internal.e.u(cVar).isInterface()) {
                    return new kotlinx.serialization.d(cVar);
                }
                return null;
            case 4:
                kotlin.reflect.c cVar2 = (kotlin.reflect.c) obj;
                cVar2.getClass();
                KSerializer kSerializerH2 = b0.h(cVar2);
                if (kSerializerH2 == null) {
                    kSerializerH2 = com.facebook.appevents.internal.e.u(cVar2).isInterface() ? new kotlinx.serialization.d(cVar2) : null;
                }
                if (kSerializerH2 != null) {
                    return j.x(kSerializerH2);
                }
                return null;
            case 5:
                kotlinx.serialization.descriptors.a aVar3 = (kotlinx.serialization.descriptors.a) obj;
                aVar3.getClass();
                o oVar = new o(new g(18));
                EmptyList emptyList = EmptyList.f87280a;
                aVar3.a("JsonPrimitive", oVar, emptyList);
                aVar3.a("JsonNull", new o(new g(19)), emptyList);
                aVar3.a("JsonLiteral", new o(new g(20)), emptyList);
                aVar3.a("JsonObject", new o(new g(21)), emptyList);
                aVar3.a("JsonArray", new o(new g(22)), emptyList);
                return Unit.f87273a;
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                l lVar = (l) entry.getValue();
                StringBuilder sb = new StringBuilder();
                a0.a(sb, str);
                sb.append(':');
                sb.append(lVar);
                return sb.toString();
        }
    }
}
