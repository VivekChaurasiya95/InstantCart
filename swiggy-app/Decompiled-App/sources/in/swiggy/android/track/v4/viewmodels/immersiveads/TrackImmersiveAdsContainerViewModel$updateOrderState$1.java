package in.swiggy.android.track.v4.viewmodels.immersiveads;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.q1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$updateOrderState$1", f = "TrackImmersiveAdsContainerViewModel.kt", l = {689, 689, 689}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class TrackImmersiveAdsContainerViewModel$updateOrderState$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f67522a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f67523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f67524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.repository.f f67525e;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$updateOrderState$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.viewmodels.immersiveads.TrackImmersiveAdsContainerViewModel$updateOrderState$1$1", f = "TrackImmersiveAdsContainerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f67526a;
        public final /* synthetic */ h b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, h hVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f67526a = ref$ObjectRef;
            this.b = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f67526a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            String str = (String) this.f67526a.f87429a;
            if (str == null) {
                return null;
            }
            SharedPreferences sharedPreferences = this.b.n;
            if (sharedPreferences != null) {
                com.facebook.appevents.internal.e.P(sharedPreferences, "trackOrderState", str);
                return Unit.f87273a;
            }
            Intrinsics.l("sharedPreferences");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsContainerViewModel$updateOrderState$1(h hVar, String str, in.swiggy.android.track.v4.repository.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67523c = hVar;
        this.f67524d = str;
        this.f67525e = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TrackImmersiveAdsContainerViewModel$updateOrderState$1(this.f67523c, this.f67524d, this.f67525e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TrackImmersiveAdsContainerViewModel$updateOrderState$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r1, r14) == r5) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r1, r14) == r5) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d8, code lost:
    
        return r5;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str = this.f67524d;
        in.swiggy.android.track.v4.repository.f fVar = this.f67525e;
        String str2 = "";
        h hVar = this.f67523c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            try {
                try {
                    SharedPreferences sharedPreferences = hVar.n;
                    if (sharedPreferences == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    String string = sharedPreferences.getString("trackOrderState", "");
                    if (string != null) {
                        str2 = string;
                    }
                    JSONObject jSONObject = str2.length() == 0 ? new JSONObject() : new JSONObject(str2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("lastSeenAdBannerId", fVar.f66967a);
                    jSONObject2.put("lastSeenAdBannerPosition", fVar.b);
                    jSONObject2.put("lastSeenView", fVar.f66968c);
                    jSONObject2.put("lastUpdateTimeStamp", fVar.f66969d);
                    jSONObject.put(str, jSONObject2);
                    ref$ObjectRefZ.f87429a = JSONObjectInstrumentation.toString(jSONObject);
                    q1 q1Var = q1.f88180a;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(ref$ObjectRefZ, hVar, null);
                    this.b = 1;
                } catch (Exception e2) {
                    HashMap map = new HashMap();
                    map.put("error", e2.toString());
                    map.put("orderId", str);
                    map.put("trackOrderState", fVar.toString());
                    hVar.f67555h.h("track_order_status_error_event", map);
                    q1 q1Var2 = q1.f88180a;
                    AnonymousClass1 anonymousClass2 = new AnonymousClass1(ref$ObjectRefZ, hVar, null);
                    this.b = 2;
                }
            } catch (Throwable th) {
                q1 q1Var3 = q1.f88180a;
                AnonymousClass1 anonymousClass3 = new AnonymousClass1(ref$ObjectRefZ, hVar, null);
                this.f67522a = th;
                this.b = 3;
                if (n.D(q1Var3, anonymousClass3, this) != coroutineSingletons) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th2 = this.f67522a;
                kotlin.l.b(obj);
                throw th2;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
