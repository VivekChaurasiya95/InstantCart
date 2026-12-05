package com.google.common.base;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f22906c = new b("CharMatcher.any()", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f22907d = new b("CharMatcher.none()", 1);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, int i2) {
        super(str);
        this.b = i2;
    }

    @Override // com.google.common.base.h
    public final boolean b(char c2) {
        switch (this.b) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.common.base.c
    /* JADX INFO: renamed from: c */
    public final h negate() {
        switch (this.b) {
            case 0:
                return f22907d;
            default:
                return f22906c;
        }
    }

    @Override // com.google.common.base.c, java.util.function.Predicate
    public final Predicate negate() {
        switch (this.b) {
            case 0:
                return f22907d;
            default:
                return f22906c;
        }
    }
}
