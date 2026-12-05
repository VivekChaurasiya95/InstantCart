package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import java.io.Serializable;
import kotlin.jvm.internal.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements KSerializer {
    public static final d b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.serialization.descriptors.g f11973a = x.u("java.io.Serializable", new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Serializable deserialize(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(this.f11973a.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        kotlin.jvm.internal.f fVarA = q.a(Serializable.class);
        str.getClass();
        Serializable serializableX = com.bumptech.glide.e.x(bundle, str, com.facebook.appevents.internal.e.u(fVarA));
        if (serializableX != null) {
            return serializableX;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // kotlinx.serialization.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(Encoder encoder, Serializable serializable) {
        serializable.getClass();
        if (!(encoder instanceof androidx.savedstate.serialization.g)) {
            kotlinx.io.a.q(y.s(this.f11973a.f88482a, encoder));
            return;
        }
        androidx.savedstate.serialization.g gVar = (androidx.savedstate.serialization.g) encoder;
        Bundle bundle = gVar.f11967k;
        String str = gVar.f11969m;
        str.getClass();
        bundle.putSerializable(str, serializable);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return this.f11973a;
    }
}
