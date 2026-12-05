package com.moengage.campaigns.core.internal.observers;

import com.moengage.core.internal.notifier.model.TaskType;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23893a;

    static {
        int[] iArr = new int[TaskType.values().length];
        iArr[TaskType.SUBMIT_JOB.ordinal()] = 1;
        iArr[TaskType.SUBMIT_RUNNABLE.ordinal()] = 2;
        iArr[TaskType.EXECUTE_JOB.ordinal()] = 3;
        iArr[TaskType.EXECUTE_RUNNABLE.ordinal()] = 4;
        f23893a = iArr;
    }
}
