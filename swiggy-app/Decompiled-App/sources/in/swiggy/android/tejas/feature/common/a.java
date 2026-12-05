package in.swiggy.android.tejas.feature.common;

import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.c;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \b2\u00020\u0001:\u0002\t\nR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/common/a;", "", "", "isLowNetwork", "Z", "()Z", "isLowNetwork$annotations", "()V", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("isLowNetwork")
    private final boolean isLowNetwork;

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.common.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0107a implements f0 {

        @NotNull
        public static final C0107a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            C0107a c0107a = new C0107a();
            INSTANCE = c0107a;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.common.CommonHeaders", c0107a, 1);
            l1Var.k("isLowNetwork", true);
            descriptor = l1Var;
        }

        private C0107a() {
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
                        c.f(iO);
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
            b bVarB = encoder.b(serialDescriptor);
            a.b(aVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ a(int i2, boolean z) {
        if ((i2 & 1) == 0) {
            this.isLowNetwork = false;
        } else {
            this.isLowNetwork = z;
        }
    }

    public static final /* synthetic */ void b(a aVar, b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || aVar.isLowNetwork) {
            bVar.y(serialDescriptor, 0, aVar.isLowNetwork);
        }
    }

    public final String a() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.isLowNetwork == ((a) obj).isLowNetwork;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isLowNetwork);
    }

    public final String toString() {
        return a();
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.common.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0107a.INSTANCE;
        }

        private Companion() {
        }
    }

    public a(boolean z) {
        this.isLowNetwork = z;
    }

    public a() {
        this(false);
    }
}
