package in.swiggy.android.feature.userConsent.ui;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PopUpType f50544a;
    public final EventType b;

    public b(PopUpType popUpType, EventType eventType) {
        popUpType.getClass();
        eventType.getClass();
        this.f50544a = popUpType;
        this.b = eventType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f50544a == bVar.f50544a && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f50544a.hashCode() * 31);
    }

    public final String toString() {
        return "ConsentPopupEventsData(popUpType=" + this.f50544a + ", eventType=" + this.b + ")";
    }
}
