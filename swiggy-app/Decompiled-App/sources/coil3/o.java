package coil3;

import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil3.request.NullRequestDataException;
import coil3.size.Precision;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.g1;
import okio.e0;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f13766e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f13767a;
    public final in.swiggy.android.mndutils.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f13768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile /* synthetic */ int f13769d;

    static {
        AtomicIntegerFieldUpdater.newUpdater(o.class, PayUAnalyticsConstant.PA_CT_DATA_PARAM);
    }

    public o(n nVar) {
        this.f13767a = nVar;
        int i2 = 1;
        kotlinx.coroutines.n.a(kotlin.coroutines.g.c(kotlinx.coroutines.n.d(), new coil.f(a0.f87708a, i2)));
        androidx.browser.customtabs.d dVar = new androidx.browser.customtabs.d(this);
        in.swiggy.android.mndutils.m mVar = new in.swiggy.android.mndutils.m(this);
        this.b = mVar;
        androidx.camera.core.imagecapture.k kVar = new androidx.camera.core.imagecapture.k(nVar.f13695f);
        ArrayList arrayList = (ArrayList) kVar.f1365c;
        ArrayList arrayList2 = (ArrayList) kVar.b;
        ArrayList arrayList3 = (ArrayList) kVar.f1367e;
        ArrayList arrayList4 = (ArrayList) kVar.f1368f;
        coil3.request.d dVar2 = nVar.b;
        Object obj = dVar2.n.f13608a.get(l.f13677a);
        int i3 = 3;
        int i4 = 2;
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList2.add(new k(i4));
            arrayList4.add(new k(i3));
        }
        kVar.b(new coil3.map.a(0), kotlin.jvm.internal.q.a(Uri.class));
        kVar.b(new coil3.map.a(3), kotlin.jvm.internal.q.a(Integer.class));
        arrayList3.add(new Pair(new coil3.key.a(0), kotlin.jvm.internal.q.a(t.class)));
        kVar.a(new coil3.fetch.a(0), kotlin.jvm.internal.q.a(t.class));
        kVar.a(new coil3.fetch.a(4), kotlin.jvm.internal.q.a(t.class));
        kVar.a(new coil3.fetch.a(9), kotlin.jvm.internal.q.a(t.class));
        kVar.a(new coil3.fetch.a(6), kotlin.jvm.internal.q.a(Drawable.class));
        androidx.core.view.accessibility.d dVar3 = m.f13678a;
        Object obj2 = dVar2.n.f13608a.get(m.f13678a);
        kotlinx.coroutines.sync.f fVarA = kotlinx.coroutines.sync.g.a(((Number) (obj2 == null ? 4 : obj2)).intValue());
        int i5 = Build.VERSION.SDK_INT;
        Object obj3 = coil3.decode.k.f13544a;
        if (i5 >= 29) {
            Object obj4 = dVar2.n.f13608a.get(m.f13679c);
            if (((Boolean) (obj4 == null ? Boolean.TRUE : obj4)).booleanValue()) {
                Object obj5 = dVar2.n.f13608a.get(m.b);
                if (((coil3.decode.k) (obj5 == null ? obj3 : obj5)).equals(obj3)) {
                    arrayList4.add(new c(new coil3.decode.r(fVarA), 1));
                }
            }
        }
        Object obj6 = dVar2.n.f13608a.get(m.b);
        arrayList4.add(new c(new coil3.decode.b(fVarA, (coil3.decode.k) (obj6 != null ? obj6 : obj3)), 1));
        kVar.b(new coil3.map.a(1), kotlin.jvm.internal.q.a(File.class));
        kVar.a(new coil3.fetch.a(8), kotlin.jvm.internal.q.a(t.class));
        kVar.a(new coil3.fetch.a(i3), kotlin.jvm.internal.q.a(ByteBuffer.class));
        kVar.b(new coil3.map.a(4), kotlin.jvm.internal.q.a(String.class));
        kVar.b(new coil3.map.a(2), kotlin.jvm.internal.q.a(e0.class));
        arrayList3.add(new Pair(new coil3.key.a(1), kotlin.jvm.internal.q.a(t.class)));
        arrayList3.add(new Pair(new coil3.key.a(2), kotlin.jvm.internal.q.a(t.class)));
        kVar.a(new coil3.fetch.a(7), kotlin.jvm.internal.q.a(t.class));
        kVar.a(new coil3.fetch.a(2), kotlin.jvm.internal.q.a(byte[].class));
        kVar.a(new coil3.fetch.a(5), kotlin.jvm.internal.q.a(t.class));
        kVar.a(new coil3.fetch.a(i2), kotlin.jvm.internal.q.a(Bitmap.class));
        arrayList.add(new coil3.intercept.b(this, dVar, mVar));
        this.f13768c = new d(in.swiggy.android.orderdetails.utils.b.j0(arrayList), in.swiggy.android.orderdetails.utils.b.j0((ArrayList) kVar.f1366d), in.swiggy.android.orderdetails.utils.b.j0(arrayList3), in.swiggy.android.orderdetails.utils.b.j0(arrayList2), in.swiggy.android.orderdetails.utils.b.j0(arrayList4));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a8 A[Catch: all -> 0x003d, TryCatch #5 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0183, B:94:0x0189, B:101:0x01ae, B:97:0x0195, B:100:0x01a8, B:102:0x01b5, B:104:0x01b9, B:107:0x01c5, B:108:0x01ca), top: B:132:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01b5 A[Catch: all -> 0x003d, TryCatch #5 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0183, B:94:0x0189, B:101:0x01ae, B:97:0x0195, B:100:0x01a8, B:102:0x01b5, B:104:0x01b9, B:107:0x01c5, B:108:0x01ca), top: B:132:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01b9 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #5 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0183, B:94:0x0189, B:101:0x01ae, B:97:0x0195, B:100:0x01a8, B:102:0x01b5, B:104:0x01b9, B:107:0x01c5, B:108:0x01ca), top: B:132:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c5 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #5 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0183, B:94:0x0189, B:101:0x01ae, B:97:0x0195, B:100:0x01a8, B:102:0x01b5, B:104:0x01b9, B:107:0x01c5, B:108:0x01ca), top: B:132:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01dd A[Catch: all -> 0x01ea, TRY_LEAVE, TryCatch #2 {all -> 0x01ea, blocks: (B:113:0x01d9, B:115:0x01dd, B:120:0x01ec, B:121:0x01f2), top: B:127:0x01d9 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01ec A[Catch: all -> 0x01ea, TRY_ENTER, TryCatch #2 {all -> 0x01ea, blocks: (B:113:0x01d9, B:115:0x01dd, B:120:0x01ec, B:121:0x01f2), top: B:127:0x01d9 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0129 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:29:0x0068, B:78:0x0122, B:80:0x0129, B:82:0x0133, B:83:0x013d, B:84:0x0140), top: B:130:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0133 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:29:0x0068, B:78:0x0122, B:80:0x0129, B:82:0x0133, B:83:0x013d, B:84:0x0140), top: B:130:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0158  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0189 A[Catch: all -> 0x003d, TryCatch #5 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0183, B:94:0x0189, B:101:0x01ae, B:97:0x0195, B:100:0x01a8, B:102:0x01b5, B:104:0x01b9, B:107:0x01c5, B:108:0x01ca), top: B:132:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0194  */
    /* JADX WARN: Code duplicated, block: B:97:0x0195 A[Catch: all -> 0x003d, TryCatch #5 {all -> 0x003d, blocks: (B:15:0x0038, B:92:0x0183, B:94:0x0189, B:101:0x01ae, B:97:0x0195, B:100:0x01a8, B:102:0x01b5, B:104:0x01b9, B:107:0x01c5, B:108:0x01ca), top: B:132:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01a7  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0114, code lost:
    
        if (r4.b(r7) == r8) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(coil3.request.f fVar, int i2, ContinuationImpl continuationImpl) {
        RealImageLoader$execute$3 realImageLoader$execute$3;
        coil3.size.g gVar;
        coil3.request.m mVar;
        f fVar2;
        coil3.request.f fVar3;
        int i3;
        coil3.request.m mVar2;
        coil3.target.a aVar;
        f fVar4;
        coil3.request.f fVar5;
        j jVar;
        j jVar2;
        coil3.request.m mVar3;
        coil3.request.i iVar;
        coil3.request.n nVar;
        coil3.target.a aVar2;
        coil3.request.f fVar6;
        coil3.transition.f fVarA;
        if (continuationImpl instanceof RealImageLoader$execute$3) {
            realImageLoader$execute$3 = (RealImageLoader$execute$3) continuationImpl;
            int i4 = realImageLoader$execute$3.f13445h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                realImageLoader$execute$3.f13445h = i4 - Integer.MIN_VALUE;
            } else {
                realImageLoader$execute$3 = new RealImageLoader$execute$3(this, continuationImpl);
            }
        } else {
            realImageLoader$execute$3 = new RealImageLoader$execute$3(this, continuationImpl);
        }
        RealImageLoader$execute$3 realImageLoader$execute$4 = realImageLoader$execute$3;
        Object objA = realImageLoader$execute$4.f13443f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = realImageLoader$execute$4.f13445h;
        if (i5 == 0) {
            kotlin.l.b(objA);
            g1 g1VarR = kotlinx.coroutines.n.r(realImageLoader$execute$4.getContext());
            boolean z = i2 == 0;
            in.swiggy.android.mndutils.m mVar4 = this.b;
            mVar4.getClass();
            coil3.target.a aVar3 = fVar.f13808c;
            Lifecycle lifecycle = (Lifecycle) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.h.f13825e);
            if (lifecycle == null) {
                if (!z) {
                    lifecycle = null;
                    break;
                }
                Object baseContext = fVar.f13807a;
                while (true) {
                    if (baseContext instanceof LifecycleOwner) {
                        lifecycle = ((LifecycleOwner) baseContext).getLifecycle();
                        break;
                    }
                    if (!(baseContext instanceof ContextWrapper)) {
                        lifecycle = null;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
            }
            coil3.request.m jVar3 = lifecycle != null ? new coil3.request.j(lifecycle, g1VarR) : new coil3.request.a(g1VarR);
            coil3.request.c cVarA = coil3.request.f.a(fVar);
            cVarA.b = ((o) mVar4.b).f13767a.b;
            coil3.request.e eVar = fVar.t;
            coil3.size.g gVar2 = eVar.f13804g;
            if (gVar2 == null) {
                gVar = coil3.size.g.f13850a;
                cVarA.f13786m = gVar;
            } else {
                gVar = gVar2;
            }
            if (eVar.f13805h == null) {
                cVarA.n = fVar.q;
            }
            if (eVar.f13806i == null) {
                cVarA.o = (gVar2 == null && Intrinsics.e(gVar, coil3.size.g.f13850a)) ? Precision.INEXACT : Precision.EXACT;
            }
            coil3.request.f fVarA2 = cVarA.a();
            f fVar7 = f.f13593a;
            try {
                if (fVarA2.b.equals(coil3.request.k.f13829a)) {
                    throw new NullRequestDataException("The request's data is null.");
                }
                jVar3.start();
                if (i2 == 0) {
                    realImageLoader$execute$4.f13439a = jVar3;
                    realImageLoader$execute$4.b = fVarA2;
                    realImageLoader$execute$4.f13440c = fVar7;
                    realImageLoader$execute$4.f13442e = i2;
                    realImageLoader$execute$4.f13445h = 1;
                }
                i3 = i2;
                mVar2 = jVar3;
                fVar2 = fVar7;
                fVar3 = fVarA2;
                fVar3.getClass();
                aVar = fVar3.f13808c;
                if (aVar != null) {
                    jVar2 = (j) fVar3.f13818m.invoke(fVar3);
                    if (jVar2 == null) {
                        jVar2 = (j) fVar3.u.f13793h.invoke(fVar3);
                    }
                    aVar.f(jVar2);
                }
                fVar2.getClass();
                coil3.size.g gVar3 = fVar3.p;
                realImageLoader$execute$4.f13439a = mVar2;
                realImageLoader$execute$4.b = fVar3;
                realImageLoader$execute$4.f13440c = fVar2;
                realImageLoader$execute$4.f13441d = null;
                realImageLoader$execute$4.f13442e = i3;
                realImageLoader$execute$4.f13445h = 2;
                objA = gVar3.a(realImageLoader$execute$4);
                if (objA != coroutineSingletons) {
                    coil3.request.f fVar8 = fVar3;
                    fVar4 = fVar2;
                    fVar5 = fVar8;
                    jVar = null;
                    int i6 = i3;
                    mVar3 = mVar2;
                    fVar4.getClass();
                    CoroutineContext coroutineContext = fVar5.f13812g;
                    RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1(fVar5, this, (coil3.size.f) objA, fVar4, jVar, null);
                    realImageLoader$execute$4.f13439a = mVar3;
                    realImageLoader$execute$4.b = fVar5;
                    realImageLoader$execute$4.f13440c = fVar4;
                    realImageLoader$execute$4.f13441d = null;
                    realImageLoader$execute$4.f13442e = i6;
                    realImageLoader$execute$4.f13445h = 3;
                    objA = kotlinx.coroutines.n.D(coroutineContext, realImageLoader$execute$result$1, realImageLoader$execute$4);
                    if (objA != coroutineSingletons) {
                        f fVar9 = fVar4;
                        fVar3 = fVar5;
                        fVar2 = fVar9;
                        mVar = mVar3;
                        iVar = (coil3.request.i) objA;
                        if (iVar instanceof coil3.request.n) {
                            nVar = (coil3.request.n) iVar;
                            aVar2 = fVar3.f13808c;
                            fVar6 = nVar.b;
                            if (!(aVar2 instanceof coil3.compose.j)) {
                                fVarA = ((coil3.transition.e) in.swiggy.android.feature.home.bookinghud.f.u(fVar6, coil3.request.h.f13822a)).a((coil3.compose.j) aVar2, nVar);
                                if (fVarA instanceof coil3.transition.d) {
                                    fVar2.getClass();
                                    fVarA.a();
                                }
                            }
                            fVar2.getClass();
                            fVar6.getClass();
                        } else {
                            if (iVar instanceof coil3.request.b) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d((coil3.request.b) iVar, fVar3.f13808c, fVar2);
                        }
                        mVar.a();
                        return iVar;
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                th = th;
                mVar = jVar3;
                fVar2 = fVar7;
                fVar3 = fVarA2;
                if (th instanceof CancellationException) {
                    fVar2.getClass();
                    fVar3.getClass();
                    throw th;
                }
                coil3.request.b bVarC = in.swiggy.android.restaurantlistingpage.repeatitems.e.c(fVar3, th);
                d(bVarC, fVar3.f13808c, fVar2);
                mVar.a();
                return bVarC;
            }
        }
        if (i5 == 1) {
            i3 = realImageLoader$execute$4.f13442e;
            fVar2 = realImageLoader$execute$4.f13440c;
            fVar3 = realImageLoader$execute$4.b;
            mVar2 = realImageLoader$execute$4.f13439a;
            try {
                kotlin.l.b(objA);
                fVar3.getClass();
                aVar = fVar3.f13808c;
                if (aVar != null) {
                    jVar2 = (j) fVar3.f13818m.invoke(fVar3);
                    if (jVar2 == null) {
                        jVar2 = (j) fVar3.u.f13793h.invoke(fVar3);
                    }
                    aVar.f(jVar2);
                }
                fVar2.getClass();
                coil3.size.g gVar4 = fVar3.p;
                realImageLoader$execute$4.f13439a = mVar2;
                realImageLoader$execute$4.b = fVar3;
                realImageLoader$execute$4.f13440c = fVar2;
                realImageLoader$execute$4.f13441d = null;
                realImageLoader$execute$4.f13442e = i3;
                realImageLoader$execute$4.f13445h = 2;
                objA = gVar4.a(realImageLoader$execute$4);
                if (objA != coroutineSingletons) {
                    coil3.request.f fVar10 = fVar3;
                    fVar4 = fVar2;
                    fVar5 = fVar10;
                    jVar = null;
                    int i7 = i3;
                    mVar3 = mVar2;
                    fVar4.getClass();
                    CoroutineContext coroutineContext2 = fVar5.f13812g;
                    RealImageLoader$execute$result$1 realImageLoader$execute$result$2 = new RealImageLoader$execute$result$1(fVar5, this, (coil3.size.f) objA, fVar4, jVar, null);
                    realImageLoader$execute$4.f13439a = mVar3;
                    realImageLoader$execute$4.b = fVar5;
                    realImageLoader$execute$4.f13440c = fVar4;
                    realImageLoader$execute$4.f13441d = null;
                    realImageLoader$execute$4.f13442e = i7;
                    realImageLoader$execute$4.f13445h = 3;
                    objA = kotlinx.coroutines.n.D(coroutineContext2, realImageLoader$execute$result$2, realImageLoader$execute$4);
                    if (objA != coroutineSingletons) {
                        f fVar11 = fVar4;
                        fVar3 = fVar5;
                        fVar2 = fVar11;
                        mVar = mVar3;
                        iVar = (coil3.request.i) objA;
                        if (iVar instanceof coil3.request.n) {
                            nVar = (coil3.request.n) iVar;
                            aVar2 = fVar3.f13808c;
                            fVar6 = nVar.b;
                            if (!(aVar2 instanceof coil3.compose.j)) {
                                fVarA = ((coil3.transition.e) in.swiggy.android.feature.home.bookinghud.f.u(fVar6, coil3.request.h.f13822a)).a((coil3.compose.j) aVar2, nVar);
                                if (fVarA instanceof coil3.transition.d) {
                                    fVar2.getClass();
                                    fVarA.a();
                                }
                            }
                            fVar2.getClass();
                            fVar6.getClass();
                        } else {
                            if (iVar instanceof coil3.request.b) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d((coil3.request.b) iVar, fVar3.f13808c, fVar2);
                        }
                        mVar.a();
                        return iVar;
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
                mVar = mVar2;
                if (th instanceof CancellationException) {
                    fVar2.getClass();
                    fVar3.getClass();
                    throw th;
                }
                coil3.request.b bVarC2 = in.swiggy.android.restaurantlistingpage.repeatitems.e.c(fVar3, th);
                d(bVarC2, fVar3.f13808c, fVar2);
                mVar.a();
                return bVarC2;
            }
        }
        if (i5 != 2) {
            if (i5 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar2 = realImageLoader$execute$4.f13440c;
            fVar3 = realImageLoader$execute$4.b;
            mVar = realImageLoader$execute$4.f13439a;
            try {
                kotlin.l.b(objA);
                iVar = (coil3.request.i) objA;
                if (iVar instanceof coil3.request.n) {
                    nVar = (coil3.request.n) iVar;
                    aVar2 = fVar3.f13808c;
                    fVar6 = nVar.b;
                    if (!(aVar2 instanceof coil3.compose.j)) {
                        fVarA = ((coil3.transition.e) in.swiggy.android.feature.home.bookinghud.f.u(fVar6, coil3.request.h.f13822a)).a((coil3.compose.j) aVar2, nVar);
                        if (fVarA instanceof coil3.transition.d) {
                            fVar2.getClass();
                            fVarA.a();
                        }
                    }
                    fVar2.getClass();
                    fVar6.getClass();
                } else {
                    if (iVar instanceof coil3.request.b) {
                        throw new NoWhenBranchMatchedException();
                    }
                    d((coil3.request.b) iVar, fVar3.f13808c, fVar2);
                }
                mVar.a();
                return iVar;
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (th instanceof CancellationException) {
                        fVar2.getClass();
                        fVar3.getClass();
                        throw th;
                    }
                    coil3.request.b bVarC3 = in.swiggy.android.restaurantlistingpage.repeatitems.e.c(fVar3, th);
                    d(bVarC3, fVar3.f13808c, fVar2);
                    mVar.a();
                    return bVarC3;
                } catch (Throwable th4) {
                    mVar.a();
                    throw th4;
                }
            }
        }
        i3 = realImageLoader$execute$4.f13442e;
        j jVar4 = realImageLoader$execute$4.f13441d;
        fVar4 = realImageLoader$execute$4.f13440c;
        coil3.request.f fVar12 = realImageLoader$execute$4.b;
        mVar2 = realImageLoader$execute$4.f13439a;
        try {
            kotlin.l.b(objA);
            jVar = jVar4;
            fVar5 = fVar12;
            int i8 = i3;
            mVar3 = mVar2;
            try {
                fVar4.getClass();
                CoroutineContext coroutineContext3 = fVar5.f13812g;
                RealImageLoader$execute$result$1 realImageLoader$execute$result$3 = new RealImageLoader$execute$result$1(fVar5, this, (coil3.size.f) objA, fVar4, jVar, null);
                realImageLoader$execute$4.f13439a = mVar3;
                realImageLoader$execute$4.b = fVar5;
                realImageLoader$execute$4.f13440c = fVar4;
                realImageLoader$execute$4.f13441d = null;
                realImageLoader$execute$4.f13442e = i8;
                realImageLoader$execute$4.f13445h = 3;
                objA = kotlinx.coroutines.n.D(coroutineContext3, realImageLoader$execute$result$3, realImageLoader$execute$4);
                if (objA != coroutineSingletons) {
                    f fVar13 = fVar4;
                    fVar3 = fVar5;
                    fVar2 = fVar13;
                    mVar = mVar3;
                    iVar = (coil3.request.i) objA;
                    if (iVar instanceof coil3.request.n) {
                        nVar = (coil3.request.n) iVar;
                        aVar2 = fVar3.f13808c;
                        fVar6 = nVar.b;
                        if (!(aVar2 instanceof coil3.compose.j)) {
                            fVarA = ((coil3.transition.e) in.swiggy.android.feature.home.bookinghud.f.u(fVar6, coil3.request.h.f13822a)).a((coil3.compose.j) aVar2, nVar);
                            if (fVarA instanceof coil3.transition.d) {
                                fVar2.getClass();
                                fVarA.a();
                            }
                        }
                        fVar2.getClass();
                        fVar6.getClass();
                    } else {
                        if (iVar instanceof coil3.request.b) {
                            throw new NoWhenBranchMatchedException();
                        }
                        d((coil3.request.b) iVar, fVar3.f13808c, fVar2);
                    }
                    mVar.a();
                    return iVar;
                }
                return coroutineSingletons;
            } catch (Throwable th5) {
                th = th5;
                f fVar14 = fVar4;
                fVar3 = fVar5;
                fVar2 = fVar14;
                mVar = mVar3;
                if (th instanceof CancellationException) {
                    fVar2.getClass();
                    fVar3.getClass();
                    throw th;
                }
                coil3.request.b bVarC4 = in.swiggy.android.restaurantlistingpage.repeatitems.e.c(fVar3, th);
                d(bVarC4, fVar3.f13808c, fVar2);
                mVar.a();
                return bVarC4;
            }
        } catch (Throwable th6) {
            th = th6;
            fVar2 = fVar4;
            fVar3 = fVar12;
            mVar = mVar2;
            if (th instanceof CancellationException) {
                fVar2.getClass();
                fVar3.getClass();
                throw th;
            }
            coil3.request.b bVarC5 = in.swiggy.android.restaurantlistingpage.repeatitems.e.c(fVar3, th);
            d(bVarC5, fVar3.f13808c, fVar2);
            mVar.a();
            return bVarC5;
        }
    }

    public final Object b(coil3.request.f fVar, ContinuationImpl continuationImpl) {
        coil3.target.a aVar = fVar.f13808c;
        return ((fVar.p instanceof coil3.size.e) || ((Lifecycle) in.swiggy.android.feature.home.bookinghud.f.u(fVar, coil3.request.h.f13825e)) != null) ? kotlinx.coroutines.n.k(new RealImageLoader$execute$2(this, fVar, null), continuationImpl) : a(fVar, 1, continuationImpl);
    }

    public final coil3.memory.d c() {
        return (coil3.memory.d) this.f13767a.f13693d.getF87262a();
    }

    public final void d(coil3.request.b bVar, coil3.target.a aVar, f fVar) {
        coil3.request.f fVar2 = bVar.b;
        if (aVar instanceof coil3.compose.j) {
            coil3.transition.f fVarA = ((coil3.transition.e) in.swiggy.android.feature.home.bookinghud.f.u(fVar2, coil3.request.h.f13822a)).a((coil3.compose.j) aVar, bVar);
            if (!(fVarA instanceof coil3.transition.d)) {
                fVar.getClass();
                fVarA.a();
            }
        }
        fVar.getClass();
        fVar2.getClass();
    }
}
