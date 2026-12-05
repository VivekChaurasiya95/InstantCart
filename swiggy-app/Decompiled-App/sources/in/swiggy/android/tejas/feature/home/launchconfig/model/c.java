package in.swiggy.android.tejas.feature.home.launchconfig.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00072\u00020\u0001:\u0002\u0005\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/home/launchconfig/model/c;", "", "Lin/swiggy/android/tejas/feature/home/launchconfig/model/a;", "fna", "Lin/swiggy/android/tejas/feature/home/launchconfig/model/a;", "a", "()Lin/swiggy/android/tejas/feature/home/launchconfig/model/a;", "Companion", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("fna")
    @NotNull
    private final in.swiggy.android.tejas.feature.home.launchconfig.model.a fna;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.home.launchconfig.model.LaunchConfigResponse", aVar, 1);
            l1Var.k("fna", false);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{in.swiggy.android.tejas.feature.home.launchconfig.model.a.C0110a.INSTANCE};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            in.swiggy.android.tejas.feature.home.launchconfig.model.a aVar = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else {
                    if (iO != 0) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    aVar = (in.swiggy.android.tejas.feature.home.launchconfig.model.a) aVarB.x(serialDescriptor, 0, in.swiggy.android.tejas.feature.home.launchconfig.model.a.C0110a.INSTANCE, aVar);
                    i2 = 1;
                }
            }
            aVarB.c(serialDescriptor);
            return new c(i2, aVar);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            c cVar = (c) obj;
            cVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            c.b(cVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ c(int i2, in.swiggy.android.tejas.feature.home.launchconfig.model.a aVar) {
        if (1 == (i2 & 1)) {
            this.fna = aVar;
        } else {
            a2.b(i2, 1, a.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static final /* synthetic */ void b(c cVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.C(serialDescriptor, 0, in.swiggy.android.tejas.feature.home.launchconfig.model.a.C0110a.INSTANCE, cVar.fna);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final in.swiggy.android.tejas.feature.home.launchconfig.model.a getFna() {
        return this.fna;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.fna, ((c) obj).fna);
    }

    public final int hashCode() {
        return this.fna.hashCode();
    }

    public final String toString() {
        return "LaunchConfigResponse(fna=" + this.fna + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.home.launchconfig.model.c$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }
}
