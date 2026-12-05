package androidx.savedstate.serialization.serializers;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import kotlin.jvm.internal.q;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.descriptors.g f11978a = x.u("kotlin.Array<android.os.Parcelable>", new SerialDescriptor[0]);

    public static Parcelable[] a(Decoder decoder) {
        if (!(decoder instanceof androidx.savedstate.serialization.f)) {
            kotlinx.io.a.q(y.r(f11978a.f88482a, decoder));
            return null;
        }
        androidx.savedstate.serialization.f fVar = (androidx.savedstate.serialization.f) decoder;
        Bundle bundle = fVar.f11963e;
        bundle.getClass();
        String str = fVar.f11965g;
        kotlin.jvm.internal.f fVarA = q.a(Parcelable.class);
        str.getClass();
        Parcelable[] parcelableArray = Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) androidx.core.os.d.e(bundle, str, com.facebook.appevents.internal.e.u(fVarA)) : bundle.getParcelableArray(str);
        if (parcelableArray == null) {
            parcelableArray = null;
        }
        if (parcelableArray != null) {
            return parcelableArray;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }
}
