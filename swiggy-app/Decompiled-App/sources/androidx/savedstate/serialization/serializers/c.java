package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f11972a = new c();
    public static final kotlinx.serialization.descriptors.g b = x.u("kotlin.CharSequence", new SerialDescriptor[0]);

    public static CharSequence a(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(b.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        str.getClass();
        CharSequence charSequence = bundle.getCharSequence(str);
        if (charSequence != null) {
            return charSequence;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    public static void b(Encoder encoder, CharSequence charSequence) {
        charSequence.getClass();
        if (!(encoder instanceof androidx.savedstate.serialization.g)) {
            kotlinx.io.a.q(y.s(b.f88482a, encoder));
            return;
        }
        androidx.savedstate.serialization.g gVar = (androidx.savedstate.serialization.g) encoder;
        Bundle bundle = gVar.f11967k;
        String str = gVar.f11969m;
        str.getClass();
        bundle.putCharSequence(str, charSequence);
    }

    @Override // kotlinx.serialization.b
    public final /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        return a(decoder);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        b(encoder, (CharSequence) obj);
    }
}
