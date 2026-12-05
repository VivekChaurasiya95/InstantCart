package in.swiggy.android.track.v4.repository;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.track.v4.network.TrackApis;
import in.swiggy.android.track.v4.network.TrackDlmUpdateData;
import in.swiggy.android.track.v4.network.TrackDlmUpdateRequest;
import in.swiggy.android.track.v4.network.TrackDlmUpdateResponse;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f66961a;

    public a(List list) {
        list.getClass();
        this.f66961a = CollectionsKt.s0(new in.swiggy.android.feature.address.a(15), list);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(TrackDlmUpdateRequest trackDlmUpdateRequest, ContinuationImpl continuationImpl) {
        TrackDlmRepository$updateIssue$1 trackDlmRepository$updateIssue$1;
        String statusMessage;
        Integer statusCode;
        String toastMessage;
        if (continuationImpl instanceof TrackDlmRepository$updateIssue$1) {
            trackDlmRepository$updateIssue$1 = (TrackDlmRepository$updateIssue$1) continuationImpl;
            int i2 = trackDlmRepository$updateIssue$1.f66941c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackDlmRepository$updateIssue$1.f66941c = i2 - Integer.MIN_VALUE;
            } else {
                trackDlmRepository$updateIssue$1 = new TrackDlmRepository$updateIssue$1(this, continuationImpl);
            }
        } else {
            trackDlmRepository$updateIssue$1 = new TrackDlmRepository$updateIssue$1(this, continuationImpl);
        }
        Object objA = trackDlmRepository$updateIssue$1.f66940a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackDlmRepository$updateIssue$1.f66941c;
        try {
            if (i3 == 0) {
                l.b(objA);
                in.swiggy.android.track.v4.api.a aVar = (in.swiggy.android.track.v4.api.a) this.f66961a;
                trackDlmRepository$updateIssue$1.f66941c = 1;
                objA = aVar.a(trackDlmUpdateRequest, trackDlmRepository$updateIssue$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            Response response = (Response) objA;
            TrackDlmUpdateResponse trackDlmUpdateResponse = (TrackDlmUpdateResponse) response.body();
            if (response.isSuccessful() && trackDlmUpdateResponse != null && (statusCode = trackDlmUpdateResponse.getStatusCode()) != null && statusCode.intValue() == 0) {
                TrackDlmUpdateData data = trackDlmUpdateResponse.getData();
                if (data == null || (toastMessage = data.getToastMessage()) == null || StringsKt.T(toastMessage)) {
                    toastMessage = null;
                }
                return new c(toastMessage);
            }
            if (trackDlmUpdateResponse == null || (statusMessage = trackDlmUpdateResponse.getStatusMessage()) == null || StringsKt.T(statusMessage)) {
                statusMessage = null;
            }
            return new b(statusMessage);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            w.l("TrackDlmRepository", e3);
            return new b(null);
        }
    }

    public a(TrackApis trackApis) {
        trackApis.getClass();
        this.f66961a = trackApis;
    }

    public a(in.swiggy.android.track.v4.api.a aVar) {
        this.f66961a = aVar;
    }
}
