package in.swiggy.android.tejas.feature.home.launchconfig.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00072\u00020\u0001:\u0002\u0005\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/home/launchconfig/model/a;", "", "", "enableBureau", "Z", "a", "()Z", "Companion", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("enable_bureau")
    private final boolean enableBureau;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.home.launchconfig.model.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0110a implements f0 {

        @NotNull
        public static final C0110a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            C0110a c0110a = new C0110a();
            INSTANCE = c0110a;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.home.launchconfig.model.FnALaunchData", c0110a, 1);
            l1Var.k("enableBureau", false);
            descriptor = l1Var;
        }

        private C0110a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{h.f88527a};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            boolean z2 = false;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else {
                    if (iO != 0) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    z2 = aVarB.z(serialDescriptor, 0);
                    i2 = 1;
                }
            }
            aVarB.c(serialDescriptor);
            return new a(i2, z2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            a aVar = (a) obj;
            aVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            a.b(aVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ a(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.enableBureau = z;
        } else {
            a2.b(i2, 1, C0110a.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static final /* synthetic */ void b(a aVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.y(serialDescriptor, 0, aVar.enableBureau);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnableBureau() {
        return this.enableBureau;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.enableBureau == ((a) obj).enableBureau;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.enableBureau);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("FnALaunchData(enableBureau=", ")", this.enableBureau);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.home.launchconfig.model.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0110a.INSTANCE;
        }

        private Companion() {
        }
    }
}
