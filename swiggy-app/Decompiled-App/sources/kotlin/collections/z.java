package kotlin.collections;

import java.util.Collections;
import java.util.List;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: loaded from: classes3.dex */
public class z {
    public static ListBuilder a(ListBuilder listBuilder) {
        listBuilder.d();
        listBuilder.f87298c = true;
        return listBuilder.b > 0 ? listBuilder : ListBuilder.f87296e;
    }

    public static ListBuilder b() {
        return new ListBuilder(0, 1, null);
    }

    public static List c(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List d(Iterable iterable) {
        List listJ = CollectionsKt___CollectionsKt.J(iterable);
        Collections.shuffle(listJ);
        return listJ;
    }
}
