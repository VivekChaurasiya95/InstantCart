package in.swiggy.android.commons.room;

import androidx.recyclerview.widget.n0;
import androidx.room.u;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.screenshotcapture.internal.store.db.ScreenshotDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class e extends n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f31911d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f31912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TempStorageDatabase_Impl tempStorageDatabase_Impl) {
        super(1, "e93f02b24089b6a876efd20ab85faaa0", "5b2476a8cea4543c5cefc00bf4ea6089");
        this.f31912e = tempStorageDatabase_Impl;
    }

    @Override // androidx.recyclerview.widget.n0
    public final void a(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        aVar.getClass();
        switch (i2) {
            case 0:
                v.k(aVar, "CREATE TABLE IF NOT EXISTS `TempStorage` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `data` TEXT, `ts` INTEGER NOT NULL)");
                v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e93f02b24089b6a876efd20ab85faaa0')");
                break;
            default:
                v.k(aVar, "CREATE TABLE IF NOT EXISTS `screenshot_queue` (`id` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileSizeBytes` INTEGER NOT NULL, `mimeType` TEXT NOT NULL, `state` TEXT NOT NULL, `attemptCount` INTEGER NOT NULL, `createdAtMs` INTEGER NOT NULL, `updatedAtMs` INTEGER NOT NULL, `expiresAtMs` INTEGER NOT NULL, `sessionId` TEXT NOT NULL, `metadataJson` TEXT NOT NULL, PRIMARY KEY(`id`))");
                v.k(aVar, "CREATE INDEX IF NOT EXISTS `index_screenshot_queue_state` ON `screenshot_queue` (`state`)");
                v.k(aVar, "CREATE INDEX IF NOT EXISTS `index_screenshot_queue_createdAtMs` ON `screenshot_queue` (`createdAtMs`)");
                v.k(aVar, "CREATE INDEX IF NOT EXISTS `index_screenshot_queue_sessionId` ON `screenshot_queue` (`sessionId`)");
                v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ed767643388ca3d9c2080a57cef75f13')");
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void c(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        aVar.getClass();
        switch (i2) {
            case 0:
                v.k(aVar, "DROP TABLE IF EXISTS `TempStorage`");
                break;
            default:
                v.k(aVar, "DROP TABLE IF EXISTS `screenshot_queue`");
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void s(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        aVar.getClass();
    }

    @Override // androidx.recyclerview.widget.n0
    public final void t(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        u uVar = this.f31912e;
        aVar.getClass();
        switch (i2) {
            case 0:
                ((TempStorageDatabase_Impl) uVar).s(aVar);
                break;
            default:
                ((ScreenshotDatabase_Impl) uVar).s(aVar);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void u(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        aVar.getClass();
    }

    @Override // androidx.recyclerview.widget.n0
    public final void v(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        aVar.getClass();
        switch (i2) {
            case 0:
                androidx.camera.core.c.k(aVar);
                break;
            default:
                androidx.camera.core.c.k(aVar);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final androidx.room.v w(androidx.sqlite.a aVar) {
        int i2 = this.f31911d;
        aVar.getClass();
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", new androidx.room.util.c(1, 1, "id", "INTEGER", null, true));
                linkedHashMap.put("data", new androidx.room.util.c(0, 1, "data", "TEXT", null, false));
                linkedHashMap.put("ts", new androidx.room.util.c(0, 1, "ts", "INTEGER", null, true));
                androidx.room.util.f fVar = new androidx.room.util.f("TempStorage", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                androidx.room.util.f fVarG = com.bumptech.glide.f.G(aVar, "TempStorage");
                if (fVar.equals(fVarG)) {
                    return new androidx.room.v(true, null, 0);
                }
                return new androidx.room.v(false, "TempStorage(in.swiggy.android.commons.room.TempStorage).\n Expected:\n" + fVar + "\n Found:\n" + fVarG, 0);
            default:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new androidx.room.util.c(1, 1, "id", "TEXT", null, true));
                linkedHashMap2.put("filePath", new androidx.room.util.c(0, 1, "filePath", "TEXT", null, true));
                linkedHashMap2.put("fileSizeBytes", new androidx.room.util.c(0, 1, "fileSizeBytes", "INTEGER", null, true));
                linkedHashMap2.put("mimeType", new androidx.room.util.c(0, 1, "mimeType", "TEXT", null, true));
                linkedHashMap2.put("state", new androidx.room.util.c(0, 1, "state", "TEXT", null, true));
                linkedHashMap2.put("attemptCount", new androidx.room.util.c(0, 1, "attemptCount", "INTEGER", null, true));
                linkedHashMap2.put("createdAtMs", new androidx.room.util.c(0, 1, "createdAtMs", "INTEGER", null, true));
                linkedHashMap2.put("updatedAtMs", new androidx.room.util.c(0, 1, "updatedAtMs", "INTEGER", null, true));
                linkedHashMap2.put("expiresAtMs", new androidx.room.util.c(0, 1, "expiresAtMs", "INTEGER", null, true));
                linkedHashMap2.put("sessionId", new androidx.room.util.c(0, 1, "sessionId", "TEXT", null, true));
                linkedHashMap2.put("metadataJson", new androidx.room.util.c(0, 1, "metadataJson", "TEXT", null, true));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new androidx.room.util.e("index_screenshot_queue_state", false, z.c("state"), z.c("ASC")));
                linkedHashSet2.add(new androidx.room.util.e("index_screenshot_queue_createdAtMs", false, z.c("createdAtMs"), z.c("ASC")));
                linkedHashSet2.add(new androidx.room.util.e("index_screenshot_queue_sessionId", false, z.c("sessionId"), z.c("ASC")));
                androidx.room.util.f fVar2 = new androidx.room.util.f("screenshot_queue", linkedHashMap2, linkedHashSet, linkedHashSet2);
                androidx.room.util.f fVarG2 = com.bumptech.glide.f.G(aVar, "screenshot_queue");
                if (fVar2.equals(fVarG2)) {
                    return new androidx.room.v(true, null, 0);
                }
                return new androidx.room.v(false, "screenshot_queue(in.swiggy.android.screenshotcapture.internal.store.db.ScreenshotEntity).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarG2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ScreenshotDatabase_Impl screenshotDatabase_Impl) {
        super(1, "ed767643388ca3d9c2080a57cef75f13", "c6f029ea5fde458fc6d6b2366b4e018d");
        this.f31912e = screenshotDatabase_Impl;
    }
}
