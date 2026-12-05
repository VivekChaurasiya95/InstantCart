package in.swiggy.android.tejas.feature.google.directions.transformer;

import in.swiggy.android.tejas.feature.google.directions.model.d;
import in.swiggy.android.tejas.feature.google.directions.model.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a directionsTransformerUtil;

    public c(a aVar) {
        this.directionsTransformerUtil = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<d> directions;
        e eVar = (e) obj;
        eVar.getClass();
        ArrayList arrayList = new ArrayList();
        List directions2 = eVar.getDirections();
        if (Intrinsics.e(directions2 != null ? Boolean.valueOf(!directions2.isEmpty()) : null, Boolean.TRUE) && (directions = eVar.getDirections()) != null) {
            for (d dVar : directions) {
                a aVar = this.directionsTransformerUtil;
                in.swiggy.android.tejas.feature.google.directions.model.b directionPolyline = dVar.getDirectionPolyline();
                String encodedPolyline = directionPolyline != null ? directionPolyline.getEncodedPolyline() : null;
                aVar.getClass();
                arrayList.add(a.a(encodedPolyline));
            }
        }
        return arrayList;
    }
}
