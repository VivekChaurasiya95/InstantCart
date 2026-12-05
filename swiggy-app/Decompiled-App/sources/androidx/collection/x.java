package androidx.collection;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class x implements Map.Entry, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2205a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2206c;

    public x(String str, List list) {
        this.f2205a = 2;
        str.getClass();
        list.getClass();
        this.b = str;
        this.f2206c = list;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        int i2 = this.f2205a;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && Intrinsics.e(entry.getKey(), obj2) && Intrinsics.e(entry.getValue(), getValue());
            case 2:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return Intrinsics.e(entry2.getKey(), (String) obj2) && Intrinsics.e(entry2.getValue(), (List) this.f2206c);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f2205a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            default:
                return (String) this.b;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f2205a) {
            case 0:
                return this.f2206c;
            case 1:
                return this.f2206c;
            default:
                return (List) this.f2206c;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int i2 = this.f2205a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            case 2:
                return ((List) this.f2206c).hashCode() ^ ((String) obj).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f2205a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        int i2 = this.f2205a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append(obj);
                sb.append('=');
                sb.append(getValue());
                return sb.toString();
            case 2:
                return ((String) obj) + '=' + ((List) this.f2206c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x(int i2, Object obj, Object obj2) {
        this.f2205a = i2;
        this.b = obj;
        this.f2206c = obj2;
    }
}
