package in.swiggy.android.feature.collection.titleBar.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f48233a;
    public final CollectionTitleBarUiState$Ready$Variant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f48234c;

    public d(a aVar, CollectionTitleBarUiState$Ready$Variant collectionTitleBarUiState$Ready$Variant, boolean z) {
        aVar.getClass();
        collectionTitleBarUiState$Ready$Variant.getClass();
        this.f48233a = aVar;
        this.b = collectionTitleBarUiState$Ready$Variant;
        this.f48234c = z;
    }

    public static d b(d dVar, a aVar, CollectionTitleBarUiState$Ready$Variant collectionTitleBarUiState$Ready$Variant, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            aVar = dVar.f48233a;
        }
        if ((i2 & 2) != 0) {
            collectionTitleBarUiState$Ready$Variant = dVar.b;
        }
        if ((i2 & 4) != 0) {
            z = dVar.f48234c;
        }
        aVar.getClass();
        collectionTitleBarUiState$Ready$Variant.getClass();
        return new d(aVar, collectionTitleBarUiState$Ready$Variant, z);
    }

    @Override // in.swiggy.android.feature.collection.titleBar.models.e
    public final a a() {
        return this.f48233a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f48233a, dVar.f48233a) && this.b == dVar.b && this.f48234c == dVar.f48234c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f48234c) + ((this.b.hashCode() + (this.f48233a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(config=");
        sb.append(this.f48233a);
        sb.append(", variant=");
        sb.append(this.b);
        sb.append(", showShadow=");
        return w.q(sb, this.f48234c, ")");
    }
}
