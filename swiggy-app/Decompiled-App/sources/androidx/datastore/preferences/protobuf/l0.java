package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {
    public static MapFieldLite a(Object obj, Object obj2) {
        MapFieldLite mapFieldLiteB = (MapFieldLite) obj;
        MapFieldLite mapFieldLite = (MapFieldLite) obj2;
        if (!mapFieldLite.isEmpty()) {
            if (!mapFieldLiteB.f10392a) {
                mapFieldLiteB = mapFieldLiteB.b();
            }
            mapFieldLiteB.a();
            if (!mapFieldLite.isEmpty()) {
                mapFieldLiteB.putAll(mapFieldLite);
            }
        }
        return mapFieldLiteB;
    }
}
