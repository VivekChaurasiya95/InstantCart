package in.swiggy.android.commons.room;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.room.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31909a;

    @Override // androidx.room.b
    public final void a(androidx.sqlite.c cVar, Object obj) {
        switch (this.f31909a) {
            case 0:
                a aVar = (a) obj;
                cVar.getClass();
                cVar.b(1, 0L);
                String strA = aVar.a();
                if (strA == null) {
                    cVar.i(2);
                } else {
                    cVar.y(2, strA);
                }
                cVar.b(3, aVar.b());
                break;
            default:
                in.swiggy.android.screenshotcapture.internal.store.db.d dVar = (in.swiggy.android.screenshotcapture.internal.store.db.d) obj;
                cVar.getClass();
                cVar.y(1, dVar.f());
                cVar.y(2, dVar.d());
                cVar.b(3, dVar.e());
                cVar.y(4, dVar.h());
                cVar.y(5, dVar.j());
                cVar.b(6, dVar.a());
                cVar.b(7, dVar.b());
                cVar.b(8, dVar.k());
                cVar.b(9, dVar.c());
                cVar.y(10, dVar.i());
                cVar.y(11, dVar.g());
                break;
        }
    }

    @Override // androidx.room.b
    public final String c() {
        switch (this.f31909a) {
            case 0:
                return "INSERT OR ABORT INTO `TempStorage` (`id`,`data`,`ts`) VALUES (nullif(?, 0),?,?)";
            default:
                return "INSERT OR IGNORE INTO `screenshot_queue` (`id`,`filePath`,`fileSizeBytes`,`mimeType`,`state`,`attemptCount`,`createdAtMs`,`updatedAtMs`,`expiresAtMs`,`sessionId`,`metadataJson`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }
}
