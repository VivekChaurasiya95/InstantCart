package in.swiggy.android.overlays.trackCrouton.store.impl;

import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.overlays.trackCrouton.store.impl.TrackCroutonStoreV4Impl$getTrackCrouton$1", f = "TrackCroutonStoreV4Impl.kt", l = {51, 52, 56, 57, 58, JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "", "Lin/swiggy/android/overlays/trackCrouton/dataSource/a;", "Lin/swiggy/android/overlays/network/h;", "overlayResponse", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Lin/swiggy/android/overlays/network/h;)V"}, k = 3, mv = {2, 2, 0})
final class TrackCroutonStoreV4Impl$getTrackCrouton$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f61523a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ h f61524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ in.swiggy.android.overlays.network.h f61525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f61526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackCroutonStoreV4Impl$getTrackCrouton$1(b bVar, d dVar) {
        super(3, dVar);
        this.f61526e = bVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TrackCroutonStoreV4Impl$getTrackCrouton$1 trackCroutonStoreV4Impl$getTrackCrouton$1 = new TrackCroutonStoreV4Impl$getTrackCrouton$1(this.f61526e, (d) obj3);
        trackCroutonStoreV4Impl$getTrackCrouton$1.f61524c = (h) obj;
        trackCroutonStoreV4Impl$getTrackCrouton$1.f61525d = (in.swiggy.android.overlays.network.h) obj2;
        return trackCroutonStoreV4Impl$getTrackCrouton$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f A[PHI: r7
  0x005f: PHI (r7v5 java.lang.Object) = (r7v4 java.lang.Object), (r7v0 java.lang.Object) binds: [B:18:0x005c, B:10:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d A[PHI: r0
  0x008d: PHI (r0v6 java.util.List) = (r0v3 java.util.List), (r0v8 java.util.List) binds: [B:25:0x008a, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009d, code lost:
    
        if (r7 == r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (((java.lang.Boolean) r7).booleanValue() != false) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        List list2;
        h hVar = this.f61524c;
        in.swiggy.android.overlays.network.h hVar2 = this.f61525d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        b bVar = this.f61526e;
        switch (i2) {
            case 0:
                l.b(obj);
                if (hVar2 != null) {
                    this.f61524c = hVar;
                    this.f61525d = hVar2;
                    this.b = 1;
                    if (b.d(bVar, hVar2, this) != coroutineSingletons) {
                        this.f61524c = hVar;
                        this.f61525d = hVar2;
                        this.b = 2;
                        obj = in.swiggy.android.overlays.utils.a.c(hVar2, this);
                        if (obj != coroutineSingletons) {
                            list = (List) obj;
                            bVar.f61547c.k(list);
                            this.f61524c = null;
                            this.f61525d = hVar2;
                            this.f61523a = list;
                            this.b = 3;
                            if (hVar.emit(list, this) != coroutineSingletons) {
                                list2 = list;
                                this.f61524c = null;
                                this.f61525d = hVar2;
                                this.f61523a = list2;
                                this.b = 4;
                                if (b.e(bVar, hVar2, this) != coroutineSingletons) {
                                    this.f61524c = null;
                                    this.f61525d = null;
                                    this.f61523a = list2;
                                    this.b = 5;
                                    obj = b.g(bVar, hVar2, this);
                                }
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            case 1:
                l.b(obj);
                this.f61524c = hVar;
                this.f61525d = hVar2;
                this.b = 2;
                obj = in.swiggy.android.overlays.utils.a.c(hVar2, this);
                if (obj != coroutineSingletons) {
                    list = (List) obj;
                    bVar.f61547c.k(list);
                    this.f61524c = null;
                    this.f61525d = hVar2;
                    this.f61523a = list;
                    this.b = 3;
                    if (hVar.emit(list, this) != coroutineSingletons) {
                        list2 = list;
                        this.f61524c = null;
                        this.f61525d = hVar2;
                        this.f61523a = list2;
                        this.b = 4;
                        if (b.e(bVar, hVar2, this) != coroutineSingletons) {
                            this.f61524c = null;
                            this.f61525d = null;
                            this.f61523a = list2;
                            this.b = 5;
                            obj = b.g(bVar, hVar2, this);
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 2:
                l.b(obj);
                list = (List) obj;
                bVar.f61547c.k(list);
                this.f61524c = null;
                this.f61525d = hVar2;
                this.f61523a = list;
                this.b = 3;
                if (hVar.emit(list, this) != coroutineSingletons) {
                    list2 = list;
                    this.f61524c = null;
                    this.f61525d = hVar2;
                    this.f61523a = list2;
                    this.b = 4;
                    if (b.e(bVar, hVar2, this) != coroutineSingletons) {
                        this.f61524c = null;
                        this.f61525d = null;
                        this.f61523a = list2;
                        this.b = 5;
                        obj = b.g(bVar, hVar2, this);
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                list2 = this.f61523a;
                l.b(obj);
                this.f61524c = null;
                this.f61525d = hVar2;
                this.f61523a = list2;
                this.b = 4;
                if (b.e(bVar, hVar2, this) != coroutineSingletons) {
                    this.f61524c = null;
                    this.f61525d = null;
                    this.f61523a = list2;
                    this.b = 5;
                    obj = b.g(bVar, hVar2, this);
                    break;
                }
                return coroutineSingletons;
            case 4:
                list2 = this.f61523a;
                l.b(obj);
                this.f61524c = null;
                this.f61525d = null;
                this.f61523a = list2;
                this.b = 5;
                obj = b.g(bVar, hVar2, this);
                break;
            case 5:
                list2 = this.f61523a;
                l.b(obj);
                break;
            case 6:
                list2 = this.f61523a;
                l.b(obj);
                do {
                    this.f61524c = null;
                    this.f61525d = null;
                    this.f61523a = list2;
                    this.b = 6;
                } while (b.f(bVar, list2, this) != coroutineSingletons);
                return coroutineSingletons;
            default:
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
