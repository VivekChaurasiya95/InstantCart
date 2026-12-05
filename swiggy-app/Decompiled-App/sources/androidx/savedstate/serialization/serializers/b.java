package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11971a = new b();
    public static final kotlinx.serialization.descriptors.g b = x.u("kotlin.collections.List<kotlin.CharSequence>", new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ArrayList deserialize(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(b.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        str.getClass();
        ArrayList<CharSequence> charSequenceArrayList = bundle.getCharSequenceArrayList(str);
        if (charSequenceArrayList != null) {
            return charSequenceArrayList;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // kotlinx.serialization.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(Encoder encoder, List list) {
        list.getClass();
        if (!(encoder instanceof androidx.savedstate.serialization.g)) {
            kotlinx.io.a.q(y.s(b.f88482a, encoder));
            return;
        }
        androidx.savedstate.serialization.g gVar = (androidx.savedstate.serialization.g) encoder;
        Bundle bundle = gVar.f11967k;
        String str = gVar.f11969m;
        str.getClass();
        bundle.putCharSequenceArrayList(str, com.facebook.appevents.ml.g.S(list));
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }
}
