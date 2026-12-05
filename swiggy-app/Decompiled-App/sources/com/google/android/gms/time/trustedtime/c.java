package com.google.android.gms.time.trustedtime;

import j$.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public interface c {
    a computeCurrentInstant();

    a computeInstantAt(com.google.android.gms.time.a aVar);

    Duration getAcquisitionEstimatedError();

    long getAcquisitionEstimatedErrorMillis();

    com.google.android.gms.time.a getAcquisitionTicks();
}
