package in.swiggy.localsearch.text.synonyms;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.y0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Map, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f85083a;

    public c(Collection collection) {
        Set setI0;
        collection.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Collection<Collection> collection2 = collection;
        ArrayList<List> arrayList = new ArrayList(b0.q(collection2, 10));
        for (Collection<String> collection3 : collection2) {
            ArrayList arrayList2 = new ArrayList(b0.q(collection3, 10));
            for (String str : collection3) {
                Regex regex = in.swiggy.localsearch.extensions.a.f85070a;
                str.getClass();
                String lowerCase = StringsKt.v0(str, SafeJsonPrimitive.NULL_CHAR, FilenameUtils.EXTENSION_SEPARATOR, ',').toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                arrayList2.add(lowerCase);
            }
            arrayList.add(arrayList2);
        }
        for (List<String> list : arrayList) {
            for (String str2 : list) {
                Regex regex2 = in.swiggy.localsearch.extensions.a.f85070a;
                str2.getClass();
                String lowerCase2 = StringsKt.v0(str2, SafeJsonPrimitive.NULL_CHAR, FilenameUtils.EXTENSION_SEPARATOR, ',').toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                Set set = (Set) linkedHashMap.get(lowerCase2);
                if (set != null) {
                    setI0 = CollectionsKt.H0(set);
                    setI0.addAll(list);
                } else {
                    setI0 = CollectionsKt.I0(list);
                }
                linkedHashMap.put(lowerCase2, setI0);
            }
        }
        this.f85083a = linkedHashMap;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f85083a.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof Set)) {
            return false;
        }
        return this.f85083a.containsValue((Set) obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f85083a.entrySet();
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        ArrayList arrayListA = in.swiggy.localsearch.extensions.a.a((String) obj);
        ArrayList arrayList = new ArrayList(b0.q(arrayListA, 10));
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(lowerCase);
        }
        List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList));
        String[] strArr = (String[]) listE0.toArray(new String[0]);
        Set setD = y0.d(Arrays.copyOf(strArr, strArr.length));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listE0.iterator();
        while (it2.hasNext()) {
            Iterable iterable = (Set) this.f85083a.get((String) it2.next());
            if (iterable == null) {
                iterable = EmptySet.f87282a;
            }
            f0.u(iterable, arrayList2);
        }
        setD.addAll(arrayList2);
        return setD;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f85083a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f85083a.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f85083a.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f85083a.values();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
