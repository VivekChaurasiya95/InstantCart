package in.swiggy.android.tejas.oldapi.models.order;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\u0005\nR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/order/b;", "", "Lin/swiggy/android/tejas/oldapi/models/order/h;", "issueTypeInfo", "Lin/swiggy/android/tejas/oldapi/models/order/h;", "a", "()Lin/swiggy/android/tejas/oldapi/models/order/h;", "getIssueTypeInfo$annotations", "()V", "Companion", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final h issueTypeInfo;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.oldapi.models.order.CategoryAttributes", aVar, 1);
            l1Var.k("issueType", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            return new KSerializer[]{com.facebook.appevents.j.x(h.a.INSTANCE)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            h hVar = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else {
                    if (iO != 0) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    hVar = (h) aVarB.n(serialDescriptor, 0, h.a.INSTANCE, hVar);
                    i2 = 1;
                }
            }
            aVarB.c(serialDescriptor);
            return new b(i2, hVar);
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
            b.b(bVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ b(int i2, h hVar) {
        if ((i2 & 1) == 0) {
            this.issueTypeInfo = null;
        } else {
            this.issueTypeInfo = hVar;
        }
    }

    public static final /* synthetic */ void b(b bVar, kotlinx.serialization.encoding.b bVar2, SerialDescriptor serialDescriptor) {
        if (!bVar2.o(serialDescriptor) && bVar.issueTypeInfo == null) {
            return;
        }
        bVar2.i(serialDescriptor, 0, h.a.INSTANCE, bVar.issueTypeInfo);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final h getIssueTypeInfo() {
        return this.issueTypeInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.issueTypeInfo, ((b) obj).issueTypeInfo);
    }

    public final int hashCode() {
        h hVar = this.issueTypeInfo;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }

    public final String toString() {
        return "CategoryAttributes(issueTypeInfo=" + this.issueTypeInfo + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.order.b$b, reason: collision with other inner class name and from kotlin metadata */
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
        this.issueTypeInfo = null;
    }
}
