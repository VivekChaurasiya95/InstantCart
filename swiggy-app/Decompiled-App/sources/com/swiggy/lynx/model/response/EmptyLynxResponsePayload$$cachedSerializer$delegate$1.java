package com.swiggy.lynx.model.response;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.b0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EmptyLynxResponsePayload$$cachedSerializer$delegate$1 extends Lambda implements Function0<KSerializer> {
    public static final EmptyLynxResponsePayload$$cachedSerializer$delegate$1 b = new EmptyLynxResponsePayload$$cachedSerializer$delegate$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new b0("com.swiggy.lynx.model.response.EmptyLynxResponsePayload", a.INSTANCE, new Annotation[0]);
    }
}
