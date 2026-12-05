package in.juspay.hyperupi;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements MediaPlayer.OnCompletionListener {
    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        UPIBridge.playSound$lambda$15(mediaPlayer);
    }
}
