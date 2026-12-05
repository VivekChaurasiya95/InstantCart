package kotlinx.datetime.format;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OffsetFields$sign$1$isNegative$1 extends MutablePropertyReference1Impl {
    public static final OffsetFields$sign$1$isNegative$1 b = new OffsetFields$sign$1$isNegative$1(r.class, "offsetIsNegative", "getOffsetIsNegative()Ljava/lang/Boolean;", 0);

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl
    public final void f(Object obj, Object obj2) {
        ((r) obj).f88339a = (Boolean) obj2;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.j
    public final Object get(Object obj) {
        return ((r) obj).f88339a;
    }
}
