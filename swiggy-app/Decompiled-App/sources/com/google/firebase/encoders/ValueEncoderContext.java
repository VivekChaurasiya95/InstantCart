package com.google.firebase.encoders;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface ValueEncoderContext {
    @NonNull
    ValueEncoderContext add(double d2) throws IOException;

    @NonNull
    ValueEncoderContext add(float f2) throws IOException;

    @NonNull
    ValueEncoderContext add(int i2) throws IOException;

    @NonNull
    ValueEncoderContext add(long j2) throws IOException;

    @NonNull
    ValueEncoderContext add(String str) throws IOException;

    @NonNull
    ValueEncoderContext add(boolean z) throws IOException;

    @NonNull
    ValueEncoderContext add(@NonNull byte[] bArr) throws IOException;
}
