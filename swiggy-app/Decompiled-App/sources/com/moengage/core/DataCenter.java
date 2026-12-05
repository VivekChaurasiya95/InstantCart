package com.moengage.core;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/moengage/core/DataCenter;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue$core_defaultRelease", "()Ljava/lang/String;", "Companion", "com/moengage/core/a", "DATA_CENTER_1", "DATA_CENTER_2", "DATA_CENTER_3", "DATA_CENTER_4", "DATA_CENTER_5", "DATA_CENTER_6", "DATA_CENTER_101", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum DataCenter {
    DATA_CENTER_1("dc1"),
    DATA_CENTER_2("dc2"),
    DATA_CENTER_3("dc3"),
    DATA_CENTER_4("dc4"),
    DATA_CENTER_5("dc5"),
    DATA_CENTER_6("dc6"),
    DATA_CENTER_101("dc101");


    @NotNull
    private final String value;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.moengage.campaigns.core.internal.ulink.e(1));

    DataCenter(String str) {
        this.value = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _init_$_anonymous_() {
        DataCenter[] dataCenterArrValues = values();
        dataCenterArrValues.getClass();
        return new b0("com.moengage.core.DataCenter", dataCenterArrValues);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getValue$core_defaultRelease, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
