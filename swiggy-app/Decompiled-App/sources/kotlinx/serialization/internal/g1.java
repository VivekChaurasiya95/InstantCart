package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88525a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g1(Object obj, int i2) {
        this.f88525a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f88525a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                kotlinx.serialization.descriptors.a aVar = (kotlinx.serialization.descriptors.a) obj;
                aVar.getClass();
                List list = (List) ((b0) obj2).f88509d;
                list.getClass();
                aVar.b = list;
                break;
            case 1:
                kotlinx.serialization.json.internal.o oVar = (kotlinx.serialization.json.internal.o) obj2;
                kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) obj;
                lVar.getClass();
                oVar.b0((String) CollectionsKt.c0((ArrayList) oVar.f7738a), lVar);
                break;
            default:
                kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) obj;
                lVar2.getClass();
                ((Ref$ObjectRef) obj2).f87429a = lVar2;
                break;
        }
        return Unit.f87273a;
    }
}
