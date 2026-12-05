package dev.chrisbanes.snapper;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldev/chrisbanes/snapper/b;", "it", "", "invoke", "(Ldev/chrisbanes/snapper/b;)Ljava/lang/Float;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class SnapperFlingBehaviorDefaults$MaximumFlingDistance$1 extends Lambda implements Function1<b, Float> {
    public static final SnapperFlingBehaviorDefaults$MaximumFlingDistance$1 b = new SnapperFlingBehaviorDefaults$MaximumFlingDistance$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((b) obj).getClass();
        return Float.valueOf(Float.MAX_VALUE);
    }
}
