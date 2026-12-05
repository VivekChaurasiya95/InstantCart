package in.juspay.airborne.ota;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class ApplicationManager$readReleaseConfig$1$resources$1 extends FunctionReferenceImpl implements Function1<String, Result<? extends ReleaseConfig.ResourceManifest>> {
    public ApplicationManager$readReleaseConfig$1$resources$1(Object obj) {
        super(1, obj, ReleaseConfig.Companion.class, "deSerializeResources", "deSerializeResources-IoAF18A(Ljava/lang/String;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        return new Result(m267invokeIoAF18A((String) obj));
    }

    @NotNull
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    public final Object m267invokeIoAF18A(@NotNull String str) {
        str.getClass();
        return ((ReleaseConfig.Companion) this.receiver).m271deSerializeResourcesIoAF18A(str);
    }
}
