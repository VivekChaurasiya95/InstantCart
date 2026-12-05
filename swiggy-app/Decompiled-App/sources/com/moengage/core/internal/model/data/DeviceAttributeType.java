package com.moengage.core.internal.model.data;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0081\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moengage/core/internal/model/data/DeviceAttributeType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "com/moengage/core/internal/model/data/w", "DATE_TIME", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum DeviceAttributeType {
    DATE_TIME;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final w Companion = new w();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.moengage.core.internal.lifecycle.j(15));

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return j1.c("com.moengage.core.internal.model.data.DeviceAttributeType", values(), new String[]{"datetime"}, new Annotation[][]{null});
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
