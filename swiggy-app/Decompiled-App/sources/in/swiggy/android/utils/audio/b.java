package in.swiggy.android.utils.audio;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import in.swiggy.android.apputils.interfaces.c;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f67994a;
    public AudioFocusRequest b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f67995c;

    public b(AudioManager audioManager) {
        this.f67994a = audioManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.media.AudioManager$OnAudioFocusChangeListener, in.swiggy.android.utils.audio.a] */
    public final void a(final in.swiggy.android.menupage.service.a aVar) {
        b();
        int i2 = Build.VERSION.SDK_INT;
        AudioManager audioManager = this.f67994a;
        final int i3 = 1;
        if (i2 < 26) {
            final int i4 = 0;
            ?? r0 = new AudioManager.OnAudioFocusChangeListener() { // from class: in.swiggy.android.utils.audio.a
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i5) {
                    int i6 = i4;
                    in.swiggy.android.menupage.service.a aVar2 = aVar;
                    switch (i6) {
                        case 0:
                            if (i5 == -1) {
                                aVar2.invoke(Boolean.TRUE);
                            }
                            break;
                        default:
                            if (i5 == -1) {
                                aVar2.invoke(Boolean.TRUE);
                            }
                            break;
                    }
                }
            };
            this.f67995c = r0;
            audioManager.requestAudioFocus(r0, 3, 1);
            return;
        }
        AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(2);
        AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
        builder2.setUsage(14);
        builder2.setContentType(2);
        builder.setAudioAttributes(builder2.build());
        builder.setAcceptsDelayedFocusGain(true);
        builder.setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: in.swiggy.android.utils.audio.a
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i5) {
                int i6 = i3;
                in.swiggy.android.menupage.service.a aVar2 = aVar;
                switch (i6) {
                    case 0:
                        if (i5 == -1) {
                            aVar2.invoke(Boolean.TRUE);
                        }
                        break;
                    default:
                        if (i5 == -1) {
                            aVar2.invoke(Boolean.TRUE);
                        }
                        break;
                }
            }
        });
        AudioFocusRequest audioFocusRequestBuild = builder.build();
        this.b = audioFocusRequestBuild;
        if (audioFocusRequestBuild != null) {
            audioManager.requestAudioFocus(audioFocusRequestBuild);
        }
    }

    public final void b() {
        int i2 = Build.VERSION.SDK_INT;
        AudioManager audioManager = this.f67994a;
        if (i2 >= 26) {
            AudioFocusRequest audioFocusRequest = this.b;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
            this.b = null;
            return;
        }
        a aVar = this.f67995c;
        if (aVar != null) {
            audioManager.abandonAudioFocus(aVar);
        }
        this.f67995c = null;
    }
}
