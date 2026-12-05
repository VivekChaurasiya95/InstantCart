package androidx.compose.animation;

import android.view.View;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.SearchAutoSuggestRoute;
import in.swiggy.android.compose.screen.host.SearchPreSearchRoute;
import in.swiggy.android.compose.screen.host.SearchResultRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.a3;
import in.swiggy.android.compose.screen.host.h3;
import in.swiggy.android.compose.screen.host.o2;
import in.swiggy.android.compose.screen.host.x2;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonRequester$request$$inlined$map$1$2$1;
import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.rig.compose.kit.z1;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.mobilenativefoundation.store.store5.impl.FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2810a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2812d;

    public n(androidx.compose.animation.core.q1 q1Var, androidx.compose.runtime.snapshots.s sVar, androidx.collection.g0 g0Var) {
        this.f2810a = 1;
        this.b = q1Var;
        this.f2811c = sVar;
        this.f2812d = g0Var;
    }

    /* JADX WARN: Code duplicated, block: B:175:0x03d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x03d5 A[LOOP:1: B:163:0x035d->B:176:0x03d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x0189  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [kotlinx.coroutines.flow.h] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        char c2;
        ComposeHostRoute searchResultRoute;
        SkeletonRequester$request$$inlined$map$1$2$1 skeletonRequester$request$$inlined$map$1$2$1;
        FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1 fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1;
        Object jVar;
        ?? r5;
        Object obj2;
        int i2 = this.f2810a;
        in.swiggy.android.compose.search.core.b1 b1Var = in.swiggy.android.compose.search.core.b1.f36082a;
        Object obj3 = "call to 'resume' before 'invoke' with coroutine";
        ?? r6 = -2147483648;
        int i3 = 0;
        Object obj4 = this.f2812d;
        Object obj5 = this.b;
        Object obj6 = this.f2811c;
        switch (i2) {
            case 0:
                androidx.compose.animation.core.q1 q1Var = (androidx.compose.animation.core.q1) obj5;
                ((androidx.compose.runtime.u1) ((androidx.compose.runtime.t1) obj6)).setValue(Boolean.valueOf(((Boolean) obj).booleanValue() ? ((Boolean) ((Function2) ((androidx.compose.runtime.h1) obj4).getValue()).invoke(q1Var.f2630a.h(), ((w2) q1Var.f2632d).getValue())).booleanValue() : false));
                return Unit.f87273a;
            case 1:
                ((Boolean) obj).getClass();
                androidx.navigation3.ui.a aVar = new androidx.navigation3.ui.a((androidx.navigation3.scene.b) ((w2) ((androidx.compose.animation.core.q1) obj5).f2632d).getValue());
                androidx.compose.runtime.snapshots.s sVar = (androidx.compose.runtime.snapshots.s) obj6;
                for (androidx.navigation3.ui.a aVar2 : CollectionsKt.E0(sVar.f6763c)) {
                    if (!Intrinsics.e(aVar2, aVar)) {
                        sVar.remove(aVar2);
                    }
                }
                androidx.collection.g0 g0Var = (androidx.collection.g0) obj4;
                long[] jArr = g0Var.f2133a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j2 = jArr[i4];
                        char c3 = 7;
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            int i6 = i3;
                            while (i6 < i5) {
                                if ((j2 & 255) < 128) {
                                    int i7 = (i4 << 3) + i6;
                                    c2 = c3;
                                    Object obj7 = g0Var.b[i7];
                                    float f2 = g0Var.f2134c[i7];
                                    if (!Intrinsics.e((androidx.navigation3.ui.a) obj7, aVar)) {
                                        g0Var.f2136e--;
                                        long[] jArr2 = g0Var.f2133a;
                                        int i8 = g0Var.f2135d;
                                        int i9 = i7 >> 3;
                                        int i10 = (i7 & 7) << 3;
                                        long j3 = (jArr2[i9] & (~(255 << i10))) | (254 << i10);
                                        jArr2[i9] = j3;
                                        jArr2[(((i7 - 7) & i8) + (i8 & 7)) >> 3] = j3;
                                        g0Var.b[i7] = null;
                                    }
                                } else {
                                    c2 = c3;
                                }
                                j2 >>= 8;
                                i6++;
                                c3 = c2;
                            }
                            if (i5 == 8) {
                                if (i4 != length) {
                                    i4++;
                                    i3 = 0;
                                }
                            }
                        } else if (i4 != length) {
                            i4++;
                            i3 = 0;
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.compose.search.suggestion.f fVar = (in.swiggy.android.compose.search.suggestion.f) obj;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj5;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj4;
                in.swiggy.android.compose.search.suggestion.k kVar = (in.swiggy.android.compose.search.suggestion.k) obj6;
                fVar.getClass();
                String str = fVar.f37571a;
                String str2 = fVar.b;
                long j4 = fVar.f37572c;
                in.swiggy.android.compose.search.core.p0 p0Var = kVar.f37585h;
                if (p0Var != null) {
                    in.swiggy.android.compose.search.core.z0 z0Var = p0Var.f36126a;
                    String str3 = p0Var.f36133i;
                    String str4 = p0Var.f36132h;
                    in.swiggy.android.compose.search.suggestion.e eVar = fVar.f37573d;
                    if (!(eVar instanceof in.swiggy.android.compose.search.suggestion.b) || ((in.swiggy.android.compose.search.suggestion.b) eVar).f37561c ? !(!kVar.W3() || !Intrinsics.e(str, str4) || !Intrinsics.e(str2, str3) || j4 != z0Var.f36161g) : !(kVar.o || !Intrinsics.e(str, str4) || !Intrinsics.e(str2, str3) || j4 != z0Var.f36161g)) {
                        if (Intrinsics.e(str, ((in.swiggy.android.compose.search.navigation.j) h1Var2.getValue()).f36384a.f34590g) && Intrinsics.e(str2, ((in.swiggy.android.compose.search.core.p0) h1Var.getValue()).f36133i) && j4 == ((in.swiggy.android.compose.search.core.p0) h1Var.getValue()).f36126a.f36161g) {
                            ((in.swiggy.android.compose.search.navigation.j) h1Var2.getValue()).b.invoke(new in.swiggy.android.compose.search.core.g(fVar));
                        }
                    }
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.compose.search.core.f1 f1Var = (in.swiggy.android.compose.search.core.f1) obj;
                String str5 = ((SearchRoute) obj5).f34591h;
                ((in.swiggy.android.compose.search.navigation.c0) obj6).f36346g.a(f1Var.b);
                in.swiggy.android.compose.search.core.e1 e1Var = f1Var.b;
                if (Intrinsics.e(e1Var, b1Var)) {
                    searchResultRoute = new SearchPreSearchRoute(str5, null);
                } else if (Intrinsics.e(e1Var, in.swiggy.android.compose.search.core.d1.f36088a)) {
                    searchResultRoute = new SearchAutoSuggestRoute(str5, "", null);
                } else {
                    if (!Intrinsics.e(e1Var, in.swiggy.android.compose.search.core.c1.f36085a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    searchResultRoute = new SearchResultRoute(str5, f1Var.f36096a.f36156a, null);
                }
                o2 o2Var = (o2) obj4;
                o2Var.getClass();
                str5.getClass();
                h3 h3Var = o2Var.f35321a;
                in.swiggy.android.compose.screen.host.u0 u0Var = h3Var.f34994c;
                ComposeHostRoute composeHostRouteB = h3Var.b();
                if (composeHostRouteB != null && Intrinsics.e(composeHostRouteB.getF34584d(), str5)) {
                    a3 a3VarA = h3Var.b.a(searchResultRoute);
                    x2 x2Var = a3VarA instanceof x2 ? (x2) a3VarA : null;
                    if (x2Var != null && x2Var.a(composeHostRouteB)) {
                        u0Var.a(searchResultRoute, str5);
                    }
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.compose.search.presearch.h hVar = (in.swiggy.android.compose.search.presearch.h) obj;
                if (hVar == null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (Intrinsics.e(hVar.f36472a, ((in.swiggy.android.compose.search.navigation.j) ((androidx.compose.runtime.h1) obj4).getValue()).f36384a.f34590g) && Intrinsics.e(((in.swiggy.android.compose.search.core.p0) ((androidx.compose.runtime.h1) obj5).getValue()).b, b1Var)) {
                    View view = (View) obj6;
                    view.announceForAccessibility(view.getContext().getString(in.swiggy.android.compose.search.a.search_content_loaded));
                }
                return Unit.f87273a;
            case 5:
                if (dVar instanceof SkeletonRequester$request$$inlined$map$1$2$1) {
                    skeletonRequester$request$$inlined$map$1$2$1 = (SkeletonRequester$request$$inlined$map$1$2$1) dVar;
                    int i11 = skeletonRequester$request$$inlined$map$1$2$1.b;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        skeletonRequester$request$$inlined$map$1$2$1.b = i11 - Integer.MIN_VALUE;
                    } else {
                        skeletonRequester$request$$inlined$map$1$2$1 = new SkeletonRequester$request$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    skeletonRequester$request$$inlined$map$1$2$1 = new SkeletonRequester$request$$inlined$map$1$2$1(this, dVar);
                }
                Object obj8 = skeletonRequester$request$$inlined$map$1$2$1.f42029a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = skeletonRequester$request$$inlined$map$1$2$1.b;
                if (i12 == 0) {
                    kotlin.l.b(obj8);
                    in.swiggy.android.discovery.pageskeleton.request.i iVar = (in.swiggy.android.discovery.pageskeleton.request.i) obj;
                    in.swiggy.android.discovery.pageskeleton.request.f.b((in.swiggy.android.discovery.pageskeleton.request.f) obj5, iVar, ((in.swiggy.android.discovery.pageskeleton.request.c) obj4).f42052a);
                    skeletonRequester$request$$inlined$map$1$2$1.b = 1;
                    if (((kotlinx.coroutines.flow.h) obj6).emit(iVar, skeletonRequester$request$$inlined$map$1$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i12 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj8);
                }
                return Unit.f87273a;
            case 6:
                a2 a2Var = (a2) obj;
                in.swiggy.android.rating.compose.screen.g gVar = (in.swiggy.android.rating.compose.screen.g) obj6;
                in.swiggy.android.rating.compose.screen.p pVar = (in.swiggy.android.rating.compose.screen.p) obj5;
                in.swiggy.android.compose.navigation.e eVar2 = (in.swiggy.android.compose.navigation.e) obj4;
                if (a2Var instanceof in.swiggy.android.widget.compose.kit.h1) {
                    in.swiggy.android.widget.compose.kit.h1 h1Var3 = (in.swiggy.android.widget.compose.kit.h1) a2Var;
                    gVar.b.r(h1Var3.f69901a, h1Var3.b, h1Var3.f69902c, h1Var3.f69903d, h1Var3.f69904e);
                } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.n1) {
                    eVar2.a(new in.swiggy.android.compose.navigation.kit.a(((in.swiggy.android.widget.compose.kit.n1) a2Var).f69937a));
                } else if (a2Var instanceof in.swiggy.android.widget.compose.kit.d1) {
                    in.swiggy.android.overlays.imRatingCrouton.util.a.c(pVar.f62416e, "store-rating-instamart");
                    gVar.b(eVar2, pVar.O3(false));
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.widget.primary.filters.compose.a aVar3 = (in.swiggy.android.widget.primary.filters.compose.a) obj;
                androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) obj5;
                androidx.compose.runtime.h1 h1Var5 = (androidx.compose.runtime.h1) obj4;
                boolean z = aVar3.f76282a;
                in.swiggy.android.widget.primary.filters.compose.kit.j jVar2 = aVar3.b;
                in.swiggy.android.widget.primary.filters.compose.b bVar = (in.swiggy.android.widget.primary.filters.compose.b) obj6;
                if (z) {
                    if (!bVar.b) {
                        bVar.f76283a = true;
                        List list = in.swiggy.android.widget.primary.filters.compose.l.f76400a;
                        if (!jVar2.equals((in.swiggy.android.widget.primary.filters.compose.kit.j) h1Var5.getValue())) {
                            ((Function1) h1Var4.getValue()).invoke(jVar2);
                        }
                    }
                } else if (bVar.f76283a) {
                    bVar.f76283a = false;
                    List list2 = in.swiggy.android.widget.primary.filters.compose.l.f76400a;
                    if (!jVar2.equals((in.swiggy.android.widget.primary.filters.compose.kit.j) h1Var5.getValue())) {
                        ((Function1) h1Var4.getValue()).invoke(jVar2);
                    }
                }
                return Unit.f87273a;
            case 8:
                ((Boolean) obj).getClass();
                if (!((Boolean) ((y2) obj6).getValue()).booleanValue()) {
                    return Unit.f87273a;
                }
                ((Ref$BooleanRef) obj5).f87424a = true;
                ((z1) obj4).f77863k.invoke(in.swiggy.android.widget.rig.compose.kit.u1.f77824a);
                return Unit.f87273a;
            default:
                if (dVar instanceof FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1) {
                    fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1 = (FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i13 = fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.b = i13 - Integer.MIN_VALUE;
                    } else {
                        fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1 = new FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1 = new FetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj9 = fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90526a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i14 = fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.b;
                try {
                    if (i14 != 0) {
                        if (i14 == 1) {
                            obj2 = fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90530f;
                            obj3 = fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90529e;
                            kotlinx.coroutines.flow.h hVar2 = fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90527c;
                            kotlin.l.b(obj9);
                            r6 = hVar2;
                        } else {
                            if (i14 != 2) {
                                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.l.b(obj9);
                        }
                        return Unit.f87273a;
                    }
                    kotlin.l.b(obj9);
                    kotlinx.coroutines.flow.h hVar3 = (kotlinx.coroutines.flow.h) obj6;
                    obj3 = (org.mobilenativefoundation.store.store5.d) obj;
                    if (obj3 instanceof org.mobilenativefoundation.store.store5.b) {
                        obj2 = ((org.mobilenativefoundation.store.store5.b) obj3).f90507a;
                        obj2.getClass();
                        r6 = hVar3;
                    } else {
                        if (!(obj3 instanceof org.mobilenativefoundation.store.store5.c)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        jVar = new org.mobilenativefoundation.store.store5.j(((org.mobilenativefoundation.store.store5.c) obj3).f90508a, new org.mobilenativefoundation.store.store5.o(null));
                        r5 = hVar3;
                    }
                    fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90527c = null;
                    fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90529e = null;
                    fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90530f = null;
                    fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.b = 2;
                    if (r5.emit(jVar, fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    return Unit.f87273a;
                    ((org.mobilenativefoundation.store.store5.b) obj3).getClass();
                    jVar = new org.mobilenativefoundation.store.store5.i(obj2, new org.mobilenativefoundation.store.store5.o(null));
                    r5 = r6;
                    break;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Throwable th) {
                    ((org.mobilenativefoundation.store.store5.b) obj3).getClass();
                    jVar = new org.mobilenativefoundation.store.store5.j(th, new org.mobilenativefoundation.store.store5.o(null));
                    r5 = r6;
                }
                fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90527c = null;
                fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90529e = null;
                fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.f90530f = null;
                fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1.b = 2;
                if (r5.emit(jVar, fetcherController$fetchers$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ n(int i2, Object obj, Object obj2, Object obj3) {
        this.f2810a = i2;
        this.f2811c = obj;
        this.b = obj2;
        this.f2812d = obj3;
    }

    public /* synthetic */ n(Object obj, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, int i2) {
        this.f2810a = i2;
        this.f2811c = obj;
        this.f2812d = h1Var;
        this.b = h1Var2;
    }
}
