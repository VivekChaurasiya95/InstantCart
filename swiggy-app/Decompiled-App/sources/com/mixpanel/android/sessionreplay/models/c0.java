package com.mixpanel.android.sessionreplay.models;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public abstract class c0 {

    @NotNull
    public static final p Companion = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f23653a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new androidx.navigationevent.compose.c(12));

    public abstract String a();
}
