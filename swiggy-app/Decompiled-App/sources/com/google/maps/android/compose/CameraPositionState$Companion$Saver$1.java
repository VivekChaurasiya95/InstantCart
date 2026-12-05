package com.google.maps.android.compose;

import androidx.compose.runtime.w2;
import com.google.android.gms.maps.model.CameraPosition;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Lcom/google/maps/android/compose/c;", "it", "Lcom/google/android/gms/maps/model/CameraPosition;", "invoke", "(Landroidx/compose/runtime/saveable/l;Lcom/google/maps/android/compose/c;)Lcom/google/android/gms/maps/model/CameraPosition;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class CameraPositionState$Companion$Saver$1 extends Lambda implements Function2<androidx.compose.runtime.saveable.l, c, CameraPosition> {
    public static final CameraPositionState$Companion$Saver$1 b = new CameraPositionState$Companion$Saver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        c cVar = (c) obj2;
        ((androidx.compose.runtime.saveable.l) obj).getClass();
        cVar.getClass();
        return (CameraPosition) ((w2) cVar.f23399c).getValue();
    }
}
