package com.google.maps.android.compose;

import com.google.android.gms.maps.GoogleMapOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GoogleMapKt$GoogleMap$1 extends Lambda implements Function0<GoogleMapOptions> {
    public static final GoogleMapKt$GoogleMap$1 b = new GoogleMapKt$GoogleMap$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new GoogleMapOptions();
    }
}
