package kotlinx.serialization;

import com.facebook.internal.x;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.q1;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88497a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f88497a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f88497a;
        f fVar = this.b;
        kotlinx.serialization.descriptors.a aVar = (kotlinx.serialization.descriptors.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                com.facebook.appevents.j.V(t.f87459a);
                q1 q1Var = z1.b;
                EmptyList emptyList = EmptyList.f87280a;
                aVar.a("type", q1Var, emptyList);
                aVar.a("value", x.v("kotlinx.serialization.Sealed<" + fVar.f88498a.f() + '>', kotlinx.serialization.descriptors.h.b, new SerialDescriptor[0], new e(fVar, 1)), emptyList);
                List list = fVar.b;
                list.getClass();
                aVar.b = list;
                break;
            default:
                aVar.getClass();
                for (Map.Entry entry : fVar.f88501e.entrySet()) {
                    aVar.a((String) entry.getKey(), ((KSerializer) entry.getValue()).getDescriptor(), EmptyList.f87280a);
                }
                break;
        }
        return Unit.f87273a;
    }
}
