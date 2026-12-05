package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.widget.rig.compose.kit.RigThumbnailCollectionPosition;
import in.swiggy.android.widget.rig.compose.kit.g1;
import in.swiggy.android.widget.rig.compose.kit.i1;
import in.swiggy.android.widget.rig.compose.kit.r1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigThumbnailComposeViewModel$releaseGroupPosition$1 extends FunctionReferenceImpl implements Function1<RigGroupPosition, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RigThumbnailCollectionPosition rigThumbnailCollectionPosition;
        RigGroupPosition rigGroupPosition = (RigGroupPosition) obj;
        rigGroupPosition.getClass();
        k0 k0Var = (k0) this.receiver;
        kotlinx.coroutines.flow.q0 q0Var = k0Var.D;
        if (!k0Var.F) {
            r1 r1Var = (r1) q0Var.getValue();
            int i2 = l0.f77534a[rigGroupPosition.ordinal()];
            if (i2 == 1) {
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.DIRECT;
            } else if (i2 == 2) {
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.ONLY;
            } else if (i2 == 3) {
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.FIRST;
            } else if (i2 == 4) {
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.MIDDLE;
            } else {
                if (i2 != 5) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                rigThumbnailCollectionPosition = RigThumbnailCollectionPosition.LAST;
            }
            g1 g1Var = new g1(rigThumbnailCollectionPosition);
            if (!Intrinsics.e(r1Var.f77793h, g1Var)) {
                String str = r1Var.f77788c;
                i1 i1Var = r1Var.f77789d;
                String str2 = r1Var.f77790e;
                boolean z = r1Var.f77791f;
                List list = r1Var.f77792g;
                Integer num = r1Var.f77794i;
                Integer num2 = r1Var.f77795j;
                String str3 = r1Var.f77796k;
                Function1 function1 = r1Var.f77797l;
                str.getClass();
                i1Var.getClass();
                list.getClass();
                str3.getClass();
                function1.getClass();
                q0Var.l(null, new r1(str, i1Var, str2, z, list, g1Var, num, num2, str3, function1));
            }
        }
        return Unit.f87273a;
    }
}
