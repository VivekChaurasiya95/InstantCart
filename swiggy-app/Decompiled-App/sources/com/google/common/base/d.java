package com.google.common.base;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22908a;
    public final char b;

    public /* synthetic */ d(char c2, int i2) {
        this.f22908a = i2;
        this.b = c2;
    }

    @Override // com.google.common.base.h
    public final boolean b(char c2) {
        switch (this.f22908a) {
            case 0:
                return c2 == this.b;
            default:
                return c2 != this.b;
        }
    }

    @Override // com.google.common.base.c
    /* JADX INFO: renamed from: c */
    public final h negate() {
        switch (this.f22908a) {
            case 0:
                return new d(this.b, 1);
            default:
                return new d(this.b, 0);
        }
    }

    @Override // com.google.common.base.c, java.util.function.Predicate
    public final /* bridge */ /* synthetic */ Predicate negate() {
        switch (this.f22908a) {
            case 0:
                break;
        }
        return negate();
    }

    public final String toString() {
        int i2 = this.f22908a;
        char c2 = this.b;
        switch (i2) {
            case 0:
                return "CharMatcher.is('" + h.a(c2) + "')";
            default:
                return "CharMatcher.isNot('" + h.a(c2) + "')";
        }
    }
}
