package com.google.maps.android.compose;

import com.google.android.gms.maps.model.CameraPosition;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/google/android/gms/maps/model/CameraPosition;", "it", "Lcom/google/maps/android/compose/c;", "invoke", "(Lcom/google/android/gms/maps/model/CameraPosition;)Lcom/google/maps/android/compose/c;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class CameraPositionState$Companion$Saver$2 extends Lambda implements Function1<CameraPosition, c> {
    public static final CameraPositionState$Companion$Saver$2 b = new CameraPositionState$Companion$Saver$2(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CameraPosition cameraPosition = (CameraPosition) obj;
        cameraPosition.getClass();
        return new c(cameraPosition);
    }
}
