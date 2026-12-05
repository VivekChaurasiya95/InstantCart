package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public abstract class u {

    @NotNull
    public static final t Companion = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f26117a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(0));

    public abstract m1 a();

    public abstract w b();
}
