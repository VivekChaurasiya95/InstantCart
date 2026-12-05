package com.google.common.base;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends e {
    public static final int b = Integer.numberOfLeadingZeros(31);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f22911c = new g("CharMatcher.whitespace()");

    @Override // com.google.common.base.h
    public final boolean b(char c2) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> b) == c2;
    }
}
