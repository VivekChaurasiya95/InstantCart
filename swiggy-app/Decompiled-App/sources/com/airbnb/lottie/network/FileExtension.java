package com.airbnb.lottie.network;

import com.newrelic.agent.android.payload.AbstractFileStore;

/* JADX INFO: loaded from: classes3.dex */
public enum FileExtension {
    JSON(AbstractFileStore.FILE_SUFFIX),
    ZIP(".zip"),
    GZIP(".gz");

    public final String extension;

    FileExtension(String str) {
        this.extension = str;
    }

    public String tempExtension() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }
}
