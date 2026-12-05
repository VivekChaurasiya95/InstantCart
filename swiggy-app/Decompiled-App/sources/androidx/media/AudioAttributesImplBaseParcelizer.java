package androidx.media;

import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes3.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f10910a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.f10911c = 0;
        audioAttributesImplBase.f10912d = -1;
        audioAttributesImplBase.f10910a = aVar.f(0, 1);
        audioAttributesImplBase.b = aVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.f10911c = aVar.f(audioAttributesImplBase.f10911c, 3);
        audioAttributesImplBase.f10912d = aVar.f(audioAttributesImplBase.f10912d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f10910a, 1);
        aVar.j(audioAttributesImplBase.b, 2);
        aVar.j(audioAttributesImplBase.f10911c, 3);
        aVar.j(audioAttributesImplBase.f10912d, 4);
    }
}
