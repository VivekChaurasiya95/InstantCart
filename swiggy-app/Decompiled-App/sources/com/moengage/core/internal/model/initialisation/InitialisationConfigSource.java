package com.moengage.core.internal.model.initialisation;

import com.moengage.core.internal.lifecycle.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.b;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0081\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moengage/core/internal/model/initialisation/InitialisationConfigSource;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "com/moengage/core/internal/model/initialisation/a", "SOURCE_CODE", "FILE", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public enum InitialisationConfigSource {
    SOURCE_CODE,
    FILE;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new f(28));

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _init_$_anonymous_() {
        InitialisationConfigSource[] initialisationConfigSourceArrValues = values();
        initialisationConfigSourceArrValues.getClass();
        return new b0("com.moengage.core.internal.model.initialisation.InitialisationConfigSource", initialisationConfigSourceArrValues);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
