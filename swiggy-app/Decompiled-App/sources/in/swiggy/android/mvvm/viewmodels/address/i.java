package in.swiggy.android.mvvm.viewmodels.address;

import android.media.MediaPlayer;
import defpackage.w;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;
import java.io.File;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58052a;
    public final /* synthetic */ k b;

    public /* synthetic */ i(k kVar, int i2) {
        this.f58052a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String absolutePath;
        int i2;
        int i3;
        MediaPlayer mediaPlayer;
        int i4 = this.f58052a;
        String str = "";
        k kVar = this.b;
        switch (i4) {
            case 0:
                File externalFilesDir = kVar.V3().f39082a.getExternalFilesDir("/File");
                if (externalFilesDir != null && (absolutePath = externalFilesDir.getAbsolutePath()) != null) {
                    str = absolutePath;
                }
                return w.m(str, File.separator, kVar.r);
            case 1:
                in.swiggy.android.mvvm.services.k kVar2 = kVar.f58056f;
                AppType appType = kVar.f58059i;
                BusinessLine businessLine = kVar.o;
                appType.getClass();
                businessLine.getClass();
                if (com.bumptech.glide.d.c0(appType) || businessLine == BusinessLine.Instamart) {
                    i2 = in.swiggy.android.dls.g.brightBlue;
                } else {
                    i2 = com.bumptech.glide.d.h0(appType) ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonapp.e.audio_wave_selected;
                }
                return Integer.valueOf(kVar2.a(i2));
            case 2:
                in.swiggy.android.mvvm.services.k kVar3 = kVar.f58056f;
                AppType appType2 = kVar.f58059i;
                BusinessLine businessLine2 = kVar.o;
                appType2.getClass();
                businessLine2.getClass();
                if (com.bumptech.glide.d.c0(appType2) || businessLine2 == BusinessLine.Instamart) {
                    i3 = in.swiggy.android.dls.g.brightBlue;
                } else {
                    i3 = com.bumptech.glide.d.h0(appType2) ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.commonapp.e.audio_wave_selected;
                }
                return Integer.valueOf(kVar3.a(i3));
            case 3:
                MediaPlayer mediaPlayer2 = kVar.C;
                if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = kVar.C) != null) {
                    mediaPlayer.stop();
                }
                kVar.t.f(VoiceDirectionsUIState.RECORD_AUDIO);
                kVar.F = 0;
                kVar.x.f("00");
                Timer timer = kVar.I;
                if (timer != null) {
                    timer.cancel();
                }
                Timer timer2 = kVar.J;
                if (timer2 != null) {
                    timer2.cancel();
                }
                kVar.f58060j.invoke("", Boolean.valueOf(!kVar.P));
                kVar.W3();
                VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVar.s;
                String str2 = kVar.n;
                in.swiggy.android.analytics.interfaces.a aVarT3 = kVar.T3();
                voiceDirectionsDetailAnalyticsData.getClass();
                str2.getClass();
                m.t();
                r rVar = t.f32023a;
                rVar.getClass();
                in.swiggy.android.utils.c.e("nudge-delete-voice-instruction", "Delete", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str2, aVarT3);
                kVar.H = null;
                kVar.P = true;
                kVar.S = true;
                return Unit.f87273a;
            default:
                VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData2 = kVar.s;
                String str3 = kVar.n;
                in.swiggy.android.analytics.interfaces.a aVarT4 = kVar.T3();
                voiceDirectionsDetailAnalyticsData2.getClass();
                str3.getClass();
                r rVar2 = t.f32023a;
                rVar2.getClass();
                in.swiggy.android.utils.c.e("nudge-delete-voice-instruction", "Cancel", rVar2.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData2), str3, aVarT4);
                return Unit.f87273a;
        }
    }
}
