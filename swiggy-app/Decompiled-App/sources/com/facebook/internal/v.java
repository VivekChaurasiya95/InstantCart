package com.facebook.internal;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static EnumSet a(long j2) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(SmartLoginOption.class);
        for (SmartLoginOption smartLoginOption : SmartLoginOption.ALL) {
            if ((smartLoginOption.getValue() & j2) != 0) {
                enumSetNoneOf.add(smartLoginOption);
            }
        }
        enumSetNoneOf.getClass();
        return enumSetNoneOf;
    }
}
