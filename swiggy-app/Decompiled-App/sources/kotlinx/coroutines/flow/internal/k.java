package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.b f88033a;
    public final /* synthetic */ int b;

    public k(kotlinx.coroutines.channels.b bVar, int i2) {
        this.f88033a = bVar;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (kotlinx.coroutines.n.E(r0) == r1) goto L21;
     */
    @Override // kotlinx.coroutines.flow.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        CombineKt$combineInternal$2$1$1$emit$1 combineKt$combineInternal$2$1$1$emit$1;
        if (dVar instanceof CombineKt$combineInternal$2$1$1$emit$1) {
            combineKt$combineInternal$2$1$1$emit$1 = (CombineKt$combineInternal$2$1$1$emit$1) dVar;
            int i2 = combineKt$combineInternal$2$1$1$emit$1.f88009c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                combineKt$combineInternal$2$1$1$emit$1.f88009c = i2 - Integer.MIN_VALUE;
            } else {
                combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, dVar);
            }
        } else {
            combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, dVar);
        }
        Object obj2 = combineKt$combineInternal$2$1$1$emit$1.f88008a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = combineKt$combineInternal$2$1$1$emit$1.f88009c;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            IndexedValue indexedValue = new IndexedValue(this.b, obj);
            combineKt$combineInternal$2$1$1$emit$1.f88009c = 1;
            if (this.f88033a.n(indexedValue, combineKt$combineInternal$2$1$1$emit$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(obj2);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
        }
        return Unit.f87273a;
        combineKt$combineInternal$2$1$1$emit$1.f88009c = 2;
    }
}
