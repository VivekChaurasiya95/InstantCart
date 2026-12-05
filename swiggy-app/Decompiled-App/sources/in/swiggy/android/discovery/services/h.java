package in.swiggy.android.discovery.services;

import android.media.MediaPlayer;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42399a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f42399a = i2;
        this.b = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        int i2 = this.f42399a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj;
                ((MediaPlayer) ref$ObjectRef.f87429a).release();
                ref$ObjectRef.f87429a = null;
                break;
            case 1:
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) obj;
                ((MediaPlayer) ref$ObjectRef2.f87429a).release();
                ref$ObjectRef2.f87429a = null;
                break;
            default:
                ((in.swiggy.address.formV2.statemanagers.voiceDirections.f) obj).p();
                break;
        }
    }
}
