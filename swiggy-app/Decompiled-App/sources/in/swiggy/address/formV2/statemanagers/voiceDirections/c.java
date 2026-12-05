package in.swiggy.address.formV2.statemanagers.voiceDirections;

import android.media.MediaRecorder;
import defpackage.w;
import in.swiggy.android.mvvm.viewmodels.address.k;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements MediaRecorder.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28114a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f28114a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public final void onError(MediaRecorder mediaRecorder, int i2, int i3) {
        int i4 = this.f28114a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                ((f) obj).g(new Exception(w.g(i2, i3, "Media Recorder Error: ", ", ")));
                break;
            default:
                k kVar = (k) obj;
                VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = kVar.s;
                voiceDirectionsDetailAnalyticsData.g(String.valueOf(kVar.V3().a()), "False", "Media Recorder Error");
                in.swiggy.android.utils.c.j(kVar.f58057g, voiceDirectionsDetailAnalyticsData, kVar.n, kVar.T3());
                kVar.a4();
                kVar.f58061k.invoke(Boolean.FALSE);
                break;
        }
    }
}
