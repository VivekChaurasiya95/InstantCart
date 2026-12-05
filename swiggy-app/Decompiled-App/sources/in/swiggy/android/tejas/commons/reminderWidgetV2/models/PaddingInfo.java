package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import com.facebook.appevents.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\f\b\u0087\b\u0018\u0000 \r2\u00020\u0001:\u0002\b\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "Ljava/io/Serializable;", "", ComposeSessionReplayConstants.CSS.TOP, "Ljava/lang/Float;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Float;", "bottom", "a", "start", "c", "end", "b", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class PaddingInfo implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final Float bottom;
    private final Float end;
    private final Float start;
    private final Float top;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo", aVar, 4);
            l1Var.k(ComposeSessionReplayConstants.CSS.TOP, false);
            l1Var.k("bottom", false);
            l1Var.k("start", false);
            l1Var.k("end", false);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            e0 e0Var = e0.f88518a;
            return new KSerializer[]{j.x(e0Var), j.x(e0Var), j.x(e0Var), j.x(e0Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            Float f2 = null;
            Float f3 = null;
            Float f4 = null;
            Float f5 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    f2 = (Float) aVarB.n(serialDescriptor, 0, e0.f88518a, f2);
                    i2 |= 1;
                } else if (iO == 1) {
                    f3 = (Float) aVarB.n(serialDescriptor, 1, e0.f88518a, f3);
                    i2 |= 2;
                } else if (iO == 2) {
                    f4 = (Float) aVarB.n(serialDescriptor, 2, e0.f88518a, f4);
                    i2 |= 4;
                } else {
                    if (iO != 3) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    f5 = (Float) aVarB.n(serialDescriptor, 3, e0.f88518a, f5);
                    i2 |= 8;
                }
            }
            aVarB.c(serialDescriptor);
            return new PaddingInfo(i2, f2, f3, f4, f5);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            PaddingInfo paddingInfo = (PaddingInfo) obj;
            paddingInfo.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            PaddingInfo.e(paddingInfo, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ PaddingInfo(int i2, Float f2, Float f3, Float f4, Float f5) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.top = f2;
        this.bottom = f3;
        this.start = f4;
        this.end = f5;
    }

    public static final /* synthetic */ void e(PaddingInfo paddingInfo, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        e0 e0Var = e0.f88518a;
        bVar.i(serialDescriptor, 0, e0Var, paddingInfo.top);
        bVar.i(serialDescriptor, 1, e0Var, paddingInfo.bottom);
        bVar.i(serialDescriptor, 2, e0Var, paddingInfo.start);
        bVar.i(serialDescriptor, 3, e0Var, paddingInfo.end);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Float getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Float getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Float getTop() {
        return this.top;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaddingInfo)) {
            return false;
        }
        PaddingInfo paddingInfo = (PaddingInfo) obj;
        return Intrinsics.e(this.top, paddingInfo.top) && Intrinsics.e(this.bottom, paddingInfo.bottom) && Intrinsics.e(this.start, paddingInfo.start) && Intrinsics.e(this.end, paddingInfo.end);
    }

    public final int hashCode() {
        Float f2 = this.top;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.bottom;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.start;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.end;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        return "PaddingInfo(top=" + this.top + ", bottom=" + this.bottom + ", start=" + this.start + ", end=" + this.end + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo$b, reason: from kotlin metadata */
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

    public PaddingInfo(Float f2, Float f3, Float f4, Float f5) {
        this.top = f2;
        this.bottom = f3;
        this.start = f4;
        this.end = f5;
    }
}
