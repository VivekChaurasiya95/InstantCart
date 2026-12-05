package dagger.android;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.internal.e;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f27358a;

    public c(Map map, Map map2) {
        if (!map.isEmpty()) {
            int size = map2.size() + map.size();
            LinkedHashMap linkedHashMap = new LinkedHashMap(size < 3 ? size + 1 : size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE);
            linkedHashMap.putAll(map2);
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(((Class) entry.getKey()).getName(), entry.getValue());
            }
            map2 = Collections.unmodifiableMap(linkedHashMap);
        }
        this.f27358a = map2;
    }

    public final boolean a(Object obj) {
        javax.inject.a aVar = (javax.inject.a) this.f27358a.get(obj.getClass().getName());
        if (aVar == null) {
            return false;
        }
        a aVar2 = (a) aVar.get();
        try {
            b bVarA = aVar2.a(obj);
            e.g(bVarA, "%s.create(I) should not return null.", aVar2.getClass());
            bVarA.inject(obj);
            return true;
        } catch (ClassCastException e2) {
            final String strP = l.p(aVar2.getClass().getCanonicalName(), " does not implement AndroidInjector.Factory<", obj.getClass().getCanonicalName(), ">");
            throw new RuntimeException(strP, e2) { // from class: dagger.android.DispatchingAndroidInjector$InvalidInjectorBindingException
            };
        }
    }

    @Override // dagger.android.b
    public final void inject(Object obj) {
        if (a(obj)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.f27358a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        throw new IllegalArgumentException(arrayList.isEmpty() ? w.D("No injector factory bound for Class<", obj.getClass().getCanonicalName(), ">") : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", obj.getClass().getCanonicalName(), arrayList));
    }
}
