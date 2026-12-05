package in.swiggy.address.searchLocation.ui;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28857a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28858c = "WideGridRow";

    public o(ArrayList arrayList) {
        this.f28857a = arrayList;
        this.b = "grid:".concat(((in.swiggy.address.searchLocation.sources.data.e) CollectionsKt.U(arrayList)).f28564c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f28857a.equals(((o) obj).f28857a);
    }

    @Override // in.swiggy.address.searchLocation.ui.p
    public final String getContentType() {
        return this.f28858c;
    }

    @Override // in.swiggy.address.searchLocation.ui.p
    public final String getKey() {
        return this.b;
    }

    public final int hashCode() {
        return this.f28857a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("WideGridRow(items=", ")", this.f28857a);
    }
}
