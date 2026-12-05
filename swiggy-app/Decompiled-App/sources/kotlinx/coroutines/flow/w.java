package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88079a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ w(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f88079a = i2;
        this.b = ref$ObjectRef;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f88079a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        switch (i2) {
            case 0:
                ref$ObjectRef.f87429a = obj;
                throw new AbortFlowException(this);
            default:
                if (ref$ObjectRef.f87429a == kotlinx.coroutines.flow.internal.b.b) {
                    ref$ObjectRef.f87429a = obj;
                    return Unit.f87273a;
                }
                com.google.gson.internal.c.t("Flow has more than one element");
                return null;
        }
    }
}
