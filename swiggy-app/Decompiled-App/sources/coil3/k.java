package coil3;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13675a;

    public /* synthetic */ k(int i2) {
        this.f13675a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 0;
        switch (this.f13675a) {
            case 0:
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                return kotlinx.coroutines.internal.m.f88127a.f87714d;
            case 1:
                return (coil3.disk.h) coil3.disk.i.f13591a.getF87262a();
            case 2:
                List listS0 = CollectionsKt.s0(new p(0), (List) coil3.util.j.f13889a.getF87262a());
                ArrayList arrayList = new ArrayList();
                int size = listS0.size();
                while (i2 < size) {
                    ((coil3.network.ktor3.internal.b) listS0.get(i2)).getClass();
                    arrayList.add(new Pair(new coil3.network.i(new androidx.navigationevent.compose.c(7)), kotlin.jvm.internal.q.a(t.class)));
                    i2++;
                }
                return arrayList;
            default:
                List listS1 = CollectionsKt.s0(new p(1), (List) coil3.util.j.b.getF87262a());
                ArrayList arrayList2 = new ArrayList();
                int size2 = listS1.size();
                while (i2 < size2) {
                    ((coil3.svg.internal.b) listS1.get(i2)).getClass();
                    arrayList2.add(new coil3.svg.e());
                    i2++;
                }
                return arrayList2;
        }
    }
}
