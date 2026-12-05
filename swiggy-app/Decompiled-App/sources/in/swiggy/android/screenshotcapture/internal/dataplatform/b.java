package in.swiggy.android.screenshotcapture.internal.dataplatform;

import com.google.android.play.core.integrity.d;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.dagger.a9;
import in.swiggy.android.dagger.b9;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.m;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dataplatform.b f63095a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f63096c;

    public b(in.swiggy.android.tejas.feature.dataplatform.b bVar, e eVar, d dVar) {
        bVar.getClass();
        this.f63095a = bVar;
        this.b = eVar;
        this.f63096c = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ArrayList arrayList, ContinuationImpl continuationImpl) {
        ScreenshotMetadataApi$send$1 screenshotMetadataApi$send$1;
        if (continuationImpl instanceof ScreenshotMetadataApi$send$1) {
            screenshotMetadataApi$send$1 = (ScreenshotMetadataApi$send$1) continuationImpl;
            int i2 = screenshotMetadataApi$send$1.f63082d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                screenshotMetadataApi$send$1.f63082d = i2 - Integer.MIN_VALUE;
            } else {
                screenshotMetadataApi$send$1 = new ScreenshotMetadataApi$send$1(this, continuationImpl);
            }
        } else {
            screenshotMetadataApi$send$1 = new ScreenshotMetadataApi$send$1(this, continuationImpl);
        }
        Object objB = screenshotMetadataApi$send$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = screenshotMetadataApi$send$1.f63082d;
        d dVar = this.f63096c;
        try {
            if (i3 == 0) {
                l.b(objB);
                if (arrayList.isEmpty()) {
                    return Unit.f87273a;
                }
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    arrayList2.add(this.b.h(cVar.f63097a, cVar.b));
                }
                screenshotMetadataApi$send$1.f63080a = arrayList;
                screenshotMetadataApi$send$1.f63082d = 1;
                objB = b(arrayList2, screenshotMetadataApi$send$1);
                if (objB == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = screenshotMetadataApi$send$1.f63080a;
                l.b(objB);
            }
            Response response = (Response) objB;
            if (!response.isSuccessful()) {
                dVar.i(arrayList.size(), "http_" + response.code());
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            dVar.i(arrayList.size(), LogLevel.EXCEPTION);
        }
        return Unit.f87273a;
    }

    public final Object b(ArrayList arrayList, kotlin.coroutines.d dVar) {
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.dataplatform.model.a aVar = (in.swiggy.android.tejas.feature.dataplatform.model.a) it.next();
            arrayList2.add(new in.swiggy.android.tejas.feature.dataplatform.model.a(aVar.getHeader(), aVar.getEvent()));
        }
        t tVarA = this.f63095a.a(arrayList2);
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        androidx.constraintlayout.compose.t tVar = new androidx.constraintlayout.compose.t(new b9(mVar, 8));
        androidx.constraintlayout.compose.t tVar2 = new androidx.constraintlayout.compose.t(new b9(mVar, 9));
        tVarA.getClass();
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(tVar, tVar2);
        tVarA.c(consumerSingleObserver);
        mVar.v(new a9(consumerSingleObserver, 4));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }
}
