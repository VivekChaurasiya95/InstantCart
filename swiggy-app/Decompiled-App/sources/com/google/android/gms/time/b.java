package com.google.android.gms.time;

import com.google.android.gms.tasks.Task;
import j$.time.Instant;

/* JADX INFO: loaded from: classes4.dex */
public interface b {
    void addTimeSignalListener(com.google.android.gms.time.trustedtime.b bVar);

    Instant computeCurrentInstant();

    Long computeCurrentUnixEpochMillis();

    Task dispose();

    com.google.android.gms.time.trustedtime.c getLatestTimeSignal();

    void removeTimeSignalListener(com.google.android.gms.time.trustedtime.b bVar);
}
