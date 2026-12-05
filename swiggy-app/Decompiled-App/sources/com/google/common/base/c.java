package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends h {
    @Override // com.google.common.base.m
    public final boolean apply(Object obj) {
        return b(((Character) obj).charValue());
    }

    @Override // java.util.function.Predicate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h negate() {
        return new f(this);
    }
}
