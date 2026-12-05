package androidx.compose.foundation.gestures;

import android.app.Activity;
import android.os.SystemClock;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.wibmo.threeds2.sdk.cfg.ErrorMessage;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.pojo.ErrorMessages;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.juspay.hyperpayu.PayUBridge;
import java.util.Locale;
import kotlin.jvm.internal.Ref$LongRef;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements com.google.android.exoplayer2.extractor.k, com.google.android.exoplayer2.extractor.l, com.google.android.exoplayer2.source.dash.g, rx.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3402a;
    public Object b;

    public n1(com.google.android.exoplayer2.extractor.k kVar, long j2) {
        this.b = kVar;
        com.google.android.exoplayer2.util.c.e(kVar.getPosition() >= j2);
        this.f3402a = j2;
    }

    public static void J(n1 n1Var) {
        n1Var.f3402a = 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long A() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long B(long j2, long j3) {
        return ((com.google.android.exoplayer2.extractor.f) this.b).f17242a;
    }

    public com.google.android.datatransport.runtime.firebase.transport.c D() {
        return new com.google.android.datatransport.runtime.firebase.transport.c(this.f3402a, (LogEventDropped$Reason) this.b);
    }

    public long E(float f2, long j2, boolean z) {
        long jG;
        long j3 = this.f3402a;
        if (z) {
            jG = androidx.compose.ui.geometry.b.g(j3, j2);
            this.f3402a = jG;
        } else {
            jG = androidx.compose.ui.geometry.b.g(j3, j2);
        }
        if ((((Orientation) this.b) == null ? androidx.compose.ui.geometry.b.c(jG) : Math.abs(H(jG))) < f2) {
            return 9205357640488583168L;
        }
        Orientation orientation = (Orientation) this.b;
        long j4 = this.f3402a;
        if (orientation == null) {
            float fC = androidx.compose.ui.geometry.b.c(j4);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) / fC;
            return androidx.compose.ui.geometry.b.f(this.f3402a, androidx.compose.ui.geometry.b.h((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j4 & 4294967295L)) / fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), f2));
        }
        float fH = H(j4) - (Math.signum(H(this.f3402a)) * f2);
        long j5 = this.f3402a;
        Orientation orientation2 = (Orientation) this.b;
        Orientation orientation3 = Orientation.Horizontal;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (orientation2 == orientation3 ? j5 & 4294967295L : j5 >> 32));
        if (((Orientation) this.b) != orientation3) {
            return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fH)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fH)) << 32);
    }

    public boolean G(long j2) {
        long jG = androidx.compose.ui.geometry.b.g(this.f3402a, j2);
        double dAtan2 = ((double) (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jG & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jG >> 32))))) * 180.0f)) / 3.141592653589793d;
        Orientation orientation = (Orientation) this.b;
        int i2 = orientation == null ? -1 : m1.f3399a[orientation.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || dAtan2 <= 30.0d) {
                return false;
            }
        } else if (dAtan2 >= 30.0d) {
            return false;
        }
        return true;
    }

    public float H(long j2) {
        return Float.intBitsToFloat((int) (((Orientation) this.b) == Orientation.Horizontal ? j2 >> 32 : j2 & 4294967295L));
    }

    public void I(long j2) {
        this.f3402a = j2;
    }

    public void K(Orientation orientation) {
        this.b = orientation;
    }

    public void L(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.b) == null) {
            this.b = exc;
            this.f3402a = 100 + jElapsedRealtime;
        }
        if (jElapsedRealtime >= this.f3402a) {
            Exception exc2 = (Exception) this.b;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.b;
            this.b = null;
            throw exc3;
        }
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long b(long j2) {
        return ((com.google.android.exoplayer2.extractor.f) this.b).f17245e[(int) j2] - this.f3402a;
    }

    @Override // rx.e
    public void d() {
        ((ChallengeNativeActivity) this.b).A1.f17312a = 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long e(long j2, long j3) {
        return ((com.google.android.exoplayer2.extractor.f) this.b).f17244d[(int) j2];
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long f(long j2, long j3) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long g(long j2, long j3) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long getLength() {
        return ((com.google.android.exoplayer2.extractor.k) this.b).getLength() - this.f3402a;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long getPosition() {
        return ((com.google.android.exoplayer2.extractor.k) this.b).getPosition() - this.f3402a;
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public com.google.android.exoplayer2.source.dash.manifest.j h(long j2) {
        com.google.android.exoplayer2.extractor.f fVar = (com.google.android.exoplayer2.extractor.f) this.b;
        int i2 = (int) j2;
        return new com.google.android.exoplayer2.source.dash.manifest.j(null, fVar.f17243c[i2], fVar.b[i2]);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public boolean i(byte[] bArr, int i2, int i3, boolean z) {
        return ((com.google.android.exoplayer2.extractor.k) this.b).i(bArr, i2, i3, z);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long j(long j2, long j3) {
        return com.google.android.exoplayer2.util.x.e(((com.google.android.exoplayer2.extractor.f) this.b).f17245e, j2 + this.f3402a, true);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void l() {
        ((com.google.android.exoplayer2.extractor.k) this.b).l();
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public boolean m(byte[] bArr, int i2, int i3, boolean z) {
        return ((com.google.android.exoplayer2.extractor.k) this.b).m(bArr, 0, i3, z);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void n(int i2, byte[] bArr, int i3) {
        ((com.google.android.exoplayer2.extractor.k) this.b).n(i2, bArr, i3);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public long o(long j2) {
        return ((com.google.android.exoplayer2.extractor.f) this.b).f17242a;
    }

    @Override // rx.e
    public void onError(Throwable th) throws JSONException {
        com.wibmo.threeds2.sdk.ui.q qVar;
        com.wibmo.threeds2.sdk.ui.q qVar2;
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
        th.getMessage();
        if (com.wibmo.threeds2.sdk.ui.a.w == null) {
            challengeNativeActivity.finish();
            return;
        }
        int i2 = 26;
        if (th.getMessage().toString().toLowerCase(Locale.ROOT).contains("timeout")) {
            String message = th.getMessage();
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = com.wibmo.threeds2.sdk.ui.a.w.f27232g;
            String message2 = th.getMessage();
            PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
            Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
            Activity activity = (Activity) aVar.b;
            if (message2 == null || message2.length() == 0) {
                com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                anonymousClass1.onError(6, "Something went wrong, please try again");
            } else {
                com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, defpackage.w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, message2));
                anonymousClass1.onError(6, message2);
            }
            rx.d.a(new com.google.android.gms.measurement.internal.w(i2)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.airbnb.lottie.network.f(this, message, false, 15));
            return;
        }
        if (th.getMessage().contains("We could not Decrypt CRes")) {
            rx.d.a(new com.google.android.gms.measurement.internal.x(i2)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.google.android.gms.measurement.internal.v(27));
            if (!challengeNativeActivity.Y1.booleanValue() || (qVar2 = challengeNativeActivity.q) == null || !qVar2.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.r rVar = challengeNativeActivity.p;
                if (rVar != null && rVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                    com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
                }
            } else {
                com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
            }
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = com.wibmo.threeds2.sdk.ui.a.w.f27232g;
            String message3 = th.getMessage();
            PayUBridge.AnonymousClass1 anonymousClass2 = (PayUBridge.AnonymousClass1) aVar2.f73384d;
            Ref$LongRef ref$LongRef2 = (Ref$LongRef) aVar2.f73383c;
            Activity activity2 = (Activity) aVar2.b;
            if (message3 == null || message3.length() == 0) {
                com.google.android.gms.internal.ads.a.n(ref$LongRef2.f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                anonymousClass2.onError(6, "Something went wrong, please try again");
                return;
            } else {
                com.google.android.gms.internal.ads.a.n(ref$LongRef2.f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, defpackage.w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, message3));
                anonymousClass2.onError(6, message3);
                return;
            }
        }
        if (!challengeNativeActivity.Y1.booleanValue() || (qVar = challengeNativeActivity.q) == null || !qVar.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
            com.wibmo.threeds2.sdk.ui.r rVar2 = challengeNativeActivity.p;
            if (rVar2 != null && rVar2.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
            }
        } else {
            com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
        }
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = com.wibmo.threeds2.sdk.ui.a.w.f27232g;
        String message4 = th.getMessage();
        PayUBridge.AnonymousClass1 anonymousClass3 = (PayUBridge.AnonymousClass1) aVar3.f73384d;
        Ref$LongRef ref$LongRef3 = (Ref$LongRef) aVar3.f73383c;
        Activity activity3 = (Activity) aVar3.b;
        if (message4 == null || message4.length() == 0) {
            com.google.android.gms.internal.ads.a.n(ref$LongRef3.f87428a, activity3, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
            anonymousClass3.onError(6, "Something went wrong, please try again");
        } else {
            com.google.android.gms.internal.ads.a.n(ref$LongRef3.f87428a, activity3, LoggingConstants.THREE_DS_CHALLENGE_FLOW, defpackage.w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, message4));
            anonymousClass3.onError(6, message4);
        }
        LogInstrumentation.e("wibmo.3dssdk.CllNative", "We have error: " + th, th);
    }

    @Override // rx.e
    public void onNext(Object obj) throws JSONException {
        com.wibmo.threeds2.sdk.ui.q qVar;
        com.wibmo.threeds2.sdk.ui.q qVar2;
        com.wibmo.threeds2.sdk.impl.e eVar = com.wibmo.threeds2.sdk.ui.a.w;
        ChallengeNativeActivity challengeNativeActivity = (ChallengeNativeActivity) this.b;
        if (eVar == null) {
            challengeNativeActivity.finish();
            return;
        }
        CRes cRes = eVar.f27234i;
        challengeNativeActivity.f27239i = cRes;
        ErrorMessages errorMessages = eVar.f27235j;
        challengeNativeActivity.f27240j = errorMessages;
        if (errorMessages != null) {
            if (!challengeNativeActivity.Y1.booleanValue() || (qVar2 = challengeNativeActivity.q) == null || !qVar2.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
                com.wibmo.threeds2.sdk.ui.r rVar = challengeNativeActivity.p;
                if (rVar != null && rVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
                    com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
                }
            } else {
                com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
            }
            if (challengeNativeActivity.f27240j.getErrorCode().equalsIgnoreCase("302")) {
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = com.wibmo.threeds2.sdk.ui.a.w.f27232g;
                String string = challengeNativeActivity.getResources().getString(com.wibmo.threeds2.sdk.h.we_could_not_decrypt_cres);
                PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
                Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
                Activity activity = (Activity) aVar.b;
                if (string == null || string.length() == 0) {
                    com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                    anonymousClass1.onError(6, "Something went wrong, please try again");
                } else {
                    com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, defpackage.w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, string));
                    anonymousClass1.onError(6, string);
                }
                challengeNativeActivity.finish();
            } else {
                challengeNativeActivity.f27240j.getAcsTransID();
                challengeNativeActivity.f27240j.getErrorCode();
                String errorDescription = challengeNativeActivity.f27240j.getErrorDescription();
                challengeNativeActivity.f27240j.getErrorDetail();
                ErrorMessage errorMessage = new ErrorMessage(errorDescription);
                challengeNativeActivity.f27240j.getErrorComponent();
                challengeNativeActivity.f27240j.getErrorMessageType();
                challengeNativeActivity.f27240j.getMessageType();
                com.wibmo.threeds2.sdk.ui.a.w.f27232g.U(new com.google.android.gms.dynamic.d(errorMessage, 11));
                challengeNativeActivity.finish();
            }
        } else if (!challengeNativeActivity.X1.f27192h || cRes == null || cRes.getAcsUiType() == null || challengeNativeActivity.f27239i.getAcsUiType().equals("01")) {
            challengeNativeActivity.J0();
            if (challengeNativeActivity.a2) {
                challengeNativeActivity.o2.setText("OTP could not be verified. Please retry with latest OTP");
            }
        } else {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = com.wibmo.threeds2.sdk.ui.a.w.f27232g;
            PayUBridge.AnonymousClass1 anonymousClass2 = (PayUBridge.AnonymousClass1) aVar2.f73384d;
            com.google.android.gms.internal.ads.a.n(((Ref$LongRef) aVar2.f73383c).f87428a, (Activity) aVar2.b, LoggingConstants.THREE_DS_CHALLENGE_FLOW, defpackage.w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, "There is an issue with the card. It can be due to card expiry or blockage of card or some issue with the bank."));
            anonymousClass2.onError(6, "There is an issue with the card. It can be due to card expiry or blockage of card or some issue with the bank.");
            challengeNativeActivity.finish();
        }
        if (challengeNativeActivity.Y1.booleanValue() && (qVar = challengeNativeActivity.q) != null && qVar.isShowing() && !challengeNativeActivity.isFinishing() && !challengeNativeActivity.s) {
            com.wibmo.threeds2.sdk.ui.t.f(challengeNativeActivity.q);
            return;
        }
        com.wibmo.threeds2.sdk.ui.r rVar2 = challengeNativeActivity.p;
        if (rVar2 == null || !rVar2.isShowing() || challengeNativeActivity.isFinishing() || challengeNativeActivity.s) {
            return;
        }
        com.wibmo.threeds2.sdk.ui.t.g(challengeNativeActivity.p);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public long p() {
        return ((com.google.android.exoplayer2.extractor.k) this.b).p() - this.f3402a;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void r(int i2) {
        ((com.google.android.exoplayer2.extractor.k) this.b).r(i2);
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public int read(byte[] bArr, int i2, int i3) {
        return ((com.google.android.exoplayer2.extractor.k) this.b).read(bArr, i2, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void readFully(byte[] bArr, int i2, int i3) {
        ((com.google.android.exoplayer2.extractor.k) this.b).readFully(bArr, i2, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public int s(int i2, byte[] bArr, int i3) {
        return ((com.google.android.exoplayer2.extractor.k) this.b).s(i2, bArr, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public int t(int i2) {
        return ((com.google.android.exoplayer2.extractor.k) this.b).t(i2);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void v(com.google.android.exoplayer2.extractor.s sVar) {
        ((com.google.android.exoplayer2.extractor.l) this.b).v(new com.google.android.exoplayer2.extractor.jpeg.d(this, sVar));
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public void w(int i2) {
        ((com.google.android.exoplayer2.extractor.k) this.b).w(i2);
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public void x() {
        ((com.google.android.exoplayer2.extractor.l) this.b).x();
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public com.google.android.exoplayer2.extractor.v y(int i2, int i3) {
        return ((com.google.android.exoplayer2.extractor.l) this.b).y(i2, i3);
    }

    @Override // com.google.android.exoplayer2.source.dash.g
    public boolean z() {
        return true;
    }

    public n1(com.google.android.gms.common.util.c cVar) {
        com.google.android.gms.common.internal.c0.i(cVar);
        this.b = cVar;
    }

    public /* synthetic */ n1(Object obj, long j2) {
        this.b = obj;
        this.f3402a = j2;
    }

    public n1() {
        this.f3402a = 0L;
        this.b = LogEventDropped$Reason.REASON_UNKNOWN;
    }

    public /* synthetic */ n1(Orientation orientation) {
        this(orientation, 0L);
    }
}
