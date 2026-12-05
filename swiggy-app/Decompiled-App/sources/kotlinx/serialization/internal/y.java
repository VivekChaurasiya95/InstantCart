package kotlinx.serialization.internal;

import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f88586a = new y();
    public static final q1 b = new q1("kotlin.time.Duration", kotlinx.serialization.descriptors.f.f88481j);

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        kotlin.time.e eVar = kotlin.time.f.b;
        String strY = decoder.y();
        eVar.getClass();
        strY.getClass();
        try {
            long jC0 = com.google.android.play.core.appupdate.b.C0(strY);
            if (kotlin.time.f.d(jC0, kotlin.time.f.f87578e)) {
                throw new IllegalStateException("invariant failed");
            }
            return new kotlin.time.f(jC0);
        } catch (IllegalArgumentException e2) {
            kotlinx.io.a.t(defpackage.w.D("Invalid ISO duration string format: '", strY, "'."), e2);
            return null;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        long j2 = ((kotlin.time.f) obj).f87579a;
        kotlin.time.e eVar = kotlin.time.f.b;
        StringBuilder sb = new StringBuilder();
        if (kotlin.time.f.i(j2)) {
            sb.append('-');
        }
        sb.append("PT");
        long jL = kotlin.time.f.i(j2) ? kotlin.time.f.l(j2) : j2;
        long jK = kotlin.time.f.k(jL, DurationUnit.HOURS);
        boolean z = false;
        int iK = kotlin.time.f.h(jL) ? 0 : (int) (kotlin.time.f.k(jL, DurationUnit.MINUTES) % 60);
        int iK2 = kotlin.time.f.h(jL) ? 0 : (int) (kotlin.time.f.k(jL, DurationUnit.SECONDS) % 60);
        int iG = kotlin.time.f.g(jL);
        if (kotlin.time.f.h(j2)) {
            jK = 9999999999999L;
        }
        boolean z2 = jK != 0;
        boolean z3 = (iK2 == 0 && iG == 0) ? false : true;
        if (iK != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(jK);
            sb.append('H');
        }
        if (z) {
            sb.append(iK);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            kotlin.time.f.b(sb, iK2, iG, 9, "S", true);
        }
        encoder.G(sb.toString());
    }
}
