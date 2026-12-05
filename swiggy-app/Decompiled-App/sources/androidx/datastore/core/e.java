package androidx.datastore.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object a(List list, h hVar, ContinuationImpl continuationImpl) throws Throwable {
        DataMigrationInitializer$Companion$runMigrations$1 dataMigrationInitializer$Companion$runMigrations$1;
        List list2;
        Ref$ObjectRef ref$ObjectRef;
        Iterator it;
        Throwable th;
        Function1 function1;
        if (continuationImpl instanceof DataMigrationInitializer$Companion$runMigrations$1) {
            dataMigrationInitializer$Companion$runMigrations$1 = (DataMigrationInitializer$Companion$runMigrations$1) continuationImpl;
            int i2 = dataMigrationInitializer$Companion$runMigrations$1.f10159d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataMigrationInitializer$Companion$runMigrations$1.f10159d = i2 - Integer.MIN_VALUE;
            } else {
                dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(continuationImpl);
            }
        } else {
            dataMigrationInitializer$Companion$runMigrations$1 = new DataMigrationInitializer$Companion$runMigrations$1(continuationImpl);
        }
        Object obj = dataMigrationInitializer$Companion$runMigrations$1.f10158c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataMigrationInitializer$Companion$runMigrations$1.f10159d;
        if (i3 != 0) {
            if (i3 == 1) {
                list2 = (List) dataMigrationInitializer$Companion$runMigrations$1.f10157a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = dataMigrationInitializer$Companion$runMigrations$1.b;
                ref$ObjectRef = (Ref$ObjectRef) dataMigrationInitializer$Companion$runMigrations$1.f10157a;
                try {
                    kotlin.l.b(obj);
                } catch (Throwable th2) {
                    Object obj3 = ref$ObjectRef.f87429a;
                    if (obj3 == null) {
                        ref$ObjectRef.f87429a = th2;
                    } else {
                        kotlin.e.a((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                dataMigrationInitializer$Companion$runMigrations$1.f10157a = ref$ObjectRef;
                dataMigrationInitializer$Companion$runMigrations$1.b = it;
                dataMigrationInitializer$Companion$runMigrations$1.f10159d = 2;
                if (function1.invoke(dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) ref$ObjectRef.f87429a;
            if (th == null) {
                return Unit.f87273a;
            }
            throw th;
        }
        kotlin.l.b(obj);
        ArrayList arrayList = new ArrayList();
        Function2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(list, arrayList, null);
        dataMigrationInitializer$Companion$runMigrations$1.f10157a = arrayList;
        dataMigrationInitializer$Companion$runMigrations$1.f10159d = 1;
        if (hVar.a(dataMigrationInitializer$Companion$runMigrations$2, dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        ref$ObjectRef = new Ref$ObjectRef();
        it = list2.iterator();
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            dataMigrationInitializer$Companion$runMigrations$1.f10157a = ref$ObjectRef;
            dataMigrationInitializer$Companion$runMigrations$1.b = it;
            dataMigrationInitializer$Companion$runMigrations$1.f10159d = 2;
            if (function1.invoke(dataMigrationInitializer$Companion$runMigrations$1) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) ref$ObjectRef.f87429a;
        if (th == null) {
            return Unit.f87273a;
        }
        throw th;
    }
}
