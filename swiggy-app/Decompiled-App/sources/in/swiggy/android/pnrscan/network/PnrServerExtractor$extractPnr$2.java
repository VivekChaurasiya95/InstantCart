package in.swiggy.android.pnrscan.network;

import android.graphics.Bitmap;
import android.util.Base64;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.pnrscan.PnrAnalyzeException;
import in.swiggy.android.pnrscan.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f0;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.pnrscan.network.PnrServerExtractor$extractPnr$2", f = "PnrServerExtractor.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
final class PnrServerExtractor$extractPnr$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62204a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f62205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f62206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f62207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f62208f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PnrServerExtractor$extractPnr$2(d dVar, Bitmap bitmap, int i2, e eVar, long j2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f62205c = bitmap;
        this.f62206d = i2;
        this.f62207e = eVar;
        this.f62208f = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PnrServerExtractor$extractPnr$2(this.b, this.f62205c, this.f62206d, this.f62207e, this.f62208f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PnrServerExtractor$extractPnr$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PnrAnalyzeException.Api, PnrAnalyzeException.Network {
        String pnr;
        d dVar = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62204a;
        long j2 = this.f62208f;
        String str = null;
        try {
            if (i2 == 0) {
                l.b(obj);
                Bitmap bitmapCreateScaledBitmap = this.f62205c;
                float fMax = Math.max(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight());
                if (fMax > 768.0f) {
                    float f2 = 768.0f / fMax;
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, kotlin.math.c.b(bitmapCreateScaledBitmap.getWidth() * f2), kotlin.math.c.b(bitmapCreateScaledBitmap.getHeight() * f2), true);
                }
                int iD = r.d(this.f62206d, 40, 100);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, iD, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray.getClass();
                while (byteArray.length > 400000 && iD > 40) {
                    iD -= 10;
                    if (iD < 40) {
                        iD = 40;
                    }
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, iD, byteArrayOutputStream2);
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArray.getClass();
                }
                this.f62207e.invoke(Integer.valueOf(byteArray.length));
                String strEncodeToString = Base64.encodeToString(byteArray, 2);
                strEncodeToString.getClass();
                b bVar = new b("data:image/jpeg;base64,".concat(strEncodeToString));
                w.e("IrctcPnrScan", "Server PNR analyze request (timeout=" + j2 + "s)");
                long j3 = 1000 * j2;
                PnrServerExtractor$extractPnr$2$response$1 pnrServerExtractor$extractPnr$2$response$1 = new PnrServerExtractor$extractPnr$2$response$1(dVar, bVar, null);
                this.f62204a = 1;
                obj = f0.g(j3, pnrServerExtractor$extractPnr$2$response$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            Response response = (Response) obj;
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
            if (!response.isSuccessful() || aVar == null) {
                w.e("IrctcPnrScan", "Server PNR analyze HTTP failure: " + response.code());
                throw new PnrAnalyzeException.Api(androidx.camera.camera2.internal.l.i(response.code(), "HTTP "), null);
            }
            if (aVar.j()) {
                w.e("IrctcPnrScan", "Session invalid (statusCode 999)");
                throw new PnrAnalyzeException.Api("Session invalid", null);
            }
            if (!aVar.h()) {
                w.e("IrctcPnrScan", "Server PNR analyze error: " + aVar.getStatusMessage());
                throw new PnrAnalyzeException.Api(defpackage.w.k("Server error: ", aVar.getStatusMessage()), null);
            }
            c cVar = (c) aVar.getData();
            if (cVar != null && (pnr = cVar.getPnr()) != null && !StringsKt.T(pnr)) {
                str = pnr;
            }
            w.e("IrctcPnrScan", "Server PNR analyze result: " + str);
            return str;
        } catch (IOException e2) {
            w.e("IrctcPnrScan", "Server PNR analyze network failure: " + e2.getMessage());
            String message = e2.getMessage();
            if (message == null) {
                message = "Network error";
            }
            throw new PnrAnalyzeException.Network(message, e2);
        } catch (TimeoutCancellationException e3) {
            w.e("IrctcPnrScan", "Server PNR analyze timed out after " + j2 + "s");
            throw new PnrAnalyzeException.Network("Request timed out", e3);
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
