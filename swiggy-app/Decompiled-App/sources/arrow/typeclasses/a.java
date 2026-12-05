package arrow.typeclasses;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.z;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ k[] f12923a;
    public static final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f12924c;

    static {
        r rVar = q.f87457a;
        rVar.getClass();
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(new p(a.class, "arrow-core-data"), "coroutineImplClass", "getCoroutineImplClass()Ljava/lang/Class;");
        rVar.getClass();
        rVar.getClass();
        f12923a = new k[]{propertyReference0Impl, new PropertyReference0Impl(new p(a.class, "arrow-core-data"), "completionField", "getCompletionField()Ljava/lang/reflect/Field;")};
        b = LazyKt.lazy(ContinuationUtilsKt$coroutineImplClass$2.b);
        f12924c = LazyKt.lazy(ContinuationUtilsKt$completionField$2.b);
    }

    public static final List a(kotlin.coroutines.d dVar) throws IllegalAccessException {
        k[] kVarArr = f12923a;
        k kVar = kVarArr[0];
        if (!((Class) b.getF87262a()).isInstance(dVar)) {
            return EmptyList.f87280a;
        }
        Field[] declaredFields = dVar.getClass().getDeclaredFields();
        declaredFields.getClass();
        int iA = o0.a(declaredFields.length);
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Field field : declaredFields) {
            field.getClass();
            field.setAccessible(true);
            linkedHashMap.put(field.getName(), field.get(dVar));
        }
        List listC = z.c(linkedHashMap);
        k kVar2 = kVarArr[1];
        Object obj = ((Field) f12924c.getF87262a()).get(dVar);
        if (obj == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
        }
        List listA = a((kotlin.coroutines.d) obj);
        if (listA == null) {
            return listC;
        }
        return CollectionsKt.j0(listA, listC);
    }

    public static final void b(List list, kotlin.coroutines.d dVar) throws IllegalAccessException {
        list.getClass();
        k[] kVarArr = f12923a;
        k kVar = kVarArr[0];
        if (((Class) b.getF87262a()).isInstance(dVar)) {
            Map map = (Map) CollectionsKt.U(list);
            Field[] declaredFields = dVar.getClass().getDeclaredFields();
            declaredFields.getClass();
            for (Field field : declaredFields) {
                field.getClass();
                if (map.containsKey(field.getName())) {
                    field.setAccessible(true);
                    field.set(dVar, map.get(field.getName()));
                }
            }
            k kVar2 = kVarArr[1];
            Object obj = ((Field) f12924c.getF87262a()).get(dVar);
            if (obj == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            }
            b(list.subList(1, list.size()), (kotlin.coroutines.d) obj);
        }
    }
}
