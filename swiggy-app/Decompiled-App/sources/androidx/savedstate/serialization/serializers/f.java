package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import android.os.IBinder;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.descriptors.g f11975a = x.u("android.os.IBinder", new SerialDescriptor[0]);

    public static IBinder a(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(f11975a.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        str.getClass();
        IBinder binder = bundle.getBinder(str);
        if (binder != null) {
            return binder;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }
}
