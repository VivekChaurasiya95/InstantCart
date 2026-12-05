package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: classes4.dex */
abstract class CycleDetectingLockFactory$ExampleStackTrace extends IllegalStateException {
    static {
        ImmutableSet.r(d.class.getName(), CycleDetectingLockFactory$ExampleStackTrace.class.getName(), c.class.getName());
    }
}
