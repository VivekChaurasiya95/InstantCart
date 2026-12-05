package in.swiggy.android.feature.chatbubble.v2.manager;

import android.media.SoundPool;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements SoundPool.OnLoadCompleteListener {
    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
        if (i3 != 0) {
            w.h("ChatBubbleSoundManager", "Failed to load sound resource");
        }
    }
}
