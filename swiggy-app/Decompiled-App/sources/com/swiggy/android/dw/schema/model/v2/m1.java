package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public abstract class m1 {

    @NotNull
    public static final l1 Companion = new l1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f26071a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new h1(3));

    public abstract String a();

    public abstract k1 b();
}
