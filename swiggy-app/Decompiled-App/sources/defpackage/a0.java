package defpackage;

import com.bureau.base.models.BureauHeader;
import com.bureau.devicefingerprint.models.EncryptedDeviceData;
import com.bureau.devicefingerprint.models.Payload;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.mvvm.services.f;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.data.remote.RemoteDataSourceImpl$sendData$3", f = "RemoteDataSourceImpl.kt", l = {57, 57}, m = "invokeSuspend")
@Instrumented
public final class a0 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1 f47a;
    public EncryptedDeviceData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f49d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EncryptedDeviceData f50e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f51f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f52g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(g0 g0Var, EncryptedDeviceData encryptedDeviceData, String str, f fVar, d dVar) {
        super(2, dVar);
        this.f49d = g0Var;
        this.f50e = encryptedDeviceData;
        this.f51f = str;
        this.f52g = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new a0(this.f49d, this.f50e, this.f51f, this.f52g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a0) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        if (r13 == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        EncryptedDeviceData encryptedDeviceData;
        String str;
        d1 d1Var;
        String strA;
        String string;
        String action;
        String iv;
        String payload;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48c;
        g0 g0Var = this.f49d;
        if (i2 == 0) {
            l.b(obj);
            Object f87262a = g0Var.f27481e.getF87262a();
            Deobfuscator$devicefingerprint$Release.getString(-81662063793539L);
            f87262a.getClass();
            d1 d1Var2 = (d1) f87262a;
            this.f47a = d1Var2;
            encryptedDeviceData = this.f50e;
            this.b = encryptedDeviceData;
            this.f48c = 1;
            char c2 = g0Var.f27479c ? (char) 2 : (char) 1;
            Pair pair = new Pair(BureauHeader.CONTENT_TYPE.getValue(), Deobfuscator$devicefingerprint$Release.getString(-82572596860291L));
            Pair pair2 = new Pair(BureauHeader.X_BUREAU_AUTH_CREDENTIAL_ID.getValue(), this.f51f);
            String value = BureauHeader.X_BUREAU_API_VERSION.getValue();
            if (c2 == 1) {
                str = "1.1.2";
            } else {
                if (c2 != 2) {
                    throw null;
                }
                str = "1.1.4";
            }
            Map mapG = p0.g(pair, pair2, new Pair(value, str));
            if (mapG != coroutineSingletons) {
                d1Var = d1Var2;
                obj = mapG;
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            encryptedDeviceData = this.b;
            d1Var = this.f47a;
            l.b(obj);
        } else {
            if (i2 != 2) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-82740100584835L));
                return null;
            }
            l.b(obj);
        }
        Response response = (Response) obj;
        boolean zIsSuccessful = response.isSuccessful();
        f fVar = this.f52g;
        if (zIsSuccessful) {
            ResponseBody responseBody = (ResponseBody) response.body();
            if (responseBody != null) {
                String strString = responseBody.string();
                Gson gson = g0Var.b;
                Payload payload2 = (Payload) (gson == null ? gson.fromJson(strString, Payload.class) : GsonInstrumentation.fromJson(gson, strString, Payload.class));
                if (payload2 != null && (payload = payload2.getPayload()) != null && !StringsKt.T(payload)) {
                    fVar.a(payload2.getPayload(), null);
                } else if (payload2 == null || (action = payload2.getAction()) == null || StringsKt.T(action) || (iv = payload2.getIv()) == null || StringsKt.T(iv)) {
                    fVar.a(null, null);
                } else {
                    fVar.a(payload2.getAction(), payload2.getIv());
                }
            } else {
                fVar.a(null, null);
            }
        } else {
            int iCode = response.code();
            try {
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody == null || (string = responseBodyErrorBody.string()) == null) {
                    string = Deobfuscator$devicefingerprint$Release.getString(-82645611304323L);
                }
                strA = g0.b(g0Var, string, iCode);
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
                LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-82649906271619L), "Error parsing server response: " + th.getMessage());
                g0Var.getClass();
                strA = g0.a(iCode);
            }
            fVar.h(strA, String.valueOf(iCode), null);
        }
        return Unit.f87273a;
        this.f47a = null;
        this.b = null;
        this.f48c = 2;
        obj = d1Var.a(encryptedDeviceData, (Map) obj, this);
    }
}
