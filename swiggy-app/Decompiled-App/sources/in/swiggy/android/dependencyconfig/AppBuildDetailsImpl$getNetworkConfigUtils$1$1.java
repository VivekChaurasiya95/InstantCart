package in.swiggy.android.dependencyconfig;

import in.swiggy.android.repositories.saveablecontexts.h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AppBuildDetailsImpl$getNetworkConfigUtils$1$1 extends FunctionReferenceImpl implements Function2<String, String, String> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        return ((h) ((in.swiggy.android.repositories.interfaces.b) this.receiver)).b(str, str2);
    }
}
