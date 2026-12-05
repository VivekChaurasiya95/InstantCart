package in.swiggy.android.cappingsdk.data.repo;

import com.payu.threedsui.constants.UIConstant;
import com.swiggy.sand.frequency.frequencyservice.v1.EntityCounterInfo;
import com.swiggy.sand.frequency.frequencyservice.v1.StatusCode;
import com.swiggy.sand.frequency.frequencyservice.v1.UpdateCounterRequest;
import com.swiggy.sand.frequency.frequencyservice.v1.UpdateCounterResponse;
import defpackage.e;
import in.swiggy.android.cappingsdk.data.models.d;
import in.swiggy.android.cappingsdk.data.models.f;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.data.c f30921a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f30922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.core.d f30923d;

    public b(in.swiggy.android.cappingsdk.data.c cVar, boolean z, d dVar, in.swiggy.android.cappingsdk.core.d dVar2) {
        dVar.getClass();
        dVar2.getClass();
        this.f30921a = cVar;
        this.b = z;
        this.f30922c = dVar;
        this.f30923d = dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r8 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(b bVar, ArrayList arrayList, ContinuationImpl continuationImpl) {
        CappingSDKRemoteRepo$callSyncApi$1 cappingSDKRemoteRepo$callSyncApi$1;
        if (continuationImpl instanceof CappingSDKRemoteRepo$callSyncApi$1) {
            cappingSDKRemoteRepo$callSyncApi$1 = (CappingSDKRemoteRepo$callSyncApi$1) continuationImpl;
            int i2 = cappingSDKRemoteRepo$callSyncApi$1.f30903c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cappingSDKRemoteRepo$callSyncApi$1.f30903c = i2 - Integer.MIN_VALUE;
            } else {
                cappingSDKRemoteRepo$callSyncApi$1 = new CappingSDKRemoteRepo$callSyncApi$1(bVar, continuationImpl);
            }
        } else {
            cappingSDKRemoteRepo$callSyncApi$1 = new CappingSDKRemoteRepo$callSyncApi$1(bVar, continuationImpl);
        }
        Object objA = cappingSDKRemoteRepo$callSyncApi$1.f30902a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cappingSDKRemoteRepo$callSyncApi$1.f30903c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(objA);
                    return (Response) objA;
                }
                if (i3 == 2) {
                    l.b(objA);
                    return (Response) objA;
                }
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
            boolean z = bVar.b;
            in.swiggy.android.cappingsdk.data.c cVar = bVar.f30921a;
            if (z) {
                UpdateCounterRequest updateCounterRequestB = b(arrayList);
                cappingSDKRemoteRepo$callSyncApi$1.f30903c = 1;
                objA = cVar.b(updateCounterRequestB, cappingSDKRemoteRepo$callSyncApi$1);
                if (objA == coroutineSingletons) {
                }
                return (Response) objA;
            }
            f fVar = new f(arrayList);
            cappingSDKRemoteRepo$callSyncApi$1.f30903c = 2;
            objA = cVar.a(fVar, cappingSDKRemoteRepo$callSyncApi$1);
            return coroutineSingletons;
        } catch (Exception unused) {
            Response responseError = Response.error(r.ERROR_CODE_INTERNAL, ResponseBody.Companion.create$default(ResponseBody.INSTANCE, "", (MediaType) null, 1, (Object) null));
            responseError.getClass();
            return responseError;
        }
    }

    public static UpdateCounterRequest b(List list) {
        List<in.swiggy.android.cappingsdk.data.models.e> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (in.swiggy.android.cappingsdk.data.models.e eVar : list2) {
            String entityId = eVar.getEntityId();
            String entityType = eVar.getEntityType();
            int count = eVar.getCount();
            String lastSeenUjId = eVar.getLastSeenUjId();
            if (lastSeenUjId == null) {
                lastSeenUjId = "";
            }
            arrayList.add(new EntityCounterInfo(entityId, entityType, count, lastSeenUjId, null, 16, null));
        }
        return new UpdateCounterRequest(null, arrayList, null, 5, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00da  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:34:0x0106  */
    /* JADX WARN: Code duplicated, block: B:35:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0114  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b  */
    /* JADX WARN: Code duplicated, block: B:46:0x014c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x013b -> B:44:0x0142). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(int r21, long r22, long r24, int r26, kotlin.jvm.functions.Function1 r27, kotlin.coroutines.jvm.internal.ContinuationImpl r28) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.cappingsdk.data.repo.b.c(int, long, long, int, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(List list, ContinuationImpl continuationImpl) {
        CappingSDKRemoteRepo$syncData$1 cappingSDKRemoteRepo$syncData$1;
        String message;
        StatusCode status_code;
        if (continuationImpl instanceof CappingSDKRemoteRepo$syncData$1) {
            cappingSDKRemoteRepo$syncData$1 = (CappingSDKRemoteRepo$syncData$1) continuationImpl;
            int i2 = cappingSDKRemoteRepo$syncData$1.f30916c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cappingSDKRemoteRepo$syncData$1.f30916c = i2 - Integer.MIN_VALUE;
            } else {
                cappingSDKRemoteRepo$syncData$1 = new CappingSDKRemoteRepo$syncData$1(this, continuationImpl);
            }
        } else {
            cappingSDKRemoteRepo$syncData$1 = new CappingSDKRemoteRepo$syncData$1(this, continuationImpl);
        }
        CappingSDKRemoteRepo$syncData$1 cappingSDKRemoteRepo$syncData$2 = cappingSDKRemoteRepo$syncData$1;
        Object objC = cappingSDKRemoteRepo$syncData$2.f30915a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cappingSDKRemoteRepo$syncData$2.f30916c;
        if (i3 == 0) {
            l.b(objC);
            List<in.swiggy.android.cappingsdk.data.entity.a> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (in.swiggy.android.cappingsdk.data.entity.a aVar : list2) {
                arrayList.add(new in.swiggy.android.cappingsdk.data.models.e(aVar.f30876d, aVar.f30874a, aVar.b, aVar.f30875c));
            }
            this.f30923d.a("syncing with BE");
            d dVar = this.f30922c;
            int i4 = dVar.f30893d;
            int i5 = dVar.f30894e;
            Function1 cappingSDKRemoteRepo$syncData$response$1 = new CappingSDKRemoteRepo$syncData$response$1(this, arrayList, null);
            cappingSDKRemoteRepo$syncData$2.f30916c = 1;
            objC = c(i4, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, 60000L, i5, cappingSDKRemoteRepo$syncData$response$1, cappingSDKRemoteRepo$syncData$2);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objC);
        }
        Response response = (Response) objC;
        UpdateCounterResponse updateCounterResponse = (UpdateCounterResponse) response.body();
        if (!response.isSuccessful()) {
            return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new g(7, null, null, null), null, null, 30);
        }
        if (Intrinsics.e(updateCounterResponse != null ? updateCounterResponse.getStatus_code() : null, StatusCode.STATUS_CODE_SUCCESS.INSTANCE)) {
            return in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, updateCounterResponse.getCapped_entities(), null, 6);
        }
        in.swiggy.android.tejas.f.a aVar2 = in.swiggy.android.tejas.f.Companion;
        int f26788a = (updateCounterResponse == null || (status_code = updateCounterResponse.getStatus_code()) == null) ? StatusCode.STATUS_CODE_FAILURE.INSTANCE.f27156a : status_code.getF27156a();
        if (updateCounterResponse == null || (message = updateCounterResponse.getMessage()) == null) {
            message = "";
        }
        return in.swiggy.android.tejas.f.a.a(aVar2, new in.swiggy.android.tejas.commons.error.c(f26788a, message, null, null), null, null, 30);
    }
}
