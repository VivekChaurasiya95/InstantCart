package in.swiggy.android.discovery.shimmercomms;

import android.content.SharedPreferences;
import androidx.collection.g;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.a0;
import androidx.work.e0;
import androidx.work.impl.q;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.p;
import androidx.work.y;
import androidx.work.z;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.lottieloader.k;
import in.swiggy.android.services.precache.NetworkAssetPreCacheWorker;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f42451a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f42452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f42453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f42454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f42455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f42456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f42457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f42458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f42459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f42460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f42461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f42462m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public String t;
    public final Lazy u;

    public d(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, dagger.a aVar6, dagger.a aVar7) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        this.f42451a = aVar;
        this.b = aVar2;
        this.f42452c = aVar3;
        this.f42453d = aVar4;
        this.f42454e = aVar5;
        this.f42455f = aVar6;
        this.f42456g = aVar7;
        final int i2 = 0;
        this.f42457h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i3 = 3;
        this.f42458i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        this.f42459j = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(19));
        final int i4 = 4;
        this.f42460k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        this.f42461l = new g(0);
        final int i5 = 5;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i6 = 6;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i7 = 7;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i8 = 8;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i9 = 9;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i10 = 1;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
        final int i11 = 2;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.shimmercomms.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x003c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0041  */
            /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v7 java.lang.Object, still in use, count: 2, list:
                  (r3v7 java.lang.Object) from 0x0038: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v7 java.lang.Object) binds: [B:12:0x0037, B:69:0x0038] A[DONT_GENERATE, DONT_INLINE]
                  (r3v7 java.lang.Object) from 0x0030: CHECK_CAST (in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity) (r3v7 java.lang.Object)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                */
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instruction units count: 448
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.shimmercomms.a.invoke():java.lang.Object");
            }
        });
    }

    public static in.swiggy.android.mvvm.base.a a(d dVar, ScreenName screenName, List list) {
        return k.d((k) dVar.f42457h.getF87262a(), screenName, list, new in.swiggy.android.discovery.fragment.c(18), null);
    }

    public final void b() {
        if (((Boolean) this.u.getF87262a()).booleanValue()) {
            dagger.a aVar = this.f42455f;
            String string = ((SharedPreferences) aVar.get()).getString("NETWORK_ASSET_PRECACHE_WORKER_PAYLOAD_PREVIOUS", "");
            String str = string != null ? string : "";
            String string2 = this.t;
            String str2 = APIConstants.AUTHENTICATION_INFO_VALUE;
            if (string2 == null && (string2 = ((SharedPreferences) aVar.get()).getString("NETWORK_ASSET_PRECACHE_WORKER_PAYLOAD_V2", APIConstants.AUTHENTICATION_INFO_VALUE)) == null) {
                string2 = APIConstants.AUTHENTICATION_INFO_VALUE;
            }
            if (!string2.equals(str)) {
                Object obj = aVar.get();
                obj.getClass();
                e.P((SharedPreferences) obj, "NETWORK_ASSET_PRECACHE_WORKER_PAYLOAD_PREVIOUS", string2);
            }
            if (string2.equals(str)) {
                this.f42462m = true;
                return;
            }
            Lazy lazy = this.s;
            Object f87262a = lazy.getF87262a();
            f87262a.getClass();
            w.e("AssetPreCacheWorker", "Work Stopped - NetworkAssetPreCacheWorker");
            String str3 = "NetworkAssetPreCacheWorker";
            if (f87262a instanceof p) {
                ((p) f87262a).a("NetworkAssetPreCacheWorker");
            } else if (f87262a instanceof e0) {
                androidx.work.impl.utils.d.d((q) ((e0) f87262a), "NetworkAssetPreCacheWorker");
            }
            Object f87262a2 = lazy.getF87262a();
            String string3 = this.t;
            if (string3 != null || (string3 = ((SharedPreferences) aVar.get()).getString("NETWORK_ASSET_PRECACHE_WORKER_PAYLOAD_V2", APIConstants.AUTHENTICATION_INFO_VALUE)) != null) {
                str2 = string3;
            }
            long jU = j.U(Long.parseLong("20"), ((SharedPreferences) aVar.get()).getString("asset_precache_worker_start_delay_seconds", "20"));
            long jU2 = j.U(Long.parseLong("86400"), ((SharedPreferences) aVar.get()).getString("asset_precache_worker_interval_seconds", "86400"));
            f87262a2.getClass();
            w.e("AssetPreCacheWorker", "Work Requested - " + str2 + " - NetworkAssetPreCacheWorker");
            NetworkType networkType = NetworkType.NOT_REQUIRED;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NetworkType networkType2 = NetworkType.CONNECTED;
            androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
            TimeUnit timeUnit = TimeUnit.SECONDS;
            z zVar = new z(NetworkAssetPreCacheWorker.class, jU2, timeUnit);
            Pair[] pairArr = {new Pair("JOB", str2)};
            y yVar = new y();
            Pair pair = pairArr[0];
            yVar.b((String) pair.f87263a, pair.b);
            zVar.f12388c.f12657e = yVar.a();
            zVar.f12388c.f12662j = eVar;
            a0 a0Var = (a0) ((z) zVar.f(jU, timeUnit)).b();
            ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
            existingPeriodicWorkPolicy.getClass();
            if (!(f87262a2 instanceof p)) {
                if (f87262a2 instanceof e0) {
                    ((e0) f87262a2).b("NetworkAssetPreCacheWorker", existingPeriodicWorkPolicy, a0Var);
                }
            } else {
                RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) ((p) f87262a2);
                if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE) {
                    androidx.work.multiprocess.k.a(remoteWorkManagerClient.f(new androidx.camera.camera2.interop.d(12, a0Var, str3)), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient.f12853d);
                } else {
                    remoteWorkManagerClient.e(remoteWorkManagerClient.f12852c.d("NetworkAssetPreCacheWorker", existingPeriodicWorkPolicy, a0Var));
                }
            }
        }
    }

    public final void c() {
        if (((List) this.r.getF87262a()).isEmpty()) {
            return;
        }
        n.w((d0) this.f42459j.getF87262a(), null, null, new ShimmerCommsUseCase$updatePreCacheAssetMap$1(this, null), 3);
    }
}
