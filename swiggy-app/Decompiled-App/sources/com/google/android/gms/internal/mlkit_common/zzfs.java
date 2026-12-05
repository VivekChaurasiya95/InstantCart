package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzfs implements ObjectEncoder {
    static final zzfs zza = new zzfs();

    static {
        a.m(15, k.d(14, k.d(13, k.d(12, k.d(11, k.d(10, k.d(9, k.d(8, k.d(7, k.d(6, k.d(5, k.d(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder("initialImageUriCount"), "defaultCaptureMode"), "flashModeChangeAllowed"), "galleryImportAllowed"), "multiPageAllowed"), "filterAllowed"), "targetResolutionWidth"), "targetResolutionHeight"), "resultFormats"), "pageEditListenerSet"), "shadowRemovalAllowed"), "stainRemovalAllowed"), "enableAllNewFeaturesByDefault"), "pageLimitMax"), "enableGalleryImportAutoTransform"));
    }

    private zzfs() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
