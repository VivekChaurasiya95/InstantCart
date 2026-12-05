package androidx.datastore.preferences.core;

import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Landroidx/datastore/preferences/core/e;", "", "entry", "", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MutablePreferences$toString$1 extends Lambda implements Function1<Map.Entry<e, Object>, CharSequence> {
    public static final MutablePreferences$toString$1 b = new MutablePreferences$toString$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        Object value = entry.getValue();
        return w.p(new StringBuilder("  "), ((e) entry.getKey()).f10382a, " = ", value instanceof byte[] ? x.E((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
    }
}
