package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\t\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"K", "V", "Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "a", "", "b", "", "invoke", "(Lkotlinx/collections/immutable/implementations/persistentOrderedMap/a;Ljava/lang/Object;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PersistentOrderedMapBuilder$equals$4 extends Lambda implements Function2<a, ?, Boolean> {
    public static final PersistentOrderedMapBuilder$equals$4 b = new PersistentOrderedMapBuilder$equals$4(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        a aVar = (a) obj;
        aVar.getClass();
        return Boolean.valueOf(Intrinsics.e(aVar.f87656a, obj2));
    }
}
