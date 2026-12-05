package in.swiggy.android.mvvm.viewmodels.address;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;
import java.io.File;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.view.a {
    public static final /* synthetic */ int p0 = 0;
    public final ObservableFloat A;
    public final ObservableInt B;
    public MediaPlayer C;
    public MediaRecorder D;
    public final Lazy E;
    public int F;
    public boolean G;
    public in.swiggy.android.tejas.feature.voiceDirections.model.d H;
    public Timer I;
    public Timer J;
    public boolean K;
    public final ObservableField L;
    public final Lazy M;
    public final Lazy N;
    public boolean O;
    public boolean P;
    public final String Q;
    public boolean R;
    public boolean S;
    public in.swiggy.android.tejas.feature.voiceDirections.useCase.a T;
    public in.swiggy.android.analytics.interfaces.a U;
    public in.swiggy.android.repositories.interfaces.a V;
    public SharedPreferences W;
    public in.swiggy.android.analytics.newrelic.b X;
    public in.swiggy.android.controllerservices.impl.b Y;
    public final MutableLiveData Z;
    public final MutableLiveData c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final VoiceDirectionsBaseAnalyticsData f58054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f58056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f58058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AppType f58059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function2 f58060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f58061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f58062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f58063m;
    public final String n;
    public final BusinessLine o;
    public final ObservableBoolean p;
    public final int q;
    public final String r;
    public final VoiceDirectionsDetailAnalyticsData s;
    public final ObservableField t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final k z;

    public k(VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData, in.swiggy.android.mvvm.services.k kVar, String str, String str2, AppType appType, e eVar, f fVar, f fVar2, boolean z) {
        BusinessLine businessLine = BusinessLine.Food;
        voiceDirectionsBaseAnalyticsData.getClass();
        kVar.getClass();
        appType.getClass();
        eVar.getClass();
        fVar.getClass();
        fVar2.getClass();
        businessLine.getClass();
        this.f58054d = voiceDirectionsBaseAnalyticsData;
        this.f58055e = true;
        this.f58056f = kVar;
        this.f58057g = str;
        this.f58058h = str2;
        this.f58059i = appType;
        this.f58060j = eVar;
        this.f58061k = fVar;
        this.f58062l = fVar2;
        this.f58063m = z;
        this.n = "";
        this.o = businessLine;
        int i2 = 0;
        this.p = new ObservableBoolean(false);
        this.q = 60000;
        this.r = "voice.mp4";
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = new VoiceDirectionsDetailAnalyticsData(i2);
        voiceDirectionsDetailAnalyticsData.enableVoiceDirections = voiceDirectionsBaseAnalyticsData.enableVoiceDirections;
        voiceDirectionsDetailAnalyticsData.voiceNoteUri = voiceDirectionsBaseAnalyticsData.voiceNoteUri;
        voiceDirectionsDetailAnalyticsData.widgetSource = voiceDirectionsBaseAnalyticsData.widgetSource;
        voiceDirectionsDetailAnalyticsData.textNote = voiceDirectionsBaseAnalyticsData.textNote;
        voiceDirectionsDetailAnalyticsData.addressId = voiceDirectionsBaseAnalyticsData.addressId;
        voiceDirectionsDetailAnalyticsData.orderId = voiceDirectionsBaseAnalyticsData.orderId;
        voiceDirectionsDetailAnalyticsData.cartId = voiceDirectionsBaseAnalyticsData.cartId;
        this.s = voiceDirectionsDetailAnalyticsData;
        this.t = new ObservableField(VoiceDirectionsUIState.RECORD_AUDIO);
        this.u = new ObservableBoolean(false);
        this.v = new ObservableBoolean(true);
        this.w = new ObservableField();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = this;
        this.A = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.B = new ObservableInt(0);
        this.E = LazyKt.lazy(new i(this, i2));
        this.K = true;
        this.L = new ObservableField();
        this.M = LazyKt.lazy(new i(this, 1));
        this.N = LazyKt.lazy(new i(this, 2));
        this.P = true;
        this.Q = "";
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.Z = mutableLiveData;
        this.c0 = mutableLiveData;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.f58063m = false;
        VoiceDirectionsUIState voiceDirectionsUIState = (VoiceDirectionsUIState) this.t.b;
        if (Intrinsics.e(voiceDirectionsUIState != null ? Boolean.valueOf(voiceDirectionsUIState.equals(VoiceDirectionsUIState.PLAYING_AUDIO)) : null, Boolean.TRUE)) {
            X3();
        }
        if (this.R) {
            c4();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        if (V3().a()) {
            W3();
        }
    }

    public final void R3() {
        String strValueOf = String.valueOf(V3().a());
        VoiceDirectionsDetailAnalyticsData.Companion bVar = VoiceDirectionsDetailAnalyticsData.INSTANCE;
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = this.s;
        voiceDirectionsDetailAnalyticsData.g(strValueOf, null, null);
        in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
        String str = this.f58057g;
        String str2 = this.n;
        in.swiggy.android.utils.c.k(str, voiceDirectionsDetailAnalyticsData, str2, aVarT3);
        if (V3().a()) {
            Z3();
            b4();
            return;
        }
        if (!this.K) {
            in.swiggy.android.controllerservices.impl.b bVarV3 = V3();
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            FragmentActivity fragmentActivity = bVarV3.f39082a;
            intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, fragmentActivity.getApplicationContext().getPackageName(), null));
            fragmentActivity.startActivity(intent);
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVarT4 = T3();
        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = this.f58054d;
        voiceDirectionsBaseAnalyticsData.getClass();
        r rVar = t.f32023a;
        rVar.getClass();
        String strD = rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData);
        aVarT4.a(str2.equals("dash") ? aVarT4.i("microphone-access-permission", "Tap to Record a Voice Direction", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash")) : aVarT4.i("microphone-access-permission", "Tap to Record a Voice Direction", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food")));
        this.Z.setValue(Boolean.TRUE);
    }

    public final String S3() {
        return (String) this.E.getF87262a();
    }

    public final in.swiggy.android.analytics.interfaces.a T3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.U;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final MutableLiveData U3() {
        return this.c0;
    }

    public final in.swiggy.android.controllerservices.impl.b V3() {
        in.swiggy.android.controllerservices.impl.b bVar = this.Y;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("voiceDirectionsControllerService");
        throw null;
    }

    public final void W3() {
        this.u.f(false);
        this.v.f(false);
    }

    public final void X3() {
        MediaPlayer mediaPlayer = this.C;
        String strU = in.swiggy.android.accounts.utils.b.u(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : 0L);
        String strValueOf = String.valueOf(in.swiggy.android.accounts.utils.b.n(S3()));
        String str = !this.P ? "downloaded" : "recorded";
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = this.s;
        voiceDirectionsDetailAnalyticsData.getClass();
        strValueOf.getClass();
        voiceDirectionsDetailAnalyticsData.durationAtPause = strU;
        voiceDirectionsDetailAnalyticsData.typeOfPlayback = str;
        voiceDirectionsDetailAnalyticsData.recordingDuration = strValueOf;
        voiceDirectionsDetailAnalyticsData.playBackStage = null;
        voiceDirectionsDetailAnalyticsData.playbackStageDuration = null;
        voiceDirectionsDetailAnalyticsData.playBackErrorReason = null;
        voiceDirectionsDetailAnalyticsData.textNoteUpdateFlag = null;
        voiceDirectionsDetailAnalyticsData.modeOfComplete = null;
        voiceDirectionsDetailAnalyticsData.micPermissionEnabled = null;
        voiceDirectionsDetailAnalyticsData.voiceRecordingStarted = null;
        voiceDirectionsDetailAnalyticsData.recordingErrorReason = null;
        voiceDirectionsDetailAnalyticsData.typeOfDelete = null;
        voiceDirectionsDetailAnalyticsData.voiceNoteDuration = null;
        voiceDirectionsDetailAnalyticsData.voiceNoteCreateSource = null;
        voiceDirectionsDetailAnalyticsData.voiceNoteUpdateFlag = null;
        voiceDirectionsDetailAnalyticsData.textNoteCreateSource = null;
        voiceDirectionsDetailAnalyticsData.landing_source = null;
        in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
        String str2 = this.f58057g;
        str2.getClass();
        String str3 = this.n;
        str3.getClass();
        r rVar = t.f32023a;
        rVar.getClass();
        in.swiggy.android.utils.c.e(str2, "Pause playing voice instruction", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str3, aVarT3);
        Timer timer = this.I;
        if (timer != null) {
            timer.cancel();
        }
        this.G = true;
        MediaPlayer mediaPlayer2 = this.C;
        if (mediaPlayer2 != null) {
            mediaPlayer2.pause();
        }
        this.t.f(VoiceDirectionsUIState.PLAY_AUDIO);
    }

    public final void Y3() {
        String str;
        String str2;
        in.swiggy.android.analytics.gtm.c cVarI;
        in.swiggy.android.mvvm.services.k kVar = this.f58056f;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = "recorded";
        String str3 = "beginning";
        String strU = "00";
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.f87429a = String.valueOf(in.swiggy.android.accounts.utils.b.n(S3()));
        if (this.P) {
            ref$ObjectRef2.f87429a = String.valueOf(this.F);
        }
        if (!this.P) {
            ref$ObjectRef.f87429a = "downloaded";
        }
        boolean z = this.G;
        ObservableField observableField = this.t;
        String string = this.Q;
        if (z) {
            this.G = false;
            MediaPlayer mediaPlayer = this.C;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            MediaPlayer mediaPlayer2 = this.C;
            strU = in.swiggy.android.accounts.utils.b.u(mediaPlayer2 != null ? mediaPlayer2.getCurrentPosition() : 0L);
            Timer timer = new Timer();
            this.I = timer;
            timer.scheduleAtFixedRate(new j(this, 2), 0L, 499L);
            observableField.f(VoiceDirectionsUIState.PLAYING_AUDIO);
            str3 = "resume";
        } else {
            try {
                W3();
                this.L.f(Integer.valueOf(kVar.a(in.swiggy.android.commonapp.e.audio_wave_unselected)));
                MediaPlayer mediaPlayer3 = new MediaPlayer();
                mediaPlayer3.setDataSource(S3());
                mediaPlayer3.prepare();
                mediaPlayer3.start();
                mediaPlayer3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: in.swiggy.android.mvvm.viewmodels.address.h
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer4) {
                        k kVar2 = this.f58050a;
                        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVar2.s;
                        String str4 = (String) ref$ObjectRef.f87429a;
                        String str5 = (String) ref$ObjectRef2.f87429a;
                        voiceDirectionsDetailAnalyticsData.getClass();
                        str4.getClass();
                        str5.getClass();
                        voiceDirectionsDetailAnalyticsData.typeOfPlayback = str4;
                        voiceDirectionsDetailAnalyticsData.recordingDuration = str5;
                        voiceDirectionsDetailAnalyticsData.durationAtPause = null;
                        voiceDirectionsDetailAnalyticsData.playBackStage = null;
                        voiceDirectionsDetailAnalyticsData.playbackStageDuration = null;
                        voiceDirectionsDetailAnalyticsData.playBackErrorReason = null;
                        voiceDirectionsDetailAnalyticsData.textNoteUpdateFlag = null;
                        voiceDirectionsDetailAnalyticsData.modeOfComplete = null;
                        voiceDirectionsDetailAnalyticsData.micPermissionEnabled = null;
                        voiceDirectionsDetailAnalyticsData.voiceRecordingStarted = null;
                        voiceDirectionsDetailAnalyticsData.recordingErrorReason = null;
                        voiceDirectionsDetailAnalyticsData.typeOfDelete = null;
                        voiceDirectionsDetailAnalyticsData.voiceNoteDuration = null;
                        voiceDirectionsDetailAnalyticsData.voiceNoteCreateSource = null;
                        voiceDirectionsDetailAnalyticsData.voiceNoteUpdateFlag = null;
                        voiceDirectionsDetailAnalyticsData.textNoteCreateSource = null;
                        voiceDirectionsDetailAnalyticsData.landing_source = null;
                        String str6 = kVar2.f58057g;
                        String str7 = kVar2.n;
                        in.swiggy.android.analytics.interfaces.a aVarT3 = kVar2.T3();
                        str6.getClass();
                        voiceDirectionsDetailAnalyticsData.getClass();
                        str7.getClass();
                        r rVar = t.f32023a;
                        rVar.getClass();
                        String strD = rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData);
                        aVarT3.a(str7.equals("dash") ? aVarT3.i(str6, "Voice direction playback complete", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash")) : aVarT3.i(str6, "Voice direction playback complete", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food")));
                        kVar2.t.f(VoiceDirectionsUIState.PLAY_AUDIO);
                        Timer timer2 = kVar2.I;
                        if (timer2 != null) {
                            timer2.cancel();
                        }
                    }
                });
                this.C = mediaPlayer3;
                File file = new File(S3());
                if (file.isFile()) {
                    this.y.f(in.swiggy.android.accounts.utils.b.k(file));
                }
                this.A.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ObservableInt observableInt = this.B;
                MediaPlayer mediaPlayer4 = this.C;
                observableInt.f(mediaPlayer4 != null ? mediaPlayer4.getDuration() : 0);
                Timer timer2 = new Timer();
                this.I = timer2;
                timer2.scheduleAtFixedRate(new j(this, 2), 0L, 499L);
                observableField.f(VoiceDirectionsUIState.PLAYING_AUDIO);
            } catch (Exception e2) {
                w.l("k", e2.getCause());
                string = kVar.getString(m.string_error_playing_audio);
                observableField.f(VoiceDirectionsUIState.PLAY_AUDIO);
                String string2 = kVar.getString(m.string_error_playing_audio);
                this.u.f(true);
                if (string2 == null) {
                    string2 = kVar.getString(m.string_error_playing_audio);
                }
                this.w.f(string2);
                this.v.f(false);
            }
        }
        String str4 = str3;
        String str5 = strU;
        String str6 = string;
        boolean z2 = this.f58063m;
        String str7 = this.n;
        String str8 = this.f58057g;
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = this.s;
        if (z2) {
            String str9 = (String) ref$ObjectRef.f87429a;
            String str10 = (String) ref$ObjectRef2.f87429a;
            voiceDirectionsDetailAnalyticsData.getClass();
            str9.getClass();
            str6.getClass();
            str10.getClass();
            voiceDirectionsDetailAnalyticsData.typeOfPlayback = str9;
            voiceDirectionsDetailAnalyticsData.playBackStage = str4;
            voiceDirectionsDetailAnalyticsData.playbackStageDuration = str5;
            voiceDirectionsDetailAnalyticsData.playBackErrorReason = str6;
            voiceDirectionsDetailAnalyticsData.recordingDuration = str10;
            voiceDirectionsDetailAnalyticsData.modeOfComplete = null;
            voiceDirectionsDetailAnalyticsData.micPermissionEnabled = null;
            voiceDirectionsDetailAnalyticsData.voiceRecordingStarted = null;
            voiceDirectionsDetailAnalyticsData.recordingErrorReason = null;
            voiceDirectionsDetailAnalyticsData.durationAtPause = null;
            voiceDirectionsDetailAnalyticsData.typeOfDelete = null;
            voiceDirectionsDetailAnalyticsData.voiceNoteDuration = null;
            voiceDirectionsDetailAnalyticsData.voiceNoteCreateSource = null;
            voiceDirectionsDetailAnalyticsData.voiceNoteUpdateFlag = null;
            voiceDirectionsDetailAnalyticsData.textNoteCreateSource = null;
            voiceDirectionsDetailAnalyticsData.textNoteUpdateFlag = null;
            voiceDirectionsDetailAnalyticsData.landing_source = null;
            voiceDirectionsDetailAnalyticsData.is_autoplay = "true";
            in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
            str8.getClass();
            str7.getClass();
            r rVar = t.f32023a;
            rVar.getClass();
            String strD = rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData);
            if (str7.equals("dash")) {
                str2 = str8;
                cVarI = aVarT3.i(str2, "impression-voice-instruction-autoplay", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash"));
            } else {
                str2 = str8;
                cVarI = aVarT3.i(str2, "impression-voice-instruction-autoplay", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food"));
            }
            str = str2;
            aVarT3.a(cVarI);
        } else {
            str = str8;
        }
        this.s.b((String) ref$ObjectRef.f87429a, str4, str5, str6, (String) ref$ObjectRef2.f87429a);
        in.swiggy.android.utils.c.g(str, "Play voice instruction", voiceDirectionsDetailAnalyticsData, str7, T3());
    }

    public final void Z3() {
        try {
            W3();
            MediaRecorder mediaRecorder = new MediaRecorder();
            mediaRecorder.setAudioSource(0);
            mediaRecorder.setOutputFormat(2);
            mediaRecorder.setAudioEncoder(3);
            mediaRecorder.setMaxDuration(this.q);
            mediaRecorder.setOutputFile(S3());
            mediaRecorder.setOnErrorListener(new in.swiggy.address.formV2.statemanagers.voiceDirections.c(this, 1));
            mediaRecorder.setOnInfoListener(new in.swiggy.address.formV2.statemanagers.voiceDirections.d(this, 1));
            this.D = mediaRecorder;
        } catch (Exception e2) {
            w.l("k", e2.getCause());
            a4();
        }
    }

    public final void a4() {
        this.u.f(true);
        this.v.f(false);
        this.w.f(this.f58056f.getString(m.string_error_recording_audio));
    }

    public final void b4() {
        int i2;
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = this.s;
        Function1 function1 = this.f58061k;
        W3();
        AppType appType = this.f58059i;
        appType.getClass();
        BusinessLine businessLine = this.o;
        businessLine.getClass();
        if (com.bumptech.glide.d.c0(appType) || businessLine == BusinessLine.Instamart) {
            i2 = in.swiggy.android.dls.g.brightBlue;
        } else {
            i2 = com.bumptech.glide.d.h0(appType) ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonapp.e.audio_wave_selected;
        }
        this.L.f(Integer.valueOf(this.f58056f.a(i2)));
        if (this.H == null) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new VoiceDirectionsViewModel$getS3UrlForFileUploadFromServer$1(this, null), 3);
        }
        try {
            MediaRecorder mediaRecorder = this.D;
            if (mediaRecorder != null) {
                mediaRecorder.prepare();
            }
            MediaRecorder mediaRecorder2 = this.D;
            if (mediaRecorder2 != null) {
                mediaRecorder2.start();
            }
            this.R = true;
            this.t.f(VoiceDirectionsUIState.RECORDING_AUDIO);
            String strValueOf = String.valueOf(V3().a());
            VoiceDirectionsDetailAnalyticsData.Companion bVar = VoiceDirectionsDetailAnalyticsData.INSTANCE;
            voiceDirectionsDetailAnalyticsData.g(strValueOf, "True", null);
            in.swiggy.android.utils.c.k(this.f58057g, voiceDirectionsDetailAnalyticsData, this.n, T3());
            function1.invoke(Boolean.TRUE);
        } catch (Exception e2) {
            w.l("k", e2.getCause());
            a4();
            function1.invoke(Boolean.FALSE);
        }
        this.I = new Timer();
        this.J = new Timer();
        Timer timer = this.I;
        if (timer != null) {
            timer.scheduleAtFixedRate(new j(this, 0), 0L, 490L);
        }
        Timer timer2 = this.J;
        if (timer2 != null) {
            timer2.scheduleAtFixedRate(new j(this, 1), 0L, 1000L);
        }
    }

    public final void c4() {
        ObservableField observableField = this.t;
        try {
            this.R = false;
            this.P = true;
            int i2 = this.F - 1;
            this.F = i2;
            boolean z = this.O;
            String str = this.n;
            String str2 = this.f58057g;
            VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = this.s;
            if (z) {
                voiceDirectionsDetailAnalyticsData.c(String.valueOf(i2), "auto_stop");
                in.swiggy.android.utils.c.i(str2, voiceDirectionsDetailAnalyticsData, str, T3());
            } else {
                voiceDirectionsDetailAnalyticsData.c(String.valueOf(i2), "user_driven");
                in.swiggy.android.utils.c.i(str2, voiceDirectionsDetailAnalyticsData, str, T3());
                voiceDirectionsDetailAnalyticsData.f(String.valueOf(this.F));
                in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
                r rVar = t.f32023a;
                rVar.getClass();
                in.swiggy.android.utils.c.e(str2, "Stop recording voice", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str, aVarT3);
            }
            this.O = false;
            Timer timer = this.I;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.J;
            if (timer2 != null) {
                timer2.cancel();
            }
            MediaRecorder mediaRecorder = this.D;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
                mediaRecorder.release();
            }
            this.D = null;
            observableField.f(VoiceDirectionsUIState.PLAY_AUDIO);
        } catch (Exception e2) {
            w.l("k", e2.getCause());
            observableField.f(VoiceDirectionsUIState.PLAY_AUDIO);
        }
        this.f58061k.invoke(Boolean.FALSE);
        this.D = null;
        in.swiggy.android.tejas.feature.voiceDirections.model.d dVar = this.H;
        if (dVar != null) {
            String strS3 = S3();
            strS3.getClass();
            this.f58062l.invoke(Boolean.TRUE);
            this.S = true;
            File file = new File(strS3);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new VoiceDirectionsViewModel$uploadFileOnS3Server$1(this, dVar, MultipartBody.Part.INSTANCE.createFormData("file", file.getName(), RequestBody.INSTANCE.create(MediaType.INSTANCE.parse("audio/mpeg"), file)), null), 3);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.analytics.interfaces.a aVarT3 = T3();
        String str = this.f58057g;
        str.getClass();
        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = this.f58054d;
        voiceDirectionsBaseAnalyticsData.getClass();
        String str2 = this.n;
        str2.getClass();
        r rVar = t.f32023a;
        rVar.getClass();
        String strD = rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData);
        aVarT3.a(str2.equals("dash") ? aVarT3.i(str, "Voice direction widget", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash")) : aVarT3.i(str, "Voice direction widget", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food")));
        SharedPreferences sharedPreferences = this.W;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("new_ma_voice_directions_icon_visiblity", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        boolean zO = com.facebook.appevents.j.O(string, false);
        SharedPreferences sharedPreferences2 = this.W;
        if (sharedPreferences2 == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        int iIntValue = Integer.valueOf(sharedPreferences2.getInt("new_ma_voice_directions_icon_visiblity_limit", 0)).intValue();
        boolean z = (str.equals("edit-address") || str.equals("add-address")) && iIntValue < 4;
        boolean z2 = this.f58055e;
        if (z2 && zO && z) {
            this.p.f(true);
            SharedPreferences sharedPreferences3 = this.W;
            if (sharedPreferences3 == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            sharedPreferences3.edit().putInt("new_ma_voice_directions_icon_visiblity_limit", iIntValue + 1).apply();
        }
        if (z2) {
            ObservableField observableField = this.t;
            String str3 = this.f58058h;
            if (str3 == null || str3.length() == 0) {
                observableField.f(VoiceDirectionsUIState.RECORD_AUDIO);
                n.w(ViewModelKt.getViewModelScope(this), null, null, new VoiceDirectionsViewModel$getS3UrlForFileUploadFromServer$1(this, null), 3);
                return;
            }
            this.P = false;
            new File(S3()).delete();
            observableField.f(VoiceDirectionsUIState.DOWNLOADING_AUDIO);
            if (this.T != null) {
                n.w(ViewModelKt.getViewModelScope(this), null, null, new VoiceDirectionsViewModel$getS3UrlForFileDownloadFromServer$1(this, str3, null), 3);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        in.swiggy.android.controllerservices.impl.b bVarV3 = V3();
        bVarV3.f39083c.dispose();
        bVarV3.f39082a.unregisterReceiver(bVarV3.f39085e);
    }
}
