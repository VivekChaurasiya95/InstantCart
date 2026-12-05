package com.google.common.base;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f22910a;

    public f(c cVar) {
        this.f22910a = cVar;
    }

    @Override // com.google.common.base.m
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    @Override // com.google.common.base.h
    public final boolean b(char c2) {
        return !this.f22910a.b(c2);
    }

    @Override // java.util.function.Predicate
    public final Predicate negate() {
        return this.f22910a;
    }

    public final String toString() {
        return this.f22910a + ".negate()";
    }
}
