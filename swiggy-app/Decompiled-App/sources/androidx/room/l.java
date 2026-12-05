package androidx.room;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11826a;

    public l(int i2) {
        this.f11826a = kotlinx.coroutines.flow.i.a(new int[i2]);
    }

    public void a(androidx.room.migration.a aVar) {
        aVar.getClass();
        int i2 = aVar.f11830a;
        int i3 = aVar.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f11826a;
        Integer numValueOf = Integer.valueOf(i2);
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i3))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i3)) + " with " + aVar);
        }
        treeMap2.put(Integer.valueOf(i3), aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public CoroutineSingletons b(e0 e0Var, ContinuationImpl continuationImpl) {
        ObservedTableVersions$collect$1 observedTableVersions$collect$1;
        if (continuationImpl instanceof ObservedTableVersions$collect$1) {
            observedTableVersions$collect$1 = (ObservedTableVersions$collect$1) continuationImpl;
            int i2 = observedTableVersions$collect$1.f11616c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                observedTableVersions$collect$1.f11616c = i2 - Integer.MIN_VALUE;
            } else {
                observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, continuationImpl);
            }
        } else {
            observedTableVersions$collect$1 = new ObservedTableVersions$collect$1(this, continuationImpl);
        }
        Object obj = observedTableVersions$collect$1.f11615a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = observedTableVersions$collect$1.f11616c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            q0 q0Var = (q0) this.f11826a;
            observedTableVersions$collect$1.f11616c = 1;
            if (q0Var.collect(e0Var, observedTableVersions$collect$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }

    public l() {
        this.f11826a = new LinkedHashMap();
    }
}
