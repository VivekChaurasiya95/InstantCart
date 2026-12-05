package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53252a;

    public e(String str) {
        str.getClass();
        this.f53252a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f53252a, ((e) obj).f53252a);
    }

    public final int hashCode() {
        return this.f53252a.hashCode();
    }

    public final String toString() {
        return w.D("ShowVoicePopup(sourceScreen=", this.f53252a, ")");
    }
}
