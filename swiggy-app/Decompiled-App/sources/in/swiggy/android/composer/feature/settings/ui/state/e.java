package in.swiggy.android.composer.feature.settings.ui.state;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38898a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f38899c;

    public e(c cVar, d dVar, b bVar) {
        this.f38898a = cVar;
        this.b = dVar;
        this.f38899c = bVar;
    }

    public static e a(e eVar, d dVar, b bVar, int i2) {
        c cVar = eVar.f38898a;
        if ((i2 & 2) != 0) {
            dVar = eVar.b;
        }
        if ((i2 & 4) != 0) {
            bVar = eVar.f38899c;
        }
        eVar.getClass();
        return new e(cVar, dVar, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f38898a, eVar.f38898a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f38899c, eVar.f38899c);
    }

    public final int hashCode() {
        c cVar = this.f38898a;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        d dVar = this.b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        b bVar = this.f38899c;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "SettingUIState(orderRelatedMessagesSection=" + this.f38898a + ", recommendationsAndReminderSection=" + this.b + ", deleteAccountState=" + this.f38899c + ")";
    }
}
