package in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\b\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/pageconfig/bottommediasheet/b;", "", "", "engagementId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "engagementEntityType", "a", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final String engagementEntityType;
    private final String engagementId;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.Engagement", aVar, 2);
            l1Var.k("engagementId", true);
            l1Var.k("engagementEntityType", true);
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
            this.engagementId = null;
        } else {
            this.engagementId = str;
        }
        if ((i2 & 2) == 0) {
            this.engagementEntityType = null;
        } else {
            this.engagementEntityType = str2;
        }
    }

    public static final /* synthetic */ void c(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        if (bVar2.o(serialDescriptor) || bVar.engagementId != null) {
            bVar2.i(serialDescriptor, 0, z1.f88597a, bVar.engagementId);
        }
        if (!bVar2.o(serialDescriptor) && bVar.engagementEntityType == null) {
            return;
        }
        bVar2.i(serialDescriptor, 1, z1.f88597a, bVar.engagementEntityType);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEngagementEntityType() {
        return this.engagementEntityType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEngagementId() {
        return this.engagementId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.engagementId, bVar.engagementId) && Intrinsics.e(this.engagementEntityType, bVar.engagementEntityType);
    }

    public final int hashCode() {
        String str = this.engagementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.engagementEntityType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("Engagement(engagementId=", this.engagementId, ", engagementEntityType=", this.engagementEntityType, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b$b, reason: collision with other inner class name and from kotlin metadata */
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

    public b(String str, String str2) {
        this.engagementId = str;
        this.engagementEntityType = str2;
    }

    public b() {
        this(null, null);
    }
}
