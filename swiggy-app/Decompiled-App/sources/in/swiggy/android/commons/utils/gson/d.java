package in.swiggy.android.commons.utils.gson;

import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapterFactory;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    public final List b;

    public d(List list, Pair pair, boolean z) {
        list.getClass();
        this.b = list;
        GsonBuilder gsonBuilder = new GsonBuilder();
        if (z) {
            gsonBuilder.disableHtmlEscaping();
        }
        in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.registerTypeAdapter(Boolean.class, aVar);
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.registerTypeAdapter((Type) pair.f87263a, pair.b);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gsonBuilder.registerTypeAdapterFactory((TypeAdapterFactory) it.next());
        }
        this.f31976a = gsonBuilder.create();
    }
}
