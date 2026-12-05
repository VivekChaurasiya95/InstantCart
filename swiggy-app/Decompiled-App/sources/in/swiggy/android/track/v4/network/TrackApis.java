package in.swiggy.android.track.v4.network;

import android.content.SharedPreferences;
import defpackage.e;
import in.swiggy.android.commons.utils.a;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.api.c;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import in.swiggy.android.track.v4.api.b;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.repository.f;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 92\u00020\u0001:\u00019Bå\u0001\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\b\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\b\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\b\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0014\b\u0001\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u000e\b\u0001\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\u0014\b\u0001\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\u001b\u0010\u001cJ:\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b%\u0010&J.\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b'\u0010(JH\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001d0)2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001d2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001dH\u0086@¢\u0006\u0004\b-\u0010.J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\n0$2\u0006\u00100\u001a\u00020/H\u0086@¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00107R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00106R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00106R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00108R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00106R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00107R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00106¨\u0006:"}, d2 = {"Lin/swiggy/android/track/v4/network/TrackApis;", "", "Lin/swiggy/android/track/v4/api/b;", "trackV4ProtoApi", "Lin/swiggy/android/track/v4/api/c;", "trackV4JsonApi", "Lin/swiggy/android/commons/utils/a;", "appBuildDetails", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Response;", "Lin/swiggy/android/tejas/feature/listing/l;", "listingResponseTransformer", "Lin/swiggy/android/tejas/commons/error/s;", "errorTransformer", "Lin/swiggy/android/tejas/api/c;", "errorChecker", "", "exceptionTransformer", "Lcom/swiggy/sf/foundation/gateway/v1/GetWidgetsByIDResponse;", "getWidgetsByIDErrorChecker", "getWidgetsByIDResponseTransformer", "getWidgetsByIDErrorTransformer", "Landroid/content/SharedPreferences;", "sharedPreferences", "pollingV2ResponseTransformer", "pollingWidgetV2ErrorChecker", "pollingWidgetV2ErrorTransformer", "<init>", "(Lin/swiggy/android/track/v4/api/b;Lin/swiggy/android/track/v4/api/c;Lin/swiggy/android/commons/utils/a;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/api/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/api/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Landroid/content/SharedPreferences;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/api/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "", "orderId", "Lin/swiggy/android/track/v4/repository/TrackOrderType;", "orderType", "Lin/swiggy/android/track/v4/repository/f;", "orderState", "returnId", "Lin/swiggy/android/tejas/f;", "getTrackOrderData", "(Ljava/lang/String;Lin/swiggy/android/track/v4/repository/TrackOrderType;Lin/swiggy/android/track/v4/repository/f;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getTrackActionsData", "(Ljava/lang/String;Lin/swiggy/android/track/v4/repository/TrackOrderType;Lin/swiggy/android/track/v4/repository/f;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "widgetIds", "previousDisplayState", "previousTrackPageState", "getTrackWidgetData", "(Ljava/lang/String;Ljava/util/List;Lin/swiggy/android/track/v4/repository/TrackOrderType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;", "request", "getTrackPollingWidgetV2", "(Lin/swiggy/android/track/v4/network/TrackWidgetPollingRequestV2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lin/swiggy/android/track/v4/api/b;", "Lin/swiggy/android/track/v4/api/c;", "Lin/swiggy/android/commons/utils/a;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/api/c;", "Landroid/content/SharedPreferences;", "Companion", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackApis {

    @NotNull
    private static final String PAGE_TYPE_FOOD_ORDER_INFO = "FOOD_ORDER_INFO";

    @NotNull
    private static final String TAG = "TrackNetworkManager";

    @NotNull
    private final a appBuildDetails;

    @NotNull
    private final c errorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c exceptionTransformer;

    @NotNull
    private final c getWidgetsByIDErrorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c getWidgetsByIDErrorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c getWidgetsByIDResponseTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c listingResponseTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pollingV2ResponseTransformer;

    @NotNull
    private final c pollingWidgetV2ErrorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pollingWidgetV2ErrorTransformer;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final in.swiggy.android.track.v4.api.c trackV4JsonApi;

    @NotNull
    private final b trackV4ProtoApi;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.network.TrackApis$getTrackActionsData$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.network.TrackApis", f = "TrackApis.kt", l = {120, 127}, m = "getTrackActionsData", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackApis.this.getTrackActionsData(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.network.TrackApis$getTrackOrderData$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.network.TrackApis", f = "TrackApis.kt", l = {74, 81}, m = "getTrackOrderData", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class C02361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C02361(d<? super C02361> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackApis.this.getTrackOrderData(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.network.TrackApis$getTrackPollingWidgetV2$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.network.TrackApis", f = "TrackApis.kt", l = {200, 209}, m = "getTrackPollingWidgetV2", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class C02371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02371(d<? super C02371> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackApis.this.getTrackPollingWidgetV2(null, this);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.track.v4.network.TrackApis$getTrackWidgetData$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.network.TrackApis", f = "TrackApis.kt", l = {156, 169}, m = "getTrackWidgetData", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class C02381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C02381(d<? super C02381> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TrackApis.this.getTrackWidgetData(null, null, null, null, null, this);
        }
    }

    public TrackApis(@NotNull b bVar, @NotNull in.swiggy.android.track.v4.api.c cVar, @NotNull a aVar, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar2, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar3, @NotNull c cVar4, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar5, @NotNull c cVar6, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar7, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar8, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar9, @NotNull c cVar10, @NotNull in.swiggy.android.tejas.commons.transformers.c cVar11) {
        bVar.getClass();
        cVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        cVar6.getClass();
        cVar7.getClass();
        cVar8.getClass();
        sharedPreferences.getClass();
        cVar9.getClass();
        cVar10.getClass();
        cVar11.getClass();
        this.trackV4ProtoApi = bVar;
        this.trackV4JsonApi = cVar;
        this.appBuildDetails = aVar;
        this.listingResponseTransformer = cVar2;
        this.errorTransformer = cVar3;
        this.errorChecker = cVar4;
        this.exceptionTransformer = cVar5;
        this.getWidgetsByIDErrorChecker = cVar6;
        this.getWidgetsByIDResponseTransformer = cVar7;
        this.getWidgetsByIDErrorTransformer = cVar8;
        this.sharedPreferences = sharedPreferences;
        this.pollingV2ResponseTransformer = cVar9;
        this.pollingWidgetV2ErrorChecker = cVar10;
        this.pollingWidgetV2ErrorTransformer = cVar11;
    }

    public static /* synthetic */ Object getTrackOrderData$default(TrackApis trackApis, String str, TrackOrderType trackOrderType, f fVar, String str2, d dVar, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        return trackApis.getTrackOrderData(str, trackOrderType, fVar, str2, dVar);
    }

    public static /* synthetic */ Object getTrackWidgetData$default(TrackApis trackApis, String str, List list, TrackOrderType trackOrderType, String str2, String str3, d dVar, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        return trackApis.getTrackWidgetData(str, list, trackOrderType, str2, str3, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00cd, code lost:
    
        if (r2 == r4) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTrackActionsData(@NotNull String str, @NotNull TrackOrderType trackOrderType, @NotNull f fVar, @NotNull d<? super in.swiggy.android.tejas.f> dVar) {
        AnonymousClass1 anonymousClass1;
        r rVar;
        r rVar2;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object objB = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = anonymousClass1.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    rVar2 = (r) anonymousClass1.L$4;
                    l.b(objB);
                    return rVar2.b((Response) objB, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
                }
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rVar = (r) anonymousClass1.L$4;
                l.b(objB);
                return rVar.b((Response) objB, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
            }
            l.b(objB);
            PostableTrackWidgetsRequest postableTrackWidgetsRequest = new PostableTrackWidgetsRequest(str, trackOrderType.name(), false, false, new PostableTrackMetadataRequest(fVar.b, fVar.f66968c, fVar.f66967a, (String) null, 8, (DefaultConstructorMarker) null), PAGE_TYPE_FOOD_ORDER_INFO);
            if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g()) {
                rVar2 = r.INSTANCE;
                b bVar = this.trackV4ProtoApi;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = rVar2;
                anonymousClass1.label = 1;
                objB = bVar.b(postableTrackWidgetsRequest, anonymousClass1);
                if (objB == coroutineSingletons) {
                }
                return rVar2.b((Response) objB, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
            }
            rVar = r.INSTANCE;
            in.swiggy.android.track.v4.api.c cVar = this.trackV4JsonApi;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = rVar;
            anonymousClass1.label = 2;
            objB = cVar.b(postableTrackWidgetsRequest, anonymousClass1);
            return coroutineSingletons;
        } catch (Exception e2) {
            if (!(e2 instanceof CancellationException)) {
                w.l(TAG, e2);
            }
            s sVar = (s) this.exceptionTransformer.transform(e2);
            if (sVar != null) {
                return new g(sVar, null, null, 30);
            }
            String message = e2.getMessage();
            if (message == null) {
                message = in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION + e2;
            }
            return new g(new q(message, null, null, null, null, 30), null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dc, code lost:
    
        if (r2 == r4) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTrackOrderData(@NotNull String str, @NotNull TrackOrderType trackOrderType, @NotNull f fVar, String str2, @NotNull d<? super in.swiggy.android.tejas.f> dVar) {
        C02361 c02361;
        r rVar;
        r rVar2;
        if (dVar instanceof C02361) {
            c02361 = (C02361) dVar;
            int i2 = c02361.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02361.label = i2 - Integer.MIN_VALUE;
            } else {
                c02361 = new C02361(dVar);
            }
        } else {
            c02361 = new C02361(dVar);
        }
        Object objB = c02361.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c02361.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    rVar2 = (r) c02361.L$5;
                    l.b(objB);
                    return rVar2.b((Response) objB, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
                }
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rVar = (r) c02361.L$5;
                l.b(objB);
                return rVar.b((Response) objB, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
            }
            l.b(objB);
            PostableTrackWidgetsRequest postableTrackWidgetsRequest = new PostableTrackWidgetsRequest(str, trackOrderType.name(), o.B(this.sharedPreferences), true, new PostableTrackMetadataRequest(fVar.b, fVar.f66968c, fVar.f66967a, str2), (String) null, 32, (DefaultConstructorMarker) null);
            if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g()) {
                rVar2 = r.INSTANCE;
                b bVar = this.trackV4ProtoApi;
                c02361.L$0 = null;
                c02361.L$1 = null;
                c02361.L$2 = null;
                c02361.L$3 = null;
                c02361.L$4 = null;
                c02361.L$5 = rVar2;
                c02361.label = 1;
                objB = bVar.b(postableTrackWidgetsRequest, c02361);
                if (objB == coroutineSingletons) {
                }
                return rVar2.b((Response) objB, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
            }
            rVar = r.INSTANCE;
            in.swiggy.android.track.v4.api.c cVar = this.trackV4JsonApi;
            c02361.L$0 = null;
            c02361.L$1 = null;
            c02361.L$2 = null;
            c02361.L$3 = null;
            c02361.L$4 = null;
            c02361.L$5 = rVar;
            c02361.label = 2;
            objB = cVar.b(postableTrackWidgetsRequest, c02361);
            return coroutineSingletons;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l(TAG, e3);
            s sVar = (s) this.exceptionTransformer.transform(e3);
            if (sVar != null) {
                return new g(sVar, null, null, 30);
            }
            String message = e3.getMessage();
            if (message == null) {
                message = in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION + e3;
            }
            return new g(new q(message, null, null, null, null, 30), null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTrackPollingWidgetV2(@NotNull TrackWidgetPollingRequestV2 trackWidgetPollingRequestV2, @NotNull d<? super in.swiggy.android.tejas.f> dVar) {
        C02371 c02371;
        r rVar;
        r rVar2;
        if (dVar instanceof C02371) {
            c02371 = (C02371) dVar;
            int i2 = c02371.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02371.label = i2 - Integer.MIN_VALUE;
            } else {
                c02371 = new C02371(dVar);
            }
        } else {
            c02371 = new C02371(dVar);
        }
        Object obj = c02371.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c02371.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    rVar2 = (r) c02371.L$1;
                    l.b(obj);
                    return rVar2.b((Response) obj, this.pollingWidgetV2ErrorChecker, this.pollingV2ResponseTransformer, this.pollingWidgetV2ErrorTransformer);
                }
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rVar = (r) c02371.L$1;
                l.b(obj);
                return rVar.b((Response) obj, this.pollingWidgetV2ErrorChecker, this.pollingV2ResponseTransformer, this.pollingWidgetV2ErrorTransformer);
            }
            l.b(obj);
            if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g()) {
                r rVar3 = r.INSTANCE;
                b bVar = this.trackV4ProtoApi;
                c02371.L$0 = null;
                c02371.L$1 = rVar3;
                c02371.label = 1;
                Object objA = bVar.a(trackWidgetPollingRequestV2, c02371);
                if (objA != coroutineSingletons) {
                    obj = objA;
                    rVar2 = rVar3;
                    return rVar2.b((Response) obj, this.pollingWidgetV2ErrorChecker, this.pollingV2ResponseTransformer, this.pollingWidgetV2ErrorTransformer);
                }
            } else {
                r rVar4 = r.INSTANCE;
                in.swiggy.android.track.v4.api.c cVar = this.trackV4JsonApi;
                c02371.L$0 = null;
                c02371.L$1 = rVar4;
                c02371.label = 2;
                Object objA2 = cVar.a(trackWidgetPollingRequestV2, c02371);
                if (objA2 != coroutineSingletons) {
                    obj = objA2;
                    rVar = rVar4;
                    return rVar.b((Response) obj, this.pollingWidgetV2ErrorChecker, this.pollingV2ResponseTransformer, this.pollingWidgetV2ErrorTransformer);
                }
            }
            return coroutineSingletons;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l(TAG, e3);
            s sVar = (s) this.exceptionTransformer.transform(e3);
            if (sVar != null) {
                return new g(sVar, null, null, 30);
            }
            String message = e3.getMessage();
            if (message == null) {
                message = in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION + e3;
            }
            return new g(new q(message, null, null, null, null, 30), null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object getTrackWidgetData(@NotNull String str, @NotNull List<String> list, @NotNull TrackOrderType trackOrderType, @NotNull String str2, String str3, @NotNull d<? super in.swiggy.android.tejas.f> dVar) {
        C02381 c02381;
        r rVar;
        r rVar2;
        if (dVar instanceof C02381) {
            c02381 = (C02381) dVar;
            int i2 = c02381.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02381.label = i2 - Integer.MIN_VALUE;
            } else {
                c02381 = new C02381(dVar);
            }
        } else {
            c02381 = new C02381(dVar);
        }
        C02381 c02382 = c02381;
        Object obj = c02382.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c02382.label;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    rVar2 = (r) c02382.L$5;
                    l.b(obj);
                    return rVar2.b((Response) obj, this.getWidgetsByIDErrorChecker, this.getWidgetsByIDResponseTransformer, this.getWidgetsByIDErrorTransformer);
                }
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rVar = (r) c02382.L$5;
                l.b(obj);
                return rVar.b((Response) obj, this.getWidgetsByIDErrorChecker, this.getWidgetsByIDResponseTransformer, this.getWidgetsByIDErrorTransformer);
            }
            l.b(obj);
            if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g()) {
                r rVar3 = r.INSTANCE;
                b bVar = this.trackV4ProtoApi;
                String strName = trackOrderType.name();
                String strB0 = CollectionsKt.b0(list, ",", null, null, null, 62);
                c02382.L$0 = null;
                c02382.L$1 = null;
                c02382.L$2 = null;
                c02382.L$3 = null;
                c02382.L$4 = null;
                c02382.L$5 = rVar3;
                c02382.label = 1;
                Object objC = bVar.c(strName, str, strB0, str2, str3, c02382);
                if (objC != coroutineSingletons) {
                    rVar2 = rVar3;
                    obj = objC;
                    return rVar2.b((Response) obj, this.getWidgetsByIDErrorChecker, this.getWidgetsByIDResponseTransformer, this.getWidgetsByIDErrorTransformer);
                }
            } else {
                r rVar4 = r.INSTANCE;
                in.swiggy.android.track.v4.api.c cVar = this.trackV4JsonApi;
                String strName2 = trackOrderType.name();
                String strB1 = CollectionsKt.b0(list, ",", null, null, null, 62);
                c02382.L$0 = null;
                c02382.L$1 = null;
                c02382.L$2 = null;
                c02382.L$3 = null;
                c02382.L$4 = null;
                c02382.L$5 = rVar4;
                c02382.label = 2;
                Object objC2 = cVar.c(strName2, str, strB1, str2, str3, c02382);
                if (objC2 != coroutineSingletons) {
                    rVar = rVar4;
                    obj = objC2;
                    return rVar.b((Response) obj, this.getWidgetsByIDErrorChecker, this.getWidgetsByIDResponseTransformer, this.getWidgetsByIDErrorTransformer);
                }
            }
            return coroutineSingletons;
        } catch (Exception e2) {
            if (!(e2 instanceof CancellationException)) {
                w.l(TAG, e2);
            }
            s sVar = (s) this.exceptionTransformer.transform(e2);
            if (sVar != null) {
                return new g(sVar, null, null, 30);
            }
            String message = e2.getMessage();
            if (message == null) {
                message = in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION + e2;
            }
            return new g(new q(message, null, null, null, null, 30), null, null, 30);
        }
    }
}
