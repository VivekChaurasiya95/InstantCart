package in.swiggy.android.tejas.feature.google.directions.transformer;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a directionsTransformerUtil;

    public b(a aVar) {
        this.directionsTransformerUtil = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<in.swiggy.android.tejas.feature.google.directions.model.a> directions;
        in.swiggy.android.tejas.feature.google.directions.model.c cVar = (in.swiggy.android.tejas.feature.google.directions.model.c) obj;
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        List directions2 = cVar.getDirections();
        if (Intrinsics.e(directions2 != null ? Boolean.valueOf(!directions2.isEmpty()) : null, Boolean.TRUE) && (directions = cVar.getDirections()) != null) {
            for (in.swiggy.android.tejas.feature.google.directions.model.a aVar : directions) {
                a aVar2 = this.directionsTransformerUtil;
                in.swiggy.android.tejas.feature.google.directions.model.b directionPolyline = aVar.getDirectionPolyline();
                String encodedPolyline = directionPolyline != null ? directionPolyline.getEncodedPolyline() : null;
                aVar2.getClass();
                arrayList.add(a.a(encodedPolyline));
            }
        }
        return arrayList;
    }
}
