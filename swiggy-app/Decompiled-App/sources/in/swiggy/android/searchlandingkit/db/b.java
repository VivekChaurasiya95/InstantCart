package in.swiggy.android.searchlandingkit.db;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends androidx.room.migration.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63786c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i2, int i3, int i4) {
        super(i2, i3);
        this.f63786c = i4;
    }

    @Override // androidx.room.migration.a
    public final void a(androidx.sqlite.db.framework.b bVar) {
        int i2 = this.f63786c;
        bVar.getClass();
        switch (i2) {
            case 0:
                bVar.q("ALTER TABLE recent_search_items ADD COLUMN businessLineId TEXT NOT NULL DEFAULT 'FOOD'");
                bVar.q("ALTER TABLE recent_search_items ADD COLUMN deeplink TEXT DEFAULT NULL");
                break;
            default:
                bVar.q("ALTER TABLE recent_search_items ADD COLUMN imageId TEXT NOT NULL DEFAULT ''");
                break;
        }
    }
}
