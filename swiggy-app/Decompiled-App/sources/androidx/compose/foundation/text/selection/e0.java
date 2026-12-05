package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f5149a;
    public final /* synthetic */ kotlinx.coroutines.d0 b;

    public e0(androidx.compose.animation.core.b bVar, kotlinx.coroutines.d0 d0Var) {
        this.f5149a = bVar;
        this.b = d0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        long j2 = ((androidx.compose.ui.geometry.b) obj).f6991a;
        androidx.compose.animation.core.b bVar = this.f5149a;
        if ((((androidx.compose.ui.geometry.b) bVar.d()).f6991a & 9223372034707292159L) == 9205357640488583168L || (j2 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.b) bVar.d()).f6991a & 4294967295L)) == Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            Object objF = bVar.f(new androidx.compose.ui.geometry.b(j2), dVar);
            return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
        }
        kotlinx.coroutines.n.w(this.b, null, null, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1(bVar, j2, null), 3);
        return Unit.f87273a;
    }
}
