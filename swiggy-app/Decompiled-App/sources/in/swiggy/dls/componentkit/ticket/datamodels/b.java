package in.swiggy.dls.componentkit.ticket.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f82200a;
    public final c b;

    public b(a aVar, c cVar) {
        this.f82200a = aVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82200a.equals(bVar.f82200a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82200a.hashCode() * 31);
    }

    public final String toString() {
        return "RestaurantTicketInfoDataModel(restaurantInfo=" + this.f82200a + ", ticketInfo=" + this.b + ")";
    }
}
