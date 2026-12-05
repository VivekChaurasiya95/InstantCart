package in.swiggy.android.tejas.feature.chathead.models.v2;

import com.facebook.appevents.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0005\fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/chathead/models/v2/g;", "", "", "createdAt", "J", "a", "()J", "getCreatedAt$annotations", "()V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getText$annotations", "type", "getType", "getType$annotations", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final long createdAt;
    private final String text;

    @NotNull
    private final String type;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.chathead.models.v2.LastMessage", aVar, 3);
            l1Var.k("createdAt", true);
            l1Var.k(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, true);
            l1Var.k("type", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{v0.f88578a, j.x(z1Var), z1Var};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            int i2 = 0;
            long jG = 0;
            String str = null;
            String strM = null;
            boolean z = true;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    jG = aVarB.g(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iO == 1) {
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    strM = aVarB.m(serialDescriptor, 2);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new g(str, strM, i2, jG);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            g gVar = (g) obj;
            gVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            g.c(gVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ g(String str, String str2, int i2, long j2) {
        this.createdAt = (i2 & 1) == 0 ? 0L : j2;
        this.text = (i2 & 2) == 0 ? null : str;
        if ((i2 & 4) == 0) {
            this.type = "";
        } else {
            this.type = str2;
        }
    }

    public static final /* synthetic */ void c(g gVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || gVar.createdAt != 0) {
            bVar.F(serialDescriptor, 0, gVar.createdAt);
        }
        if (bVar.o(serialDescriptor) || gVar.text != null) {
            bVar.i(serialDescriptor, 1, z1.f88597a, gVar.text);
        }
        if (!bVar.o(serialDescriptor) && Intrinsics.e(gVar.type, "")) {
            return;
        }
        bVar.z(serialDescriptor, 2, gVar.type);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.createdAt == gVar.createdAt && Intrinsics.e(this.text, gVar.text) && Intrinsics.e(this.type, gVar.type);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.createdAt) * 31;
        String str = this.text;
        return this.type.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        long j2 = this.createdAt;
        String str = this.text;
        String str2 = this.type;
        StringBuilder sb = new StringBuilder("LastMessage(createdAt=");
        sb.append(j2);
        sb.append(", text=");
        sb.append(str);
        return w.p(sb, ", type=", str2, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.chathead.models.v2.g$b, reason: from kotlin metadata */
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

    public g() {
        this.createdAt = 0L;
        this.text = null;
        this.type = "";
    }
}
