package in.swiggy.android.ondevicellm.food;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f61119a;

    public a(f fVar) {
        fVar.getClass();
        this.f61119a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f61119a, ((a) obj).f61119a);
    }

    public final int hashCode() {
        return this.f61119a.hashCode();
    }

    public final String toString() {
        return "CuratedSuggestion(item=" + this.f61119a + ")";
    }
}
