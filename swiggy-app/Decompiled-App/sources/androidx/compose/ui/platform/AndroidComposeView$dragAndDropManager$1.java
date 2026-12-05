package androidx.compose.ui.platform;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AndroidComposeView$dragAndDropManager$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.activity.a.z(obj);
        u uVar = (u) this.receiver;
        Class cls = u.u2;
        Resources resources = uVar.getContext().getResources();
        return Boolean.valueOf(c0.f8009a.a(uVar, null, new androidx.compose.ui.draganddrop.c(new androidx.compose.ui.unit.e(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), ((androidx.compose.ui.geometry.e) obj2).f7003a, (Function1) obj3)));
    }
}
