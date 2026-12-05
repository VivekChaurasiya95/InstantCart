package in.swiggy.android.screenshotcapture.internal.upload;

import in.swiggy.android.screenshotcapture.kit.v;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.z;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f63308a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f63309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f63310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f63311e;

    public p(o oVar, k kVar, dagger.a aVar, com.google.android.play.core.integrity.d dVar) {
        in.swiggy.android.commons.utils.e eVar = in.swiggy.android.commons.utils.e.f31961a;
        aVar.getClass();
        this.f63308a = oVar;
        this.b = kVar;
        this.f63309c = aVar;
        this.f63310d = dVar;
        this.f63311e = in.swiggy.android.commons.utils.e.f31962c.limitedParallelism(3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(p pVar, ArrayList arrayList, ContinuationImpl continuationImpl) {
        ScreenshotUploadClient$fetchUploadUrls$1 screenshotUploadClient$fetchUploadUrls$1;
        String strString;
        pVar.getClass();
        if (continuationImpl instanceof ScreenshotUploadClient$fetchUploadUrls$1) {
            screenshotUploadClient$fetchUploadUrls$1 = (ScreenshotUploadClient$fetchUploadUrls$1) continuationImpl;
            int i2 = screenshotUploadClient$fetchUploadUrls$1.f63264d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotUploadClient$fetchUploadUrls$1.f63264d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotUploadClient$fetchUploadUrls$1 = new ScreenshotUploadClient$fetchUploadUrls$1(pVar, continuationImpl);
            }
        } else {
            screenshotUploadClient$fetchUploadUrls$1 = new ScreenshotUploadClient$fetchUploadUrls$1(pVar, continuationImpl);
        }
        Object objA = screenshotUploadClient$fetchUploadUrls$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotUploadClient$fetchUploadUrls$1.f63264d;
        try {
            if (i3 == 0) {
                kotlin.l.b(objA);
                in.swiggy.android.screenshotcapture.kit.i iVar = new in.swiggy.android.screenshotcapture.kit.i(arrayList.size());
                o oVar = pVar.f63308a;
                screenshotUploadClient$fetchUploadUrls$1.f63262a = arrayList;
                screenshotUploadClient$fetchUploadUrls$1.f63264d = 1;
                objA = oVar.a(iVar, screenshotUploadClient$fetchUploadUrls$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = screenshotUploadClient$fetchUploadUrls$1.f63262a;
                kotlin.l.b(objA);
            }
            Response response = (Response) objA;
            if (response.isSuccessful()) {
                in.swiggy.android.screenshotcapture.kit.j jVar = (in.swiggy.android.screenshotcapture.kit.j) response.body();
                List urls = jVar != null ? jVar.getUrls() : null;
                if (urls != null && urls.size() == arrayList.size()) {
                    List list = urls;
                    ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                    int i4 = 0;
                    for (Object obj : list) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        arrayList2.add(new Pair(((in.swiggy.android.screenshotcapture.kit.k) arrayList.get(i4)).f63349a, (v) obj));
                        i4 = i5;
                    }
                    return p0.n(arrayList2);
                }
            } else {
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody != null && (strString = responseBodyErrorBody.string()) != null) {
                    kotlin.text.b0.I(200, strString);
                    return null;
                }
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        return null;
    }
}
