package in.swiggy.android.widget.clustercard;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ClusterCardContainerViewModel$createSectionFactory$2 extends FunctionReferenceImpl implements Function2<Integer, String, Boolean> {
    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean e(int i2, String str) {
        Integer num;
        WeakReference<LifecycleOwner> lifecycleOwner;
        LifecycleOwner lifecycleOwner2;
        str.getClass();
        i iVar = (i) this.receiver;
        LinkedHashSet linkedHashSet = iVar.M;
        boolean z = false;
        if (!StringsKt.T(str) && i2 >= 0 && i2 < iVar.J.size() && (num = (Integer) iVar.Y.getValue()) != null && i2 == num.intValue() && iVar.N && !linkedHashSet.contains(Integer.valueOf(i2)) && (lifecycleOwner = iVar.getLifecycleOwner()) != null && (lifecycleOwner2 = lifecycleOwner.get()) != null) {
            linkedHashSet.add(Integer.valueOf(i2));
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new ClusterCardContainerViewModel$refreshCard$1(i2, iVar, str, null), 2);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return e(((Number) obj).intValue(), (String) obj2);
    }
}
