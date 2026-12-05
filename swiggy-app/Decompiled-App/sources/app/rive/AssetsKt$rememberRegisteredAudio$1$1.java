package app.rive;

import app.rive.core.CommandQueue;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public /* synthetic */ class AssetsKt$rememberRegisteredAudio$1$1 extends FunctionReferenceImpl implements c {
    public AssetsKt$rememberRegisteredAudio$1$1(Object obj) {
        super(3, obj, AudioAsset.Companion.class, "fromBytes", "fromBytes(Lapp/rive/core/CommandQueue;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(@NotNull CommandQueue commandQueue, @NotNull byte[] bArr, @NotNull d<? super Result<AudioAsset>> dVar) {
        return ((AudioAsset.Companion) this.receiver).fromBytes(commandQueue, bArr, dVar);
    }
}
