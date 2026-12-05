package in.swiggy.android.searchpagecommons.gifting;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f63848a;
    public final String b;

    public /* synthetic */ i(int i2, h hVar, String str) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f63841a.getDescriptor());
            throw null;
        }
        this.f63848a = hVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f63848a, iVar.f63848a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f63848a.hashCode() * 31);
    }

    public final String toString() {
        return "GiftingSearchConfig(expandedSearchBarSuggestions=" + this.f63848a + ", searchBarPlaceholder=" + this.b + ")";
    }
}
