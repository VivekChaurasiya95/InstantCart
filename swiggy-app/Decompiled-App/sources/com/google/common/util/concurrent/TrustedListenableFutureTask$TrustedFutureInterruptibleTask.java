package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class TrustedListenableFutureTask$TrustedFutureInterruptibleTask extends InterruptibleTask<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable f23135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f23136d;

    public TrustedListenableFutureTask$TrustedFutureInterruptibleTask(p pVar, Callable callable) {
        this.f23136d = pVar;
        callable.getClass();
        this.f23135c = callable;
    }
}
