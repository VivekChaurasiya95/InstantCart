package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes4.dex */
public enum zzop {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(b.DEFAULT_ASPECT_RATIO)),
    DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(zzjs.zza),
    ENUM(null),
    MESSAGE(null);

    zzop(Object obj) {
    }
}
