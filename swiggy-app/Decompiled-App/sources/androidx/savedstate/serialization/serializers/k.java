package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import android.util.SizeF;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f11981a = new k();
    public static final kotlinx.serialization.descriptors.g b = x.u("android.util.SizeF", new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(b.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        str.getClass();
        SizeF sizeF = bundle.getSizeF(str);
        if (sizeF != null) {
            return sizeF;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        SizeF sizeF = (SizeF) obj;
        sizeF.getClass();
        if (!(encoder instanceof androidx.savedstate.serialization.g)) {
            kotlinx.io.a.q(y.s(b.f88482a, encoder));
            return;
        }
        androidx.savedstate.serialization.g gVar = (androidx.savedstate.serialization.g) encoder;
        Bundle bundle = gVar.f11967k;
        String str = gVar.f11969m;
        str.getClass();
        bundle.putSizeF(str, sizeF);
    }
}
