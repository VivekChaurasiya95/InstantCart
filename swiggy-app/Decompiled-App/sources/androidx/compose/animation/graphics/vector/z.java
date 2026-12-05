package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.b2;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2793a;

    public z(ArrayList arrayList) {
        this.f2793a = arrayList;
    }

    @Override // androidx.compose.animation.core.y1
    public final long b(androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2, androidx.compose.animation.core.o oVar3) {
        Pair pair = (Pair) CollectionsKt.c0(this.f2793a);
        return ((b2) pair.b).b(oVar, oVar2, oVar3) + ((Number) pair.f87263a).longValue();
    }

    @Override // androidx.compose.animation.core.y1
    public final androidx.compose.animation.core.o f(long j2, androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2, androidx.compose.animation.core.o oVar3) {
        Pair pairH = h(j2);
        return ((b2) pairH.b).f(j2 - ((Number) pairH.f87263a).longValue(), oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.y1
    public final androidx.compose.animation.core.o g(long j2, androidx.compose.animation.core.o oVar, androidx.compose.animation.core.o oVar2, androidx.compose.animation.core.o oVar3) {
        Pair pairH = h(j2);
        return ((b2) pairH.b).g(j2 - ((Number) pairH.f87263a).longValue(), oVar, oVar2, oVar3);
    }

    public final Pair h(long j2) {
        Object objPrevious;
        ArrayList arrayList = this.f2793a;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((Number) ((Pair) objPrevious).f87263a).longValue() > j2);
        Pair pair = (Pair) objPrevious;
        return pair == null ? (Pair) CollectionsKt.U(arrayList) : pair;
    }
}
