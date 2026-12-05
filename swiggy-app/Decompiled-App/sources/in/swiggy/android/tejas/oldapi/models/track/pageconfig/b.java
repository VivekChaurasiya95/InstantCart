package in.swiggy.android.tejas.oldapi.models.track.pageconfig;

import com.facebook.appevents.j;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\n\u0005R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/track/pageconfig/b;", "", "", "position", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getPosition$annotations", "()V", "creativeId", "a", "getCreativeId$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final class b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final String creativeId;
    private final String position;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.track.pageconfig.DismissButton", aVar, 2);
            l1Var.k("position", true);
            l1Var.k("creativeId", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{j.x(z1Var), j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            String str = null;
            String str2 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new b(i2, str, str2);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            b bVar = (b) obj;
            bVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            b.c(bVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ b(int i2, String str, String str2) {
        if ((i2 & 1) == 0) {
            this.position = null;
        } else {
            this.position = str;
        }
        if ((i2 & 2) == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = str2;
        }
    }

    public static final /* synthetic */ void c(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        if (bVar2.o(serialDescriptor) || bVar.position != null) {
            bVar2.i(serialDescriptor, 0, z1.f88597a, bVar.position);
        }
        if (!bVar2.o(serialDescriptor) && bVar.creativeId == null) {
            return;
        }
        bVar2.i(serialDescriptor, 1, z1.f88597a, bVar.creativeId);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.track.pageconfig.b$b, reason: collision with other inner class name and from kotlin metadata */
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

    public b() {
        this.position = null;
        this.creativeId = null;
    }
}
