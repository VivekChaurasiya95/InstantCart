package kotlinx.datetime.format;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OffsetFields$minutesOfHour$1 extends MutablePropertyReference1Impl {
    public static final OffsetFields$minutesOfHour$1 b = new OffsetFields$minutesOfHour$1(r.class, "offsetMinutesOfHour", "getOffsetMinutesOfHour()Ljava/lang/Integer;", 0);

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl
    public final void f(Object obj, Object obj2) {
        ((r) obj).f88340c = (Integer) obj2;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.j
    public final Object get(Object obj) {
        return ((r) obj).f88340c;
    }
}
