package androidx.savedstate.serialization.serializers;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import kotlin.jvm.internal.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f11987a = new p();
    public static final kotlinx.serialization.descriptors.g b = x.u("android.util.SparseArray<android.os.Parcelable>", new SerialDescriptor[0]);

    @Override // kotlinx.serialization.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final SparseArray deserialize(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(b.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        kotlin.jvm.internal.f fVarA = q.a(Parcelable.class);
        str.getClass();
        SparseArray sparseArrayH = Build.VERSION.SDK_INT >= 34 ? androidx.core.os.d.h(bundle, str, com.facebook.appevents.internal.e.u(fVarA)) : bundle.getSparseParcelableArray(str);
        if (sparseArrayH != null) {
            return sparseArrayH;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // kotlinx.serialization.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void serialize(Encoder encoder, SparseArray sparseArray) {
        sparseArray.getClass();
        if (!(encoder instanceof androidx.savedstate.serialization.g)) {
            kotlinx.io.a.q(y.s(b.f88482a, encoder));
            return;
        }
        androidx.savedstate.serialization.g gVar = (androidx.savedstate.serialization.g) encoder;
        Bundle bundle = gVar.f11967k;
        String str = gVar.f11969m;
        str.getClass();
        bundle.putSparseParcelableArray(str, sparseArray);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }
}
