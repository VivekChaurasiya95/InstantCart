package com.moengage.core.internal.rest;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public abstract class e {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f24526a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.moengage.core.internal.repository.d(16));
}
