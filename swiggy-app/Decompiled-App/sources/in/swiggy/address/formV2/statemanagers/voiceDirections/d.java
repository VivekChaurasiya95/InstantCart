package in.swiggy.address.formV2.statemanagers.voiceDirections;

import android.media.MediaRecorder;
import in.swiggy.android.mvvm.viewmodels.address.k;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements MediaRecorder.OnInfoListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28115a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f28115a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i2, int i3) {
        int i4 = this.f28115a;
        Object obj = this.b;
        switch (i4) {
            case 0:
                f fVar = (f) obj;
                if (i2 == 800) {
                    fVar.p();
                }
                break;
            default:
                k kVar = (k) obj;
                if (i2 == 800) {
                    kVar.O = true;
                    kVar.c4();
                    kVar.f58061k.invoke(Boolean.FALSE);
                }
                break;
        }
    }
}
