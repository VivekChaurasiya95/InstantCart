package in.swiggy.android.commonapp_kit.feature.header;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.d f31841a;
    public final in.swiggy.android.tejas.feature.header.model.a b;

    public e(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.a aVar) {
        this.f31841a = dVar;
        this.b = aVar;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.g
    public final in.swiggy.android.tejas.feature.header.model.a a() {
        return this.b;
    }

    public final in.swiggy.android.tejas.feature.header.model.d b() {
        return this.f31841a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f31841a.equals(eVar.f31841a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f31841a.hashCode() * 31;
        in.swiggy.android.tejas.feature.header.model.a aVar = this.b;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "StoryPlaying(pmm=" + this.f31841a + ", account=" + this.b + ")";
    }
}
