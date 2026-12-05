package kotlin.time;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/time/AbstractDoubleTimeSource;", "", "kotlin/time/a", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlin.d
public abstract class AbstractDoubleTimeSource implements u {
    @Override // kotlin.time.u
    public final TimeMark a() {
        double dB = b();
        f.b.getClass();
        return new a(dB, this, 0L, null);
    }

    public abstract double b();
}
