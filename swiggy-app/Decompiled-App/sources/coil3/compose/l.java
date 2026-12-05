package coil3.compose;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f13507a = new l();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(coil3.o oVar, coil3.request.f fVar, ContinuationImpl continuationImpl) {
        AsyncImagePreviewHandler$Companion$Default$1$handle$1 asyncImagePreviewHandler$Companion$Default$1$handle$1;
        if (continuationImpl instanceof AsyncImagePreviewHandler$Companion$Default$1$handle$1) {
            asyncImagePreviewHandler$Companion$Default$1$handle$1 = (AsyncImagePreviewHandler$Companion$Default$1$handle$1) continuationImpl;
            int i2 = asyncImagePreviewHandler$Companion$Default$1$handle$1.f13459d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                asyncImagePreviewHandler$Companion$Default$1$handle$1.f13459d = i2 - Integer.MIN_VALUE;
            } else {
                asyncImagePreviewHandler$Companion$Default$1$handle$1 = new AsyncImagePreviewHandler$Companion$Default$1$handle$1(this, continuationImpl);
            }
        } else {
            asyncImagePreviewHandler$Companion$Default$1$handle$1 = new AsyncImagePreviewHandler$Companion$Default$1$handle$1(this, continuationImpl);
        }
        Object objB = asyncImagePreviewHandler$Companion$Default$1$handle$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = asyncImagePreviewHandler$Companion$Default$1$handle$1.f13459d;
        if (i3 == 0) {
            kotlin.l.b(objB);
            asyncImagePreviewHandler$Companion$Default$1$handle$1.f13457a = fVar;
            asyncImagePreviewHandler$Companion$Default$1$handle$1.f13459d = 1;
            objB = oVar.b(fVar, asyncImagePreviewHandler$Companion$Default$1$handle$1);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar = asyncImagePreviewHandler$Companion$Default$1$handle$1.f13457a;
            kotlin.l.b(objB);
        }
        coil3.request.i iVar = (coil3.request.i) objB;
        if (iVar instanceof coil3.request.n) {
            coil3.request.n nVar = (coil3.request.n) iVar;
            return new g(in.swiggy.android.instamart_widgets.di.b.m(nVar.f13839a, fVar.f13807a, 1), nVar);
        }
        if (!(iVar instanceof coil3.request.b)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        coil3.request.b bVar = (coil3.request.b) iVar;
        coil3.j jVar = bVar.f13773a;
        return new e(jVar != null ? in.swiggy.android.instamart_widgets.di.b.m(jVar, fVar.f13807a, 1) : null, bVar);
    }
}
