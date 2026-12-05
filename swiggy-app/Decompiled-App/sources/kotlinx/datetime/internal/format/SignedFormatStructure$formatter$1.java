package kotlinx.datetime.internal.format;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.e0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SignedFormatStructure$formatter$1 extends FunctionReferenceImpl implements Function1<Object, Boolean> {
    public final /* synthetic */ r b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignedFormatStructure$formatter$1(r rVar) {
        super(1, kotlin.jvm.internal.m.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
        this.b = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Iterator it = this.b.b.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            if (Intrinsics.e(((e0) it.next()).f88307a.f88397a.get(obj), Boolean.TRUE)) {
                z3 = true;
            } else {
                kotlinx.datetime.format.r rVar = (kotlinx.datetime.format.r) obj;
                rVar.getClass();
                Integer num = rVar.b;
                if ((num != null ? num.intValue() : 0) == 0) {
                    Integer num2 = rVar.f88340c;
                    if ((num2 != null ? num2.intValue() : 0) == 0) {
                        Integer num3 = rVar.f88341d;
                        z = (num3 != null ? num3.intValue() : 0) == 0;
                    }
                }
                if (!z) {
                    return Boolean.valueOf(z2);
                }
            }
        }
        z2 = z3;
        return Boolean.valueOf(z2);
    }
}
