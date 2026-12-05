package in.swiggy.android.tejas.feature.locationbased.dash;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.feature.locationbased.a aVar = (in.swiggy.android.tejas.feature.locationbased.a) obj;
        aVar.getClass();
        Boolean available = aVar.getAvailable();
        if (available != null) {
            return new a(available.booleanValue());
        }
        return null;
    }
}
