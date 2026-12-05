package androidx.room;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11800a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String[] f11801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f11802d;

    public e0(Ref$ObjectRef ref$ObjectRef, kotlinx.coroutines.flow.h hVar, String[] strArr, int[] iArr) {
        this.f11800a = ref$ObjectRef;
        this.b = hVar;
        this.f11801c = strArr;
        this.f11802d = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r10.emit(r2, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
    
        if (r10.emit(r2, r3) == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        return r4;
     */
    @Override // kotlinx.coroutines.flow.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(int[] iArr, kotlin.coroutines.d dVar) {
        TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 triggerBasedInvalidationTracker$createFlow$1$2$emit$1;
        e0 e0Var = this;
        int[] iArr2 = iArr;
        if (dVar instanceof TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) {
            triggerBasedInvalidationTracker$createFlow$1$2$emit$1 = (TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) dVar;
            int i2 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11634e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11634e = i2 - Integer.MIN_VALUE;
            } else {
                triggerBasedInvalidationTracker$createFlow$1$2$emit$1 = new TriggerBasedInvalidationTracker$createFlow$1$2$emit$1(e0Var, dVar);
            }
        } else {
            triggerBasedInvalidationTracker$createFlow$1$2$emit$1 = new TriggerBasedInvalidationTracker$createFlow$1$2$emit$1(e0Var, dVar);
        }
        Object obj = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11632c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11634e;
        Object obj2 = null;
        if (i3 == 0) {
            kotlin.l.b(obj);
            Ref$ObjectRef ref$ObjectRef = e0Var.f11800a;
            Object obj3 = ref$ObjectRef.f87429a;
            String[] strArr = e0Var.f11801c;
            kotlinx.coroutines.flow.h hVar = e0Var.b;
            if (obj3 == null) {
                Set setU = kotlin.collections.x.U(strArr);
                triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11631a = e0Var;
                triggerBasedInvalidationTracker$createFlow$1$2$emit$1.b = iArr2;
                triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11634e = 1;
            } else {
                ArrayList arrayList = new ArrayList();
                int length = strArr.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    String str = strArr[i4];
                    int i6 = i5 + 1;
                    Object obj4 = ref$ObjectRef.f87429a;
                    if (obj4 == null) {
                        Object obj5 = obj2;
                        defpackage.e.f("Required value was null.");
                        return obj5;
                    }
                    Object obj6 = obj2;
                    int i7 = e0Var.f11802d[i5];
                    if (((int[]) obj4)[i7] != iArr2[i7]) {
                        arrayList.add(str);
                    }
                    i4++;
                    obj2 = obj6;
                    i5 = i6;
                }
                if (!arrayList.isEmpty()) {
                    Set setI0 = CollectionsKt.I0(arrayList);
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11631a = e0Var;
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$1.b = iArr2;
                    triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11634e = 2;
                }
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int[] iArr3 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.b;
            e0 e0Var2 = triggerBasedInvalidationTracker$createFlow$1$2$emit$1.f11631a;
            kotlin.l.b(obj);
            iArr2 = iArr3;
            e0Var = e0Var2;
        }
        e0Var.f11800a.f87429a = iArr2;
        return Unit.f87273a;
    }
}
