package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f11980a = new j();
    public static final kotlinx.serialization.descriptors.g b = x.u("androidx.savedstate.SavedState", new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(b.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        boolean zE = Intrinsics.e(fVar.f11965g, "");
        Bundle bundle = fVar.f11963e;
        if (zE) {
            return bundle;
        }
        bundle.getClass();
        return com.google.android.play.core.appupdate.b.k0(bundle, fVar.f11965g);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.getClass();
        if (!(encoder instanceof androidx.savedstate.serialization.g)) {
            kotlinx.io.a.q(y.s(b.f88482a, encoder));
            return;
        }
        androidx.savedstate.serialization.g gVar = (androidx.savedstate.serialization.g) encoder;
        boolean zE = Intrinsics.e(gVar.f11969m, "");
        Bundle bundle2 = gVar.f11967k;
        if (zE) {
            bundle2.putAll(bundle);
        } else {
            x.v0(bundle2, gVar.f11969m, bundle);
        }
    }
}
