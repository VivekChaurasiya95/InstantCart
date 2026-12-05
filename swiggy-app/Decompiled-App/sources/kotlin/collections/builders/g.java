package kotlin.collections.builders;

import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Map.Entry, kotlin.jvm.internal.markers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f87330a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87331c;

    public g(MapBuilder mapBuilder, int i2) {
        mapBuilder.getClass();
        this.f87330a = mapBuilder;
        this.b = i2;
        this.f87331c = mapBuilder.f87309h;
    }

    public final void a() {
        if (this.f87330a.f87309h != this.f87331c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Intrinsics.e(entry.getKey(), getKey()) && Intrinsics.e(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f87330a.f87303a[this.b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f87330a.b;
        objArr.getClass();
        return objArr[this.b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        MapBuilder mapBuilder = this.f87330a;
        mapBuilder.c();
        Object[] objArr = mapBuilder.b;
        if (objArr == null) {
            int length = mapBuilder.f87303a.length;
            if (length < 0) {
                com.google.gson.internal.c.t("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            mapBuilder.b = objArr;
        }
        int i2 = this.b;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
