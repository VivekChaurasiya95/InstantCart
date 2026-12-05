package in.swiggy.address.formV2.statemanagers.voiceDirections;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Build;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.discovery.services.h;
import in.swiggy.android.dls.g;
import in.swiggy.android.mvvm.services.k;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.l;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.i0;
import okio.s0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f28117a;
    public final in.swiggy.android.tejas.feature.voiceDirections.repository.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f28118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f28119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f28120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f28121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f28122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f28124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f28125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.voiceDirections.model.d f28126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MediaRecorder f28128m;
    public MediaPlayer n;
    public final Lazy o;
    public final j0 p;
    public final d0 q;
    public int r;
    public final q0 s;
    public final e0 t;
    public final f0 u;
    public final q0 v;
    public final e0 w;
    public g1 x;

    public f(Application application, in.swiggy.android.tejas.feature.voiceDirections.repository.b bVar, in.swiggy.android.repositories.interfaces.a aVar, k kVar, s sVar, IFeatureFlags iFeatureFlags) {
        application.getClass();
        aVar.getClass();
        kVar.getClass();
        sVar.getClass();
        iFeatureFlags.getClass();
        this.f28117a = application;
        this.b = bVar;
        this.f28118c = aVar;
        this.f28119d = kVar;
        this.f28120e = sVar;
        this.f28121f = iFeatureFlags;
        final int i2 = 0;
        this.f28122g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.statemanagers.voiceDirections.b
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String absolutePath;
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar.f28121f, "address_s3_nr_logging", false);
                    default:
                        File externalFilesDir = fVar.f28117a.getExternalFilesDir(fVar.f28124i);
                        if (externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null) {
                            absolutePath = "";
                        }
                        return w.m(absolutePath, File.separator, fVar.f28125j);
                }
            }
        });
        this.f28123h = 60000;
        this.f28124i = "/File";
        this.f28125j = "voice.mp4";
        final int i3 = 1;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.statemanagers.voiceDirections.b
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String absolutePath;
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar.f28121f, "address_s3_nr_logging", false);
                    default:
                        File externalFilesDir = fVar.f28117a.getExternalFilesDir(fVar.f28124i);
                        if (externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null) {
                            absolutePath = "";
                        }
                        return w.m(absolutePath, File.separator, fVar.f28125j);
                }
            }
        });
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.p = j0VarB;
        this.q = i.c(j0VarB);
        q0 q0VarA = i.a(VoiceRecordingState.IDLE);
        this.s = q0VarA;
        e0 e0VarD = i.d(q0VarA);
        this.t = e0VarD;
        this.u = new f0(new VoiceDirectionsHandler$special$$inlined$transform$1(e0VarD, null, this));
        q0 q0VarA2 = i.a("00:00");
        this.v = q0VarA2;
        this.w = i.d(q0VarA2);
    }

    public static String e(int i2) {
        StringBuilder sb = new StringBuilder("00:");
        if (i2 == 60) {
            return "01:00";
        }
        if (i2 < 10) {
            sb.append("0");
            sb.append(i2);
        } else {
            sb.append(i2);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) throws Exception {
        VoiceDirectionsHandler$downloadAudioFile$1 voiceDirectionsHandler$downloadAudioFile$1;
        if (continuationImpl instanceof VoiceDirectionsHandler$downloadAudioFile$1) {
            voiceDirectionsHandler$downloadAudioFile$1 = (VoiceDirectionsHandler$downloadAudioFile$1) continuationImpl;
            int i2 = voiceDirectionsHandler$downloadAudioFile$1.f28084c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$downloadAudioFile$1.f28084c = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$downloadAudioFile$1 = new VoiceDirectionsHandler$downloadAudioFile$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$downloadAudioFile$1 = new VoiceDirectionsHandler$downloadAudioFile$1(this, continuationImpl);
        }
        Object objA = voiceDirectionsHandler$downloadAudioFile$1.f28083a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$downloadAudioFile$1.f28084c;
        if (i3 == 0) {
            l.b(objA);
            if (str == null || str.length() == 0) {
                throw new Exception("URL cannot be empty");
            }
            voiceDirectionsHandler$downloadAudioFile$1.f28084c = 1;
            objA = this.b.a(str, voiceDirectionsHandler$downloadAudioFile$1);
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
        if (!response.isSuccessful()) {
            kotlinx.io.a.B(androidx.camera.camera2.internal.l.i(response.code(), "Failed to download file: HTTP "));
            return null;
        }
        ResponseBody responseBody = (ResponseBody) response.body();
        if (responseBody == null) {
            kotlinx.io.a.B("Response body is null");
            return null;
        }
        File file = new File(f());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        i0 i0Var = new i0(new okio.d0(new FileOutputStream(file, false), new s0()));
        try {
            i0Var.T(responseBody.getSource());
            i0Var.close();
            return Unit.f87273a;
        } catch (CancellationException e2) {
            i0Var.close();
            throw e2;
        } catch (Exception e3) {
            i0Var.close();
            if (file.exists()) {
                file.delete();
            }
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x011a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0112, code lost:
    
        if (m("Looks like you are offline. Please check your internet connection and try again.", r0) == r1) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        VoiceDirectionsHandler$downloadS3Path$1 voiceDirectionsHandler$downloadS3Path$1;
        Exception exc;
        if (continuationImpl instanceof VoiceDirectionsHandler$downloadS3Path$1) {
            voiceDirectionsHandler$downloadS3Path$1 = (VoiceDirectionsHandler$downloadS3Path$1) continuationImpl;
            int i2 = voiceDirectionsHandler$downloadS3Path$1.f28087d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$downloadS3Path$1.f28087d = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$downloadS3Path$1 = new VoiceDirectionsHandler$downloadS3Path$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$downloadS3Path$1 = new VoiceDirectionsHandler$downloadS3Path$1(this, continuationImpl);
        }
        Object objC = voiceDirectionsHandler$downloadS3Path$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$downloadS3Path$1.f28087d;
        in.swiggy.android.tejas.feature.voiceDirections.model.d dVar = null;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(objC);
                } else if (i3 == 2) {
                    l.b(objC);
                } else {
                    if (i3 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    exc = voiceDirectionsHandler$downloadS3Path$1.f28085a;
                    l.b(objC);
                    LogInstrumentation.e("VoiceDirectionsHandler", "downloadS3Path: " + exc.getMessage());
                }
                this.f28126k = dVar;
                return Boolean.valueOf(dVar != null);
            }
            l.b(objC);
            in.swiggy.android.tejas.feature.voiceDirections.repository.b bVar = this.b;
            String strK = ((in.swiggy.android.repositories.saveablecontexts.f) this.f28118c).K();
            strK.getClass();
            voiceDirectionsHandler$downloadS3Path$1.f28087d = 1;
            objC = bVar.c(strK, voiceDirectionsHandler$downloadS3Path$1);
            if (objC == obj) {
                return obj;
            }
            in.swiggy.android.tejas.feature.voiceDirections.model.d dVar2 = (in.swiggy.android.tejas.feature.voiceDirections.model.d) objC;
            in.swiggy.android.tejas.feature.voiceDirections.model.a fields = dVar2.getFields();
            String bucket = fields != null ? fields.getBucket() : null;
            Lazy lazy = this.f28122g;
            if (bucket == null || bucket.length() == 0) {
                if (((Boolean) lazy.getF87262a()).booleanValue()) {
                    HashMap map = new HashMap();
                    map.put("type", "voice");
                    map.put("missing_field", "bucket");
                    j.H("address_s3_invalid_upload_response", map);
                }
                throw new Exception("Bucket cannot be empty");
            }
            in.swiggy.android.tejas.feature.voiceDirections.model.a fields2 = dVar2.getFields();
            String key = fields2 != null ? fields2.getKey() : null;
            if (key != null && key.length() != 0) {
                dVar = dVar2;
                this.f28126k = dVar;
                return Boolean.valueOf(dVar != null);
            }
            if (((Boolean) lazy.getF87262a()).booleanValue()) {
                HashMap map2 = new HashMap();
                map2.put("type", "voice");
                map2.put("missing_field", PayU3DS2Constants.KEY);
                j.H("address_s3_invalid_upload_response", map2);
            }
            throw new Exception("Key cannot be empty");
        } catch (NetworkConnectionException unused) {
            voiceDirectionsHandler$downloadS3Path$1.f28085a = null;
            voiceDirectionsHandler$downloadS3Path$1.f28087d = 2;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            voiceDirectionsHandler$downloadS3Path$1.f28085a = e3;
            voiceDirectionsHandler$downloadS3Path$1.f28087d = 3;
            if (m("Oops! Something went wrong. Please try again later.", voiceDirectionsHandler$downloadS3Path$1) != obj) {
                exc = e3;
            }
            return obj;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
    
        if (a(r7, r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, ContinuationImpl continuationImpl) {
        VoiceDirectionsHandler$downloadVoiceDirections$1 voiceDirectionsHandler$downloadVoiceDirections$1;
        in.swiggy.android.tejas.feature.voiceDirections.model.c cVar;
        if (continuationImpl instanceof VoiceDirectionsHandler$downloadVoiceDirections$1) {
            voiceDirectionsHandler$downloadVoiceDirections$1 = (VoiceDirectionsHandler$downloadVoiceDirections$1) continuationImpl;
            int i2 = voiceDirectionsHandler$downloadVoiceDirections$1.f28089c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$downloadVoiceDirections$1.f28089c = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$downloadVoiceDirections$1 = new VoiceDirectionsHandler$downloadVoiceDirections$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$downloadVoiceDirections$1 = new VoiceDirectionsHandler$downloadVoiceDirections$1(this, continuationImpl);
        }
        Object objB = voiceDirectionsHandler$downloadVoiceDirections$1.f28088a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$downloadVoiceDirections$1.f28089c;
        try {
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        l.b(objB);
                    } else {
                        if (i3 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l.b(objB);
                    }
                    d();
                    k();
                    r(VoiceRecordingState.RECORDED);
                    return Unit.f87273a;
                }
                l.b(objB);
                this.f28127l++;
                r(VoiceRecordingState.DOWNLOADING);
                try {
                    File file = new File(f());
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Exception unused) {
                }
                String strK = ((in.swiggy.android.repositories.saveablecontexts.f) this.f28118c).K();
                in.swiggy.android.tejas.feature.voiceDirections.model.b bVar = new in.swiggy.android.tejas.feature.voiceDirections.model.b(str, 1);
                in.swiggy.android.tejas.feature.voiceDirections.repository.b bVar2 = this.b;
                strK.getClass();
                voiceDirectionsHandler$downloadVoiceDirections$1.f28089c = 1;
                objB = bVar2.b(strK, bVar, voiceDirectionsHandler$downloadVoiceDirections$1);
                if (objB == obj) {
                }
                return obj;
                cVar = (in.swiggy.android.tejas.feature.voiceDirections.model.c) objB;
            } catch (NetworkConnectionException e2) {
                LogInstrumentation.e("VoiceDirectionsHandler", "downloadVoiceDirections: ", e2);
                q();
                cVar = null;
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
                LogInstrumentation.e("VoiceDirectionsHandler", "downloadVoiceDirections: ", e4);
                q();
                cVar = null;
            }
            String url = cVar != null ? cVar.getUrl() : null;
            voiceDirectionsHandler$downloadVoiceDirections$1.f28089c = 2;
        } catch (NetworkConnectionException unused2) {
            q();
        } catch (CancellationException e5) {
            throw e5;
        } catch (Exception e6) {
            LogInstrumentation.e("VoiceDirectionsHandler", "Download Error: " + e6.getMessage());
            q();
        }
    }

    public final void d() {
        boolean zIsFile;
        try {
            String strF = f();
            strF.getClass();
            try {
                zIsFile = new File(strF).isFile();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("VoiceDirectionsUtils", e2.getCause());
                zIsFile = false;
            }
            if (zIsFile) {
                int iN = in.swiggy.android.accounts.utils.b.n(f());
                this.r = iN;
                q0 q0Var = this.v;
                String strE = e(iN);
                q0Var.getClass();
                q0Var.l(null, strE);
            }
        } catch (Exception e3) {
            g(e3);
        }
    }

    public final String f() {
        return (String) this.o.getF87262a();
    }

    public final void g(Exception exc) {
        LogInstrumentation.e("VoiceDirectionsHandler", "Type : " + exc.getClass().getSimpleName() + " Message : " + exc.getMessage());
        r(VoiceRecordingState.IDLE);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ContinuationImpl continuationImpl) throws Throwable {
        VoiceDirectionsHandler$launchTimerJobForPlayback$1 voiceDirectionsHandler$launchTimerJobForPlayback$1;
        if (continuationImpl instanceof VoiceDirectionsHandler$launchTimerJobForPlayback$1) {
            voiceDirectionsHandler$launchTimerJobForPlayback$1 = (VoiceDirectionsHandler$launchTimerJobForPlayback$1) continuationImpl;
            int i2 = voiceDirectionsHandler$launchTimerJobForPlayback$1.f28092d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$launchTimerJobForPlayback$1.f28092d = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$launchTimerJobForPlayback$1 = new VoiceDirectionsHandler$launchTimerJobForPlayback$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$launchTimerJobForPlayback$1 = new VoiceDirectionsHandler$launchTimerJobForPlayback$1(this, continuationImpl);
        }
        Object objD = voiceDirectionsHandler$launchTimerJobForPlayback$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$launchTimerJobForPlayback$1.f28092d;
        if (i3 == 0) {
            l.b(objD);
            if (this.n == null) {
                return Unit.f87273a;
            }
            g1 g1Var = this.x;
            if (g1Var != null) {
                g1Var.e(null);
            }
            z zVarR0 = this.f28120e.R0();
            VoiceDirectionsHandler$launchTimerJobForPlayback$2 voiceDirectionsHandler$launchTimerJobForPlayback$2 = new VoiceDirectionsHandler$launchTimerJobForPlayback$2(this, null);
            voiceDirectionsHandler$launchTimerJobForPlayback$1.f28090a = this;
            voiceDirectionsHandler$launchTimerJobForPlayback$1.f28092d = 1;
            objD = n.D(zVarR0, voiceDirectionsHandler$launchTimerJobForPlayback$2, voiceDirectionsHandler$launchTimerJobForPlayback$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = voiceDirectionsHandler$launchTimerJobForPlayback$1.f28090a;
            l.b(objD);
        }
        this.x = (g1) objD;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(ContinuationImpl continuationImpl) throws Throwable {
        VoiceDirectionsHandler$launchTimerJobForRecording$1 voiceDirectionsHandler$launchTimerJobForRecording$1;
        if (continuationImpl instanceof VoiceDirectionsHandler$launchTimerJobForRecording$1) {
            voiceDirectionsHandler$launchTimerJobForRecording$1 = (VoiceDirectionsHandler$launchTimerJobForRecording$1) continuationImpl;
            int i2 = voiceDirectionsHandler$launchTimerJobForRecording$1.f28097d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$launchTimerJobForRecording$1.f28097d = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$launchTimerJobForRecording$1 = new VoiceDirectionsHandler$launchTimerJobForRecording$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$launchTimerJobForRecording$1 = new VoiceDirectionsHandler$launchTimerJobForRecording$1(this, continuationImpl);
        }
        Object objD = voiceDirectionsHandler$launchTimerJobForRecording$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$launchTimerJobForRecording$1.f28097d;
        if (i3 == 0) {
            l.b(objD);
            if (this.f28128m == null) {
                return Unit.f87273a;
            }
            g1 g1Var = this.x;
            if (g1Var != null) {
                g1Var.e(null);
            }
            z zVarR0 = this.f28120e.R0();
            VoiceDirectionsHandler$launchTimerJobForRecording$2 voiceDirectionsHandler$launchTimerJobForRecording$2 = new VoiceDirectionsHandler$launchTimerJobForRecording$2(this, null);
            voiceDirectionsHandler$launchTimerJobForRecording$1.f28095a = this;
            voiceDirectionsHandler$launchTimerJobForRecording$1.f28097d = 1;
            objD = n.D(zVarR0, voiceDirectionsHandler$launchTimerJobForRecording$2, voiceDirectionsHandler$launchTimerJobForRecording$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = voiceDirectionsHandler$launchTimerJobForRecording$1.f28095a;
            l.b(objD);
        }
        this.x = (g1) objD;
        return Unit.f87273a;
    }

    public final void j() {
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, "00:00");
        g1 g1Var = this.x;
        if (g1Var != null) {
            g1Var.e(null);
        }
        MediaPlayer mediaPlayer = this.n;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaRecorder mediaRecorder = this.f28128m;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
    }

    public final void k() throws IOException {
        try {
            MediaPlayer mediaPlayer = this.n;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.n;
            if (mediaPlayer2 != null) {
                mediaPlayer2.reset();
            }
        } catch (Exception e2) {
            LogInstrumentation.e("VoiceDirectionsHandler", "setupMediaPlayer: " + e2.getMessage());
        }
        MediaPlayer mediaPlayer3 = this.n;
        if (mediaPlayer3 != null) {
            mediaPlayer3.release();
        }
        MediaPlayer mediaPlayer4 = new MediaPlayer();
        mediaPlayer4.setDataSource(f());
        mediaPlayer4.prepare();
        mediaPlayer4.setOnCompletionListener(new h(this, 2));
        this.n = mediaPlayer4;
        int duration = mediaPlayer4.getDuration() / 1000;
        this.r = duration;
        String strE = e(duration);
        q0 q0Var = this.v;
        q0Var.getClass();
        q0Var.l(null, strE);
    }

    public final void l() {
        try {
            MediaRecorder mediaRecorder = this.f28128m;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
            }
            MediaRecorder mediaRecorder2 = this.f28128m;
            if (mediaRecorder2 != null) {
                mediaRecorder2.reset();
            }
        } catch (Exception e2) {
            LogInstrumentation.e("VoiceDirectionsHandler", "setupMediaRecorder: " + e2.getMessage());
        }
        MediaRecorder mediaRecorder3 = this.f28128m;
        if (mediaRecorder3 != null) {
            mediaRecorder3.release();
        }
        MediaRecorder mediaRecorderB = Build.VERSION.SDK_INT >= 31 ? androidx.core.graphics.f.b(this.f28117a) : new MediaRecorder();
        this.f28128m = mediaRecorderB;
        mediaRecorderB.setAudioSource(0);
        mediaRecorderB.setOutputFormat(2);
        mediaRecorderB.setAudioEncoder(3);
        mediaRecorderB.setMaxDuration(this.f28123h);
        mediaRecorderB.setOutputFile(f());
        mediaRecorderB.setOnErrorListener(new c(this, 0));
        mediaRecorderB.setOnInfoListener(new d(this, 0));
    }

    public final Object m(String str, kotlin.coroutines.d dVar) {
        int i2 = in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp;
        k kVar = this.f28119d;
        Drawable drawableMutate = kVar.f(i2).mutate();
        drawableMutate.getClass();
        drawableMutate.setTint(kVar.a(g.errorRed1));
        Object objEmit = this.p.emit(new in.swiggy.address.formV2.data.b(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableMutate, new com.swiggy.sand.badges.v1.a(13)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 2500L, false, (in.swiggy.android.dls.a) null, 84), AddressFromAnalyticsActions.VOICE_NOTE_ERROR_SNEAK), dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objEmit != coroutineSingletons) {
            objEmit = Unit.f87273a;
        }
        return objEmit == coroutineSingletons ? objEmit : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(ContinuationImpl continuationImpl) {
        VoiceDirectionsHandler$startPlayback$1 voiceDirectionsHandler$startPlayback$1;
        if (continuationImpl instanceof VoiceDirectionsHandler$startPlayback$1) {
            voiceDirectionsHandler$startPlayback$1 = (VoiceDirectionsHandler$startPlayback$1) continuationImpl;
            int i2 = voiceDirectionsHandler$startPlayback$1.f28107c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$startPlayback$1.f28107c = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$startPlayback$1 = new VoiceDirectionsHandler$startPlayback$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$startPlayback$1 = new VoiceDirectionsHandler$startPlayback$1(this, continuationImpl);
        }
        Object obj = voiceDirectionsHandler$startPlayback$1.f28106a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$startPlayback$1.f28107c;
        try {
            if (i3 == 0) {
                l.b(obj);
                MediaPlayer mediaPlayer = this.n;
                if (mediaPlayer != null) {
                    mediaPlayer.start();
                }
                r(VoiceRecordingState.PLAYING);
                voiceDirectionsHandler$startPlayback$1.f28107c = 1;
                if (h(voiceDirectionsHandler$startPlayback$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            g(e3);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e A[Catch: Exception -> 0x002a, CancellationException -> 0x0093, TryCatch #2 {CancellationException -> 0x0093, Exception -> 0x002a, blocks: (B:12:0x0026, B:28:0x0057, B:30:0x005e, B:31:0x0061, B:33:0x0065, B:34:0x0068), top: B:42:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065 A[Catch: Exception -> 0x002a, CancellationException -> 0x0093, TryCatch #2 {CancellationException -> 0x0093, Exception -> 0x002a, blocks: (B:12:0x0026, B:28:0x0057, B:30:0x005e, B:31:0x0061, B:33:0x0065, B:34:0x0068), top: B:42:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r6 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if (i(r0) == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(ContinuationImpl continuationImpl) {
        VoiceDirectionsHandler$startRecording$1 voiceDirectionsHandler$startRecording$1;
        MediaRecorder mediaRecorder;
        MediaRecorder mediaRecorder2;
        if (continuationImpl instanceof VoiceDirectionsHandler$startRecording$1) {
            voiceDirectionsHandler$startRecording$1 = (VoiceDirectionsHandler$startRecording$1) continuationImpl;
            int i2 = voiceDirectionsHandler$startRecording$1.f28109c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$startRecording$1.f28109c = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$startRecording$1 = new VoiceDirectionsHandler$startRecording$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$startRecording$1 = new VoiceDirectionsHandler$startRecording$1(this, continuationImpl);
        }
        Object objB = voiceDirectionsHandler$startRecording$1.f28108a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$startRecording$1.f28109c;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    l.b(objB);
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(objB);
                }
                return Unit.f87273a;
            }
            l.b(objB);
            r(VoiceRecordingState.IDLE);
            if (this.f28126k == null) {
                voiceDirectionsHandler$startRecording$1.f28109c = 1;
                objB = b(voiceDirectionsHandler$startRecording$1);
            } else {
                l();
                mediaRecorder = this.f28128m;
                if (mediaRecorder != null) {
                    mediaRecorder.prepare();
                }
                mediaRecorder2 = this.f28128m;
                if (mediaRecorder2 != null) {
                    mediaRecorder2.start();
                }
                r(VoiceRecordingState.RECORDING);
                voiceDirectionsHandler$startRecording$1.f28109c = 2;
            }
            return obj;
            if (!((Boolean) objB).booleanValue()) {
                return Unit.f87273a;
            }
            l();
            mediaRecorder = this.f28128m;
            if (mediaRecorder != null) {
                mediaRecorder.prepare();
            }
            mediaRecorder2 = this.f28128m;
            if (mediaRecorder2 != null) {
                mediaRecorder2.start();
            }
            r(VoiceRecordingState.RECORDING);
            voiceDirectionsHandler$startRecording$1.f28109c = 2;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            LogInstrumentation.e("VoiceDirectionsHandler", "Start Recording Error: " + e3.getMessage());
            g(e3);
        }
    }

    public final void p() {
        try {
            g1 g1Var = this.x;
            if (g1Var != null) {
                g1Var.e(null);
            }
            MediaRecorder mediaRecorder = this.f28128m;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
            }
            MediaRecorder mediaRecorder2 = this.f28128m;
            if (mediaRecorder2 != null) {
                mediaRecorder2.reset();
            }
            MediaRecorder mediaRecorder3 = this.f28128m;
            if (mediaRecorder3 != null) {
                mediaRecorder3.release();
            }
            this.f28128m = null;
            k();
            r(VoiceRecordingState.RECORDED);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            LogInstrumentation.e("VoiceDirectionsHandler", "Stop Recording Error: " + e3.getMessage());
            g(e3);
        }
    }

    public final void q() {
        if (this.f28127l <= 1) {
            r(VoiceRecordingState.DOWNLOAD_FAILED);
        } else {
            r(VoiceRecordingState.RETRY_FAILED);
        }
    }

    public final void r(VoiceRecordingState voiceRecordingState) {
        this.s.k(voiceRecordingState);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(ContinuationImpl continuationImpl) throws Exception {
        VoiceDirectionsHandler$uploadVoiceDirection$1 voiceDirectionsHandler$uploadVoiceDirection$1;
        in.swiggy.android.tejas.feature.voiceDirections.model.d dVar;
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields;
        in.swiggy.android.tejas.feature.voiceDirections.model.a fields2;
        if (continuationImpl instanceof VoiceDirectionsHandler$uploadVoiceDirection$1) {
            voiceDirectionsHandler$uploadVoiceDirection$1 = (VoiceDirectionsHandler$uploadVoiceDirection$1) continuationImpl;
            int i2 = voiceDirectionsHandler$uploadVoiceDirection$1.f28112d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voiceDirectionsHandler$uploadVoiceDirection$1.f28112d = i2 - Integer.MIN_VALUE;
            } else {
                voiceDirectionsHandler$uploadVoiceDirection$1 = new VoiceDirectionsHandler$uploadVoiceDirection$1(this, continuationImpl);
            }
        } else {
            voiceDirectionsHandler$uploadVoiceDirection$1 = new VoiceDirectionsHandler$uploadVoiceDirection$1(this, continuationImpl);
        }
        Object obj = voiceDirectionsHandler$uploadVoiceDirection$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voiceDirectionsHandler$uploadVoiceDirection$1.f28112d;
        String key = null;
        if (i3 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.feature.voiceDirections.model.d dVar2 = this.f28126k;
            if (dVar2 == null) {
                return null;
            }
            File file = new File(f());
            MultipartBody.Part partCreateFormData = MultipartBody.Part.INSTANCE.createFormData("file", file.getName(), RequestBody.INSTANCE.create(MediaType.INSTANCE.parse("audio/mpeg"), file));
            voiceDirectionsHandler$uploadVoiceDirection$1.f28110a = dVar2;
            voiceDirectionsHandler$uploadVoiceDirection$1.f28112d = 1;
            Object objD = this.b.d(dVar2, partCreateFormData, voiceDirectionsHandler$uploadVoiceDirection$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objD;
            dVar = dVar2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dVar = voiceDirectionsHandler$uploadVoiceDirection$1.f28110a;
            l.b(obj);
        }
        Response response = (Response) obj;
        if (response.code() != 204) {
            String strMessage = response.message();
            if (strMessage.length() == 0) {
                strMessage = "Error Uploading Audio";
            }
            throw new Exception(strMessage);
        }
        String bucket = (dVar == null || (fields2 = dVar.getFields()) == null) ? null : fields2.getBucket();
        String str = File.separator;
        if (dVar != null && (fields = dVar.getFields()) != null) {
            key = fields.getKey();
        }
        return w.n("s3://", bucket, str, key);
    }
}
