package com.swiggy.android.dw.schema.model.v2.properties;

import com.swiggy.android.dw.schema.model.v2.h1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public abstract class h {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f26090a = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new h1(6));

    public abstract float a();
}
